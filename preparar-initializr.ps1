$ErrorActionPreference = 'Stop'
$base = $PSScriptRoot
$temp = Join-Path ([System.IO.Path]::GetTempPath()) ([guid]::NewGuid().ToString())
New-Item -ItemType Directory -Path $temp | Out-Null
try {
    $url = 'https://start.spring.io/starter.zip?type=maven-project&language=java&bootVersion=3.5.16&baseDir=api-livros&groupId=br.com.catalogo&artifactId=api-livros&name=api-livros&packageName=br.com.catalogo.apilivros&packaging=jar&javaVersion=25&dependencies=web,data-jpa,h2'
    Invoke-WebRequest -UseBasicParsing -Uri $url -OutFile (Join-Path $temp 'starter.zip')
    Expand-Archive (Join-Path $temp 'starter.zip') -DestinationPath $temp
    $starter = Join-Path $temp 'api-livros'
    Copy-Item (Join-Path $starter 'mvnw') $base -Force
    Copy-Item (Join-Path $starter 'mvnw.cmd') $base -Force
    Copy-Item (Join-Path $starter '.mvn/wrapper/*') (Join-Path $base '.mvn/wrapper') -Recurse -Force
    if (Test-Path (Join-Path $starter '.gitattributes')) {
        Copy-Item (Join-Path $starter '.gitattributes') $base -Force
    }
    Write-Host 'Spring Initializr: projeto base baixado e Maven Wrapper oficial copiado.'
} finally {
    Remove-Item $temp -Recurse -Force
}
