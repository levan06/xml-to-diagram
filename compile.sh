#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")"

JDOM="lib/jdom-2.0.6.jar"
BIN="bin"

if [[ ! -f "$JDOM" ]]; then
    echo "Erreur : bibliothèque JDOM introuvable : $JDOM" >&2
    exit 1
fi

mkdir -p "$BIN"
find "$BIN" -type f -name '*.class' -delete
mapfile -t SOURCES < <(find AppliXmlToDiagramme -type f -name '*.java' -print | sort)

if [[ ${#SOURCES[@]} -eq 0 ]]; then
    echo "Erreur : aucun fichier Java trouvé." >&2
    exit 1
fi

javac -encoding UTF-8 -cp "$JDOM" -d "$BIN" "${SOURCES[@]}"
echo "Compilation réussie."

case "$(uname -s)" in
    MINGW*|MSYS*|CYGWIN*) SEP=";" ;;
    *)                    SEP=":" ;;
esac

java -cp "${BIN}${SEP}${JDOM}" AppliXmlToDiagramme.srcIhm.FrameAppli
