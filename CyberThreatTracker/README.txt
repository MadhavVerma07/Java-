Cyber Threat & Incident Management System (SQLite Version)
========================================================
1. Required JARs in this folder (alongside the .java files):
   - sqlite-jdbc.jar (SQLite JDBC driver)
   - slf4j-api.jar (SLF4J API)
   *(Including slf4j-api prevents ClassNotFoundException / NoClassDefFoundError at startup with newer sqlite-jdbc versions).*

2. Quick Run on Windows:
   - Double-click 'run_windows.bat' OR run in terminal:
     javac -cp ".;sqlite-jdbc.jar;slf4j-api.jar" *.java
     java -cp ".;sqlite-jdbc.jar;slf4j-api.jar" IncidentTrackerGUI

3. Quick Run on Linux/macOS:
   javac -cp ".:sqlite-jdbc.jar:slf4j-api.jar" *.java
   java -cp ".:sqlite-jdbc.jar:slf4j-api.jar" IncidentTrackerGUI

4. Database File:
   - On first run, SQLite automatically creates 'security_tracker.db' in the project directory, sets up the tables, and seeds 3 initial sample records so your JTable is populated immediately for screenshots.
