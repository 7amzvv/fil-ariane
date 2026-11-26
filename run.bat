@echo off
setlocal
cd /d "%~dp0"
if not exist bin mkdir bin
javac --release 17 -encoding UTF-8 -sourcepath src -d bin src\Main.java
if errorlevel 1 goto erreur
java -cp bin Main
if not errorlevel 1 exit /b 0
:erreur
echo Verifiez que le JDK 17 ou plus recent est installe.
pause
exit /b 1