
@echo off
setlocal EnableExtensions

REM Se placer dans le dossier contenant ce script
cd /d "%~dp0"

set "JDOM=lib\jdom-2.0.6.jar"
set "BIN=bin"

REM Verifier la presence de JDOM
if not exist "%JDOM%" (
    echo Erreur : bibliotheque JDOM introuvable : %JDOM%
    exit /b 1
)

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

javac -encoding UTF-8 -cp "%JDOM%" -d "%BIN%" @sources.txt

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
java -cp "%BIN%;%JDOM%" AppliXmlToDiagramme.srcIhm.FrameAppli

endlocal
