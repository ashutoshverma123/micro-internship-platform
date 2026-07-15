@REM ----------------------------------------------------------------------------
@REM Maven Wrapper startup batch script
@REM ----------------------------------------------------------------------------

@IF "%DEBUG%"=="" @ECHO OFF
@REM Set local scope for the variables with windows NT shell
IF "%OS%"=="Windows_NT" SETLOCAL

SET "MAVEN_PROJECTBASEDIR=%~dp0"
@REM Remove trailing backslash
IF "%MAVEN_PROJECTBASEDIR:~-1%"=="\" SET "MAVEN_PROJECTBASEDIR=%MAVEN_PROJECTBASEDIR:~0,-1%"

SET "WRAPPER_JAR=%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.jar"

@REM Find java.exe
SET JAVA_EXE=java.exe
%JAVA_EXE% -version >NUL 2>&1
IF NOT %ERRORLEVEL%==0 (
    ECHO Error: JAVA_HOME is not defined correctly.
    ECHO We cannot execute %JAVA_EXE%
    GOTO error
)

@REM Execute Maven Wrapper
"%JAVA_EXE%" "-Dmaven.multiModuleProjectDirectory=%MAVEN_PROJECTBASEDIR%" -classpath "%WRAPPER_JAR%" org.apache.maven.wrapper.MavenWrapperMain %*

IF %ERRORLEVEL% NEQ 0 GOTO error
GOTO end

:error
SET ERROR_CODE=1

:end
IF "%OS%"=="Windows_NT" ENDLOCAL
EXIT /B %ERROR_CODE%
