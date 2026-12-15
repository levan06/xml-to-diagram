#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")"

JDOM="lib/jdom-2.0.6.jar"
PDFBOX="lib/pdfbox-2.0.35.jar"
FONTBOX="lib/fontbox-2.0.35.jar"
COMMONS_LOGGING="lib/commons-logging-1.2.jar"
BIN="bin"

for LIB in "$JDOM" "$PDFBOX" "$FONTBOX" "$COMMONS_LOGGING"; do
    if [[ ! -f "$LIB" ]]; then
        echo "Erreur : bibliothèque introuvable : $LIB" >&2
        exit 1
    fi
done

case "$(uname -s)" in
    MINGW*|MSYS*|CYGWIN*) SEP=";" ;;
    *)                    SEP=":" ;;
esac
CLASSPATH="$JDOM${SEP}$PDFBOX${SEP}$FONTBOX${SEP}$COMMONS_LOGGING"

mkdir -p "$BIN"
find "$BIN" -type f -name '*.class' -delete
mapfile -t SOURCES < <(find AppliXmlToDiagramme -type f -name '*.java' -print | sort)

if [[ ${#SOURCES[@]} -eq 0 ]]; then
    echo "Erreur : aucun fichier Java trouvé." >&2
    exit 1
fi

javac -encoding UTF-8 -cp "$CLASSPATH" -d "$BIN" "${SOURCES[@]}"
echo "Compilation réussie."

java -cp "${BIN}${SEP}${CLASSPATH}" AppliXmlToDiagramme.Application
