
#!/bin/bash

# Arrêter le script en cas d'erreur
set -e

echo "=================================="
echo "       COMPILATION XML2UML"
echo "=================================="

# Se placer automatiquement à la racine du projet
cd "$(dirname "$0")"

# Chemins
JDOM="lib/jdom-2.0.6.jar"
SRC="AppliXmlToDiagramme/srcMetier/LecteurXML.java"
XML="AppliXmlToDiagramme/srcMetier/diagramme.xml"
BIN="bin"

# Vérifier la présence de JDOM2
if [ ! -f "$JDOM" ]; then
    echo "ERREUR : bibliothèque JDOM2 introuvable !"
    echo "Chemin attendu : $JDOM"
    exit 1
fi

# Vérifier la présence du fichier Java
if [ ! -f "$SRC" ]; then
    echo "ERREUR : LecteurXML.java introuvable !"
    exit 1
fi

# Vérifier la présence du XML
if [ ! -f "$XML" ]; then
    echo "ERREUR : diagramme.xml introuvable !"
    exit 1
fi

# Créer le dossier de compilation
mkdir -p "$BIN"

echo ""
echo "[1/2] Compilation Java..."

javac -cp "$JDOM" \
      -d "$BIN" \
      "$SRC"

echo "Compilation réussie !"

echo ""
echo "[2/2] Exécution du programme..."

java -cp "$BIN:$JDOM" \
     AppliXmlToDiagramme.srcMetier.LecteurXML

echo ""
echo "=================================="
echo "       FIN DU PROGRAMME"
echo "=================================="
