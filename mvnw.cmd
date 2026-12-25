@echo off
where mvn >nul 2>&1 && (mvn %* & exit /b %ERRORLEVEL%)
echo Maven Wrapper bootstrap: install Maven 3.9+ >&2
exit /b 1
