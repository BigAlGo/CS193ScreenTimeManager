@echo off
dir /s /b src\*.java > sources.txt
javac -cp "lib/*" -d out @sources.txt
set err=%errorlevel%
del sources.txt
if %err% neq 0 exit /b %err%
java -cp "out;lib/*" Main