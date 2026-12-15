
@echo off
setlocal EnableExtensions

REM Se placer dans le dossier contenant ce script
cd /d "%~dp0"

set "JDOM=lib\jdom-2.0.6.jar"
set "PDFBOX=lib\pdfbox-2.0.35.jar"
set "FONTBOX=lib\fontbox-2.0.35.jar"
set "COMMONS_LOGGING=lib\commons-logging-1.2.jar"
set "BIN=bin"

REM Verifier la presence de JDOM
if not exist "%JDOM%" (
    echo Erreur : bibliotheque JDOM introuvable : %JDOM%
    exit /b 1
)

if not exist "%PDFBOX%" (
    echo Erreur : bibliotheque PDFBox introuvable : %PDFBOX%
    exit /b 1
)

if not exist "%FONTBOX%" (
    echo Erreur : bibliotheque FontBox introuvable : %FONTBOX%
    exit /b 1
)

if not exist "%COMMONS_LOGGING%" (
    echo Erreur : bibliotheque commons-logging introuvable : %COMMONS_LOGGING%
    exit /b 1
)

set "LIBS=%JDOM%;%PDFBOX%;%FONTBOX%;%COMMONS_LOGGING%"

REM Creer le dossier bin s'il n'existe pas
if not exist "%BIN%" mkdir "%BIN%"

REM Supprimer les anciens fichiers .class
del /s /q "%BIN%\*.class" 2>nul

REM Compiler tous les fichiers Java
echo Compilation des fichiers Java...

dir /s /b AppliXmlToDiagramme\*.java > sources.txt

if not exist sources.txt (
    echo Erreur : aucun fichier Java trouve.
    exit /b 1
)

for %%A in (sources.txt) do (
    if %%~zA==0 (
        echo Erreur : aucun fichier Java trouve.
        del sources.txt
        exit /b 1
    )
)

javac -encoding UTF-8 -cp "%LIBS%" -d "%BIN%" @sources.txt

if errorlevel 1 (
    echo.
    echo Echec de la compilation.
    del sources.txt
    exit /b 1
)

del sources.txt

echo.
echo Compilation reussie !

REM Lancer l'application
java -cp "%BIN%;%LIBS%" AppliXmlToDiagramme.Application

endlocal
