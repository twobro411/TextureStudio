@echo off
where gradle >nul 2>nul
if errorlevel 1 (
  echo Gradle est introuvable. Installe Gradle 9.2+ puis relance ce fichier.
  pause
  exit /b 1
)
gradle build
if errorlevel 1 exit /b %errorlevel%
echo.
echo Compilation terminee. Le JAR se trouve dans build\libs\
pause
