@echo off
setlocal
set "BASE=%~dp0."
set "JAR=%BASE%\.mvn\wrapper\maven-wrapper.jar"
if exist "%JAR%" goto run
powershell -NoProfile -Command "$ErrorActionPreference='Stop'; $p=$env:JAR; $u=(Get-Content (Join-Path $env:BASE '.mvn\wrapper\maven-wrapper.properties') | Where-Object {$_ -like 'wrapperUrl=*'}) -replace '^wrapperUrl=',''; Invoke-WebRequest -UseBasicParsing $u -OutFile ($p+'.tmp'); Move-Item ($p+'.tmp') $p"
if errorlevel 1 exit /b 1
:run
set "JAVA=java"
if defined JAVA_HOME set "JAVA=%JAVA_HOME%\bin\java.exe"
"%JAVA%" "-Dmaven.multiModuleProjectDirectory=%BASE%" -classpath "%JAR%" org.apache.maven.wrapper.MavenWrapperMain %*
exit /b %ERRORLEVEL%
