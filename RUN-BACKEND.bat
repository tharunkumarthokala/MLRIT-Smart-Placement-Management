@echo off
cd /d "%~dp0backend"
echo Starting MLRIT Placement backend...
mvn spring-boot:run
pause
