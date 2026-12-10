@echo off
cd /d "%~dp0frontend"
if not exist node_modules (echo Installing locked frontend dependencies... & npm ci)
echo Starting MLRIT Placement frontend...
npm run dev
pause
