@echo off
setlocal EnableDelayedExpansion

:: ===================================================
:: Script to start Backend and Frontend Applications
:: ===================================================

echo ===================================================
echo     Starting Project (Backend ^& Frontend)
echo ===================================================

:: 1. Start the Spring Boot application
echo [INFO] Starting Backend in a new window...
start "Spring Boot Backend" cmd /k "cd backend && gradlew.bat bootRun"

:: 2. Wait 5 seconds after starting the backend
echo [INFO] Waiting 5 seconds for backend to initialize...
timeout /t 5 /nobreak >nul

:: 3. Start the Angular application
echo [INFO] Starting Frontend in a new window...
start "Angular Frontend" cmd /k "cd frontend && (if not exist node_modules\ call npm install) && call npm start"

:: 4. Display clear success messages and URLs
echo ===================================================
echo     Project Started Successfully!
echo ===================================================
echo.
echo  Backend URL : http://localhost:8080 (Default)
echo  Frontend URL: http://localhost:4200 (Default)
echo.
echo  Keep the newly opened command windows running.
echo  To stop the project, simply close the command windows.
echo ===================================================

:: Pause so the user can read the output before this window closes
pause
