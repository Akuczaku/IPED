#requires -Version 5.1
[CmdletBinding()]
param([switch]$Otworz)
$ErrorActionPreference='Stop'
$caseDir=Join-Path $PSScriptRoot ('SPRAWA-TEST10-'+(Get-Date -Format yyyyMMdd-HHmmss)+'-'+[guid]::NewGuid().ToString('N').Substring(0,6))
& (Join-Path $PSScriptRoot 'Przetworz-dane.ps1') -InputPath (Join-Path $PSScriptRoot 'TEST-DANE') -CaseDir $caseDir -PackageDir $PSScriptRoot
$app=Join-Path $PSScriptRoot 'iped-4.4.0-SNAPSHOT'
$cp=(Join-Path $PSScriptRoot 'tools-pl')+';'+(Join-Path $app 'lib\*')
& (Join-Path $app 'jre\bin\java.exe') '--enable-native-access=ALL-UNNAMED' '--add-modules=jdk.incubator.vector' -cp $cp CheckTest10 $caseDir
if($LASTEXITCODE -ne 0){throw 'Kontrola tekstu/OCR/twarzy w indeksie nie przeszla. Zachowaj log.'}
Write-Host "Sprawa testowa: $caseDir"
Write-Host 'Sprawdz wyszukiwanie IPEDTEST8ALPHA2026 i IPEDOCRALPHA2026 oraz twarze na sztucznym zdjeciu.'
if($Otworz){& (Join-Path $PSScriptRoot 'Otworz-sprawe.ps1') -CaseDir $caseDir}
