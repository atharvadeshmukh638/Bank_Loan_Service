$ErrorActionPreference = 'Stop'
Set-Location -LiteralPath $PSScriptRoot
try {
    if ($env:JAVA_HOME -and (Test-Path (Join-Path $env:JAVA_HOME 'bin\java.exe'))) {
        $java = Join-Path $env:JAVA_HOME 'bin\java.exe'
        $env:Path = (Join-Path $env:JAVA_HOME 'bin') + ';' + $env:Path
    } else {
        $java = (Get-Command java.exe -ErrorAction SilentlyContinue).Source
    }
    if (-not $java) { throw 'Install JDK 17, 21 or 25 and make it available on PATH or JAVA_HOME.' }
    $mvn = (Get-Command mvn.cmd -ErrorAction SilentlyContinue).Source
    if (-not $mvn) {
        $version = '3.9.9'
        $toolsDir = Join-Path $PSScriptRoot '.tools'
        $mvn = Join-Path $toolsDir "apache-maven-$version\bin\mvn.cmd"
        if (-not (Test-Path $mvn)) {
            New-Item -ItemType Directory -Force -Path $toolsDir | Out-Null
            $archive = Join-Path $toolsDir 'maven.zip'
            $url = "https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/$version/apache-maven-$version-bin.zip"
            Write-Host 'Downloading Apache Maven from Maven Central...'
            [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
            Invoke-WebRequest -UseBasicParsing -Uri $url -OutFile $archive
            Expand-Archive -LiteralPath $archive -DestinationPath $toolsDir -Force
            Remove-Item -LiteralPath $archive
        }
    }
    Write-Host 'Building BankLoanService (first build downloads dependencies)...'
    & $mvn '-B' 'clean' 'package'
    if ($LASTEXITCODE -ne 0) { throw 'Maven build or tests failed. See the output above.' }
    Write-Host 'Starting BankLoanService. Open http://localhost:8080/ after startup completes.'
    Write-Host 'Admin: admin / Admin@123    Customer: demo / Demo@123'
    Write-Host 'Press Ctrl+C to stop the application.'
    & $java '-jar' 'target/BankLoanService.war'
    if ($LASTEXITCODE -ne 0) { throw 'Application exited with an error. See the output above.' }
} catch {
    Write-Host $_ -ForegroundColor Red
    exit 1
}
