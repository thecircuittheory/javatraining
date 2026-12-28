<#
    Compiles and runs one Java source file from this workspace.

    Usage:
        run-java.ps1 "path\to\File.java"
        run-java.ps1                       # auto-detects which file to run

    The file argument is optional on purpose: Code Runner (or a manual run)
    can pass an empty value, and the script then falls back to the most
    recently edited .java file instead of failing with a parameter error.
#>
param(
    [Parameter(Position = 0)]
    [AllowNull()]
    [AllowEmptyString()]
    [string]$SourceFile = "",

    # Catch arguments that got split apart by quoting mistakes, so a path
    # like ""z:\...\File.java"" can be stitched back together instead of
    # silently running the wrong thing.
    [Parameter(ValueFromRemainingArguments = $true)]
    [string[]]$RemainingArgs = @()
)

$ErrorActionPreference = "Stop"
Clear-Host

# Rebuild paths split by the shell and remove any quote layers around them.
$Requested = (@($SourceFile) + @($RemainingArgs) | Where-Object { $_ -ne "" }) -join " "
$Requested = $Requested.Trim()
while (
    $Requested.Length -ge 2 -and
    (($Requested[0] -eq '"' -and $Requested[-1] -eq '"') -or
     ($Requested[0] -eq "'" -and $Requested[-1] -eq "'"))
) {
    $Requested = $Requested.Substring(1, $Requested.Length - 2).Trim()
}

$workspaceRoot = Split-Path -Parent $PSScriptRoot
$binMarker = "$([IO.Path]::DirectorySeparatorChar)bin$([IO.Path]::DirectorySeparatorChar)"

function Find-JavaSource {
    param([string]$Requested)

    if (-not [string]::IsNullOrWhiteSpace($Requested)) {
        $resolved = Resolve-Path -LiteralPath $Requested -ErrorAction SilentlyContinue
        if (-not $resolved) {
            throw "File not found: $Requested"
        }
        return $resolved.Path
    }

    # No file was passed (for example, Run with no active editor).
    # Prefer a .java file in the current folder, then anywhere in this workspace.
    $candidates = @(
        Get-ChildItem -LiteralPath (Get-Location).Path -File -Filter *.java -ErrorAction SilentlyContinue
    )
    if ($candidates.Count -eq 0) {
        $candidates = @(
            Get-ChildItem -LiteralPath $workspaceRoot -Recurse -File -Filter *.java -ErrorAction SilentlyContinue |
                Where-Object { $_.FullName -notlike "*$binMarker*" }
        )
    }

    if ($candidates.Count -eq 0) {
        throw "No .java file was given and none were found in the workspace. Usage: run-java.ps1 ""path\to\File.java"""
    }

    if ($candidates.Count -eq 1) {
        return $candidates[0].FullName
    }

    $newest = $candidates | Sort-Object -Property LastWriteTime -Descending | Select-Object -First 1
    Write-Host "No file was given, so running the most recently edited Java file:" -ForegroundColor Yellow
    Write-Host "  $($newest.FullName)" -ForegroundColor Yellow
    return $newest.FullName
}

try {
    if (-not (Get-Command javac -ErrorAction SilentlyContinue)) {
        throw "javac was not found. Install a JDK and make sure it is on your PATH."
    }

    $source = Find-JavaSource -Requested $Requested

    if ([IO.Path]::GetExtension($source) -ne ".java") {
        throw "Not a Java source file: $source"
    }

    $sourceText = Get-Content -LiteralPath $source -Raw
    $packageMatch = [regex]::Match($sourceText, "(?m)^\s*package\s+([\w.]+)\s*;")
    $className = [IO.Path]::GetFileNameWithoutExtension($source)
    $mainClass = if ($packageMatch.Success) {
        "$($packageMatch.Groups[1].Value).$className"
    } else {
        $className
    }

    # Work out the source root. For packaged files this is the folder above
    # the package folders, e.g. ...\com\example\Foo.java -> ...
    $sourceDirectory = Split-Path -Parent $source
    if ($packageMatch.Success) {
        $root = $sourceDirectory
        $packageParts = $packageMatch.Groups[1].Value.Split(".")
        for ($i = $packageParts.Count - 1; $i -ge 0; $i--) {
            if ((Split-Path -Leaf $root) -ieq $packageParts[$i]) {
                $root = Split-Path -Parent $root
            } else {
                break
            }
        }
        $sourceDirectory = $root
    }

    # Let javac find classes from the file's own root and from every
    # top-level source folder in the workspace.
    $sourceRoots = @($sourceDirectory) + @(
        Get-ChildItem -LiteralPath $workspaceRoot -Directory |
            Where-Object { $_.Name -notin @("bin", ".vscode", ".git") } |
            ForEach-Object { $_.FullName }
    )
    $sourcePath = ($sourceRoots | Select-Object -Unique) -join [IO.Path]::PathSeparator

    $outputDirectory = Join-Path $workspaceRoot "bin"
    foreach ($topLevelRoot in @("01 - Java Basics", "02 - DSA", "03 - OOP")) {
        $resolvedRoot = [IO.Path]::GetFullPath((Join-Path $workspaceRoot $topLevelRoot))
        $rootPrefix = $resolvedRoot.TrimEnd([IO.Path]::DirectorySeparatorChar) + [IO.Path]::DirectorySeparatorChar
        $resolvedSource = [IO.Path]::GetFullPath($source)
        if ($resolvedSource.StartsWith($rootPrefix, [StringComparison]::OrdinalIgnoreCase)) {
            $sourceFileName = $resolvedSource.Substring($rootPrefix.Length)
            $relativeDirectory = Split-Path -Parent $sourceFileName
            $outputDirectory = Join-Path $outputDirectory $relativeDirectory
            break
        }
    }
    if (-not (Test-Path -LiteralPath $outputDirectory)) {
        New-Item -ItemType Directory -Path $outputDirectory | Out-Null
    }

    & javac -encoding UTF-8 -classpath $outputDirectory -d $outputDirectory -sourcepath $sourcePath $source
    if ($LASTEXITCODE -ne 0) {
        $exitCode = $LASTEXITCODE
    } else {
        [Console]::WriteLine()
        & java -cp $outputDirectory $mainClass
        $exitCode = $LASTEXITCODE
        Write-Output ""
    }
} catch {
    [Console]::Error.WriteLine($_.Exception.Message)
    $exitCode = 1
}

exit $exitCode
