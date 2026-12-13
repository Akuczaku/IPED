#requires -Version 5.1
[CmdletBinding()]
param([Parameter(Mandatory=$true)][string]$CaseDir,[string]$PackageDir=$PSScriptRoot)
$ErrorActionPreference='Stop'
$caseRoot=(Resolve-Path -LiteralPath $CaseDir).ProviderPath
if(!(Test-Path -LiteralPath (Join-Path $caseRoot 'iped\index') -PathType Container)){throw 'Brak indeksu sprawy.'}
$pluginDir=Join-Path $caseRoot 'plugins'
New-Item -ItemType Directory -Force -Path $pluginDir | Out-Null
foreach($name in @('jai-imageio-jpeg2000-1.4.0.jar','java-dbx-1.1-p7.jar')){
 $source=Join-Path (Join-Path $PackageDir 'plugins') $name
 if(!(Test-Path -LiteralPath $source -PathType Leaf)){throw "Brak dodatku w paczce: $source"}
 $target=Join-Path $pluginDir $name
 if(!(Test-Path -LiteralPath $target) -or (Get-FileHash -LiteralPath $source -Algorithm SHA256).Hash -ne (Get-FileHash -LiteralPath $target -Algorithm SHA256).Hash){Copy-Item -LiteralPath $source -Destination $target -Force}
}
Write-Host 'Dodatki JPEG2000 i DBX sprawy: OK'
