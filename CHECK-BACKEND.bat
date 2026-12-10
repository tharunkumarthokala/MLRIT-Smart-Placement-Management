@echo off
setlocal
 echo Checking Spring Boot health endpoint...
curl -i http://127.0.0.1:8080/api/health
if errorlevel 1 echo Backend is not reachable. Start it with RUN-BACKEND.bat.
echo.
pause
endlocal
