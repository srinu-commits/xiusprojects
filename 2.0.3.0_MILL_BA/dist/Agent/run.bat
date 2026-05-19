@echo off

REM Set paths
set APP_PATH=D:\30062025MILLICOMERICSSIONBS\2.0.3.0_MILL_BA\dist\Agent
set JAVA_HOME=D:\JAVA\java-jdk\java-1.8.0-openjdk-1.8.0.312-2.b07.dev.redhat.windows.x86_64\java-1.8.0-openjdk-1.8.0.312-2.b07.dev.redhat.windows.x86_64

set JAVA=%JAVA_HOME%\bin\java
set CLASSPATH=%JAVA_HOME%\lib\tools.jar;.;%APP_PATH%\reconcilation.jar;D:\30062025MILLICOMERICSSIONBS\2.0.3.0_MILL_BA\dist\Agent\agent.jar;%APP_PATH%\properties

REM Double check file exists
if not exist "D:\30062025MILLICOMERICSSIONBS\2.0.3.0_MILL_BA\dist\Agent\agent.jar" (
    echo Error: Agent.jar not found!
    pause
    exit /b
)

REM Run the JAR
%JAVA% -cp "%CLASSPATH%" -jar "D:\30062025MILLICOMERICSSIONBS\2.0.3.0_MILL_BA\dist\Agent\agent.jar"
