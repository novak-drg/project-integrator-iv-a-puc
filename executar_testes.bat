@echo off
set JUNIT_VERSION=1.10.0
set JUNIT_JAR=junit-platform-console-standalone-%JUNIT_VERSION%.jar

if not exist %JUNIT_JAR% (
    echo =======================================================
    echo Baixando JUnit Console Standalone %JUNIT_VERSION%...
    echo =======================================================
    curl -s -L -O https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/%JUNIT_VERSION%/%JUNIT_JAR%
)

echo.
echo =======================================================
echo Compilando Calculadora.java...
echo =======================================================
if not exist out mkdir out
javac -d out src\main\java\br\com\calculadora\Calculadora.java
if %ERRORLEVEL% neq 0 (
    echo Falha na compilacao do codigo fonte.
    pause
    exit /b %ERRORLEVEL%
)

echo.
echo =======================================================
echo Compilando CalculadoraTest.java...
echo =======================================================
javac -d out -cp "out;%JUNIT_JAR%" src\test\java\br\com\calculadora\CalculadoraTest.java
if %ERRORLEVEL% neq 0 (
    echo Falha na compilacao dos testes.
    pause
    exit /b %ERRORLEVEL%
)

echo.
echo =======================================================
echo Executando os Testes Automatizados...
echo =======================================================
java -jar %JUNIT_JAR% --class-path out --scan-class-path

echo.
pause
