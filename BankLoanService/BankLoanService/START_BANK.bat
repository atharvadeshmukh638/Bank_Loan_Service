@echo off
cd /d "%~dp0"
powershell.exe -NoLogo -NoProfile -ExecutionPolicy Bypass -File "%~dp0start-bank.ps1"
if errorlevel 1 (
  echo.
  echo Startup failed. Read the error above.
  pause
)
