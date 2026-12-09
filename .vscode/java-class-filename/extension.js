const fs = require("node:fs/promises");
const path = require("node:path");
const vscode = require("vscode");

function maskCommentsAndLiterals(text) {
  const characters = [...text];
  let state = "code";

  for (let index = 0; index < characters.length; index += 1) {
    const current = characters[index];
    const next = characters[index + 1];

    if (state === "code") {
      if (current === "/" && next === "/") {
        characters[index] = characters[index + 1] = " ";
        index += 1;
        state = "line-comment";
      } else if (current === "/" && next === "*") {
        characters[index] = characters[index + 1] = " ";
        index += 1;
        state = "block-comment";
      } else if (current === '"' && characters.slice(index, index + 3).join("") === '"""') {
        characters[index] = characters[index + 1] = characters[index + 2] = " ";
        index += 2;
        state = "text-block";
      } else if (current === '"') {
        characters[index] = " ";
        state = "string";
      } else if (current === "'") {
        characters[index] = " ";
        state = "character";
      }
      continue;
    }

    if (current !== "\n" && current !== "\r") {
      characters[index] = " ";
    }

    if (state === "line-comment" && (current === "\n" || current === "\r")) {
      state = "code";
    } else if (state === "block-comment" && current === "*" && next === "/") {
      characters[index + 1] = " ";
      index += 1;
      state = "code";
    } else if ((state === "string" || state === "character") && current === "\\") {
      if (index + 1 < characters.length) {
        characters[index + 1] = " ";
        index += 1;
      }
    } else if (state === "string" && current === '"') {
      state = "code";
    } else if (state === "character" && current === "'") {
      state = "code";
    } else if (state === "text-block" && current === '"' && characters.slice(index, index + 3).join("") === '"""') {
      characters[index] = characters[index + 1] = characters[index + 2] = " ";
      index += 2;
      state = "code";
    }
  }

  return characters.join("");
}

function getPublicClassName(text) {
  const source = maskCommentsAndLiterals(text);
  const declarations = /\bpublic\s+(?:(?:abstract|final|sealed|non-sealed|strictfp)\s+)*class\s+([A-Za-z_$][\w$]*)\b/g;
  let depth = 0;
  let scannedTo = 0;
  let declaration;

  while ((declaration = declarations.exec(source)) !== null) {
    for (let index = scannedTo; index < declaration.index; index += 1) {
      if (source[index] === "{") {
        depth += 1;
      } else if (source[index] === "}") {
        depth -= 1;
      }
    }

    if (depth === 0) {
      return declaration[1];
    }
    scannedTo = declarations.lastIndex;
  }
}

async function targetExists(uri) {
  try {
    await fs.access(uri.fsPath);
    return true;
  } catch (error) {
    if (error.code === "ENOENT") {
      return false;
    }
    throw error;
  }
}

async function normalizeFilename(document) {
  if (document.languageId !== "java" || document.uri.scheme !== "file") {
    return;
  }

  const className = getPublicClassName(document.getText());
  if (!className) {
    return;
  }

  const targetPath = path.join(path.dirname(document.uri.fsPath), `${className}.java`);
  const sourcePath = path.resolve(document.uri.fsPath);
  const resolvedTargetPath = path.resolve(targetPath);
  if (sourcePath === resolvedTargetPath) {
    return;
  }

  const samePathIgnoringCase = process.platform === "win32"
    && sourcePath.toLowerCase() === resolvedTargetPath.toLowerCase();
  const target = vscode.Uri.file(targetPath);
  if (!samePathIgnoringCase && await targetExists(target)) {
    void vscode.window.showWarningMessage(
      `Java file was not renamed because "${targetPath}" already exists.`
    );
    return;
  }

  const edit = new vscode.WorkspaceEdit();
  edit.renameFile(document.uri, target, { overwrite: false });
  if (!await vscode.workspace.applyEdit(edit)) {
    void vscode.window.showWarningMessage(
      `Java file could not be renamed to "${targetPath}". The destination may already exist.`
    );
  }
}

function activate(context) {
  const saving = new WeakSet();
  context.subscriptions.push(
    vscode.workspace.onDidSaveTextDocument((document) => {
      if (saving.has(document)) {
        return;
      }

      saving.add(document);
      void normalizeFilename(document).then(
        () => saving.delete(document),
        (error) => {
          saving.delete(document);
          void vscode.window.showErrorMessage(`Java filename could not be updated: ${error.message}`);
        }
      );
    })
  );
}

function deactivate() {}

module.exports = { activate, deactivate };
