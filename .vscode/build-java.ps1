$ErrorActionPreference = "Stop"

$workspaceRoot = Split-Path -Parent $PSScriptRoot
$binRoot = Join-Path $workspaceRoot "bin"
$topLevelRoots = @("01 - Java Basics", "02 - DSA", "03 - OOP")

New-Item -ItemType Directory -Force -Path $binRoot | Out-Null

$failed = $false
$sources = Get-ChildItem -LiteralPath $workspaceRoot -Recurse -Filter *.java |
    Where-Object { $_.FullName -notlike "*\bin\*" }

foreach ($source in $sources) {
    $outputDirectory = $binRoot
    $sourceRoots = @()

    foreach ($topLevelRoot in $topLevelRoots) {
        $resolvedRoot = [IO.Path]::GetFullPath((Join-Path $workspaceRoot $topLevelRoot))
        $rootPrefix = $resolvedRoot.TrimEnd([IO.Path]::DirectorySeparatorChar) + [IO.Path]::DirectorySeparatorChar
        $resolvedSource = [IO.Path]::GetFullPath($source.FullName)

        if ($resolvedSource.StartsWith($rootPrefix, [StringComparison]::OrdinalIgnoreCase)) {
            $relativePath = $resolvedSource.Substring($rootPrefix.Length)
            $relativeDirectory = Split-Path -Parent $relativePath
            $outputDirectory = Join-Path $binRoot $relativeDirectory
            $sourceRoots += $resolvedRoot
            break
        }
    }

    New-Item -ItemType Directory -Force -Path $outputDirectory | Out-Null
    $classpath = ($sourceRoots + @($binRoot)) | Select-Object -Unique
    & javac -encoding UTF-8 -classpath (($classpath -join [IO.Path]::PathSeparator)) -d $outputDirectory -sourcepath ($sourceRoots -join [IO.Path]::PathSeparator) $source.FullName
    if ($LASTEXITCODE -ne 0) {
        $failed = $true
    }
}

if ($failed) {
    exit 1
}
