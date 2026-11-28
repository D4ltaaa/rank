@echo off
setlocal
cd /d "%~dp0"
echo ========================================
echo OBLVION Ranks - Fabric 26.3 build
echo ========================================
where java >nul 2>nul || (echo ERROR: Java not found. Install JDK 25 first.& pause & exit /b 1)
java -version 2>&1 | findstr /c:"25" >nul || (echo ERROR: Java 25 is required for Minecraft 26.3 builds.& echo Your current Java version is shown below:& java -version & pause & exit /b 1)
where gradle >nul 2>nul || (echo ERROR: Gradle is not installed or not on PATH.& echo Install Gradle 9.6, then reopen this window.& pause & exit /b 1)
echo Running Gradle build...
gradle build
if errorlevel 1 (echo BUILD FAILED. Copy the error output and send it for troubleshooting.& pause & exit /b 1)
echo.
echo BUILD SUCCESS!
echo Look for the JAR in build\libs\
dir build\libs\*.jar
pause
