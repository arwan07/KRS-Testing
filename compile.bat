@echo off
REM Script untuk compile dan run di Windows
REM Usage: compile.bat

echo ============================================
echo   Compile KRS-Testing Project
echo ============================================

echo.
echo Compiling source files...
cd src
javac *.java

if %errorlevel% equ 0 (
    echo Compilation successful!
) else (
    echo Compilation failed!
    exit /b 1
)

echo.
echo ============================================
echo   Running KRS Demo
echo ============================================
echo.

java KRSDemo

echo.
echo ============================================
echo   Done!
echo ============================================
pause
