@echo off
if "%~1"=="" (
  echo Arrastra una imagen sobre este archivo para recortar el borde blanco.
  pause
  exit /b
)
powershell.exe -NoProfile -ExecutionPolicy Bypass -File "%~dp0recortar.ps1" -Ruta "%~1"
pause
