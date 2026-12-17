@echo off
echo Compiling CyberThreatTracker with SQLite JDBC...
javac -cp ".;sqlite-jdbc.jar;slf4j-api.jar" *.java
if %errorlevel% neq 0 (
    echo Compilation failed! Check that sqlite-jdbc.jar and slf4j-api.jar are in this folder.
    pause
    exit /b %errorlevel%
)
echo Running IncidentTrackerGUI...
java -cp ".;sqlite-jdbc.jar;slf4j-api.jar" IncidentTrackerGUI
pause
