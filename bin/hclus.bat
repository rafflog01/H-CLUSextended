@echo off
echo Verifica dell'ambiente di esecuzione...
where java >nul 2>&1
if %ERRORLEVEL% neq 0 (
    echo Java non trovato. Assicurati che Java sia installato e aggiunto al PATH.
    pause
    exit /b
)

echo Cambio della directory corrente nella directory del file .jar...
cd /d "%~dp0"

echo Creazione della directory results se non esiste...
if not exist results mkdir results

echo Avvio dell'applicazione...
java -jar ..\target\hclus-1.0.jar
if %ERRORLEVEL% neq 0 (
    echo Si è verificato un errore durante l'esecuzione del programma.
    pause
)

pause