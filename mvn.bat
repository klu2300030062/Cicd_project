@echo off
REM Simple batch file to run Maven commands easily
REM Usage: mvn.bat [maven goals]
REM Example: mvn.bat clean compile
REM Example: mvn.bat clean package

if "%1"=="help" (
    echo Usage: mvn.bat [maven goals]
    echo Example: mvn.bat clean compile
    echo Example: mvn.bat clean package
    echo Example: mvn.bat clean spring-boot:run
    goto :eof
)

"C:\Users\Pavan Kumar\OneDrive\Desktop\cicd\apache-maven-3.9.5\bin\mvn.cmd" %*
