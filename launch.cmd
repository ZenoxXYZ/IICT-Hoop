@echo off
setlocal
pushd "%~dp0"
where java >nul 2>nul
if errorlevel 1 (
    echo Install JDK 25 and add its bin directory to PATH.
    popd
    exit /b 1
)
where mvn >nul 2>nul
if errorlevel 1 (
    echo Install Maven 3.10.2 and add its bin directory to PATH.
    popd
    exit /b 1
)
call mvn -B verify javafx:run
set "hoopExit=%errorlevel%"
popd
exit /b %hoopExit%
