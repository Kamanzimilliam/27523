<#
PowerShell helper: compile all .java files and run a chosen main class.
Usage:
  .\build-and-run.ps1 -Main "_27523.q1.StockManagementApp"
#>
param(
    [string]$Main = "_27523.q1.StockManagementApp"
)

$root = Split-Path -Parent $MyInvocation.MyCommand.Path
Push-Location $root

Write-Host "Scanning for Java sources..."
Get-ChildItem -Recurse -Filter *.java | Select-Object -ExpandProperty FullName > sources.txt

Write-Host "Compiling... (this uses cmd.exe to allow javac response file)"
cmd /c "javac -d out @sources.txt"
if ($LASTEXITCODE -ne 0) {
    Write-Error "Compilation failed. See javac output above."; Pop-Location; exit $LASTEXITCODE
}

Write-Host "Running $Main"
& java -cp out $Main

Pop-Location
