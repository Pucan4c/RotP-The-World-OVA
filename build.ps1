$ErrorActionPreference = 'Stop'
[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
$root = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $root

function Get-JavaMajor([string]$exe) {
    try {
        $out = (& $exe -version 2>&1) | Out-String
    } catch {
        return -1
    }
    if ($out -match 'version "(\d+)(?:\.(\d+))?') {
        $major = [int]$Matches[1]
        if ($major -eq 1) { return [int]$Matches[2] }
        return $major
    }
    return -1
}

$jdk = Join-Path $root '.jdk8'
$jdkJava = Join-Path $jdk 'bin\java.exe'

if ((Test-Path $jdkJava) -and ((Get-JavaMajor $jdkJava) -eq 8)) {
    $env:JAVA_HOME = $jdk
} elseif ($env:JAVA_HOME -and (Test-Path (Join-Path $env:JAVA_HOME 'bin\java.exe')) -and ((Get-JavaMajor (Join-Path $env:JAVA_HOME 'bin\java.exe')) -eq 8)) {
    # JAVA_HOME already points to Java 8
} else {
    Write-Host 'Java 8 not found. Downloading Temurin JDK 8 (~100 MB, only once)...'
    $zip = Join-Path $env:TEMP 'temurin8-jdk.zip'
    Invoke-WebRequest -Uri 'https://api.adoptium.net/v3/binary/latest/8/ga/windows/x64/jdk/hotspot/normal/eclipse?project=jdk' -OutFile $zip

    if (Test-Path $jdk) { Remove-Item $jdk -Recurse -Force }
    New-Item -ItemType Directory -Force $jdk | Out-Null
    Expand-Archive -Path $zip -DestinationPath $jdk -Force

    $inner = Get-ChildItem $jdk -Directory | Select-Object -First 1
    if ($inner) {
        Get-ChildItem $inner.FullName -Force | Move-Item -Destination $jdk -Force
        Remove-Item $inner.FullName -Recurse -Force
    }
    Remove-Item $zip -Force -ErrorAction SilentlyContinue

    if (-not (Test-Path $jdkJava)) { throw 'Failed to unpack JDK 8.' }
    $env:JAVA_HOME = $jdk
}

Write-Host "Using JAVA_HOME=$env:JAVA_HOME"
Write-Host ''

& (Join-Path $root 'gradlew.bat') build --no-daemon
if ($LASTEXITCODE -ne 0) {
    Write-Host ''
    Write-Host 'BUILD FAILED. See the log above.' -ForegroundColor Red
    exit 1
}

Write-Host ''
Write-Host 'Build successful. Jar file:' -ForegroundColor Green
Get-ChildItem (Join-Path $root 'build\libs') -Filter *.jar | ForEach-Object {
    Write-Host ('  ' + $_.FullName)
}
