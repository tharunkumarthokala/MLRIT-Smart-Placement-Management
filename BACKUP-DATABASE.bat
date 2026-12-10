@echo off
setlocal
set BACKUP=mlrit_placement_backup_%DATE:~-4%%DATE:~4,2%%DATE:~7,2%.sql
echo Backing up mlrit_placement_db from 127.0.0.1:1306...
mysqldump --protocol=TCP -h 127.0.0.1 -P 1306 -u root -p mlrit_placement_db > "%BACKUP%"
if errorlevel 1 (echo Backup failed. Check MySQL credentials and mysqldump PATH.) else (echo Backup created: %BACKUP%)
pause
endlocal
