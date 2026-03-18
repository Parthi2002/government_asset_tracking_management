@echo off
echo Starting Government Asset Tracking Backend...
cd backend
mvn spring-boot:run
if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ERROR] Maven not found or failed to start. 
    echo Please ensure Maven is installed and 'mvn' is in your PATH.
    pause
)
pause
