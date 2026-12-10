@echo off
setlocal
start "MLRIT Backend - Spring Boot" /D "%~dp0backend" cmd /k "mvn spring-boot:run"
timeout /t 3 /nobreak >nul
start "MLRIT Frontend - Vite" /D "%~dp0frontend" cmd /k "if not exist node_modules npm ci && npm run dev"
echo.
echo Backend:  http://127.0.0.1:8080/api/health
echo Frontend: http://localhost:5173/
echo Keep both command windows open while using the application.
endlocal
