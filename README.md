# XML to Diagram

Projet Java de lecture et de représentation de diagrammes UML décrits en XML.

## Structure

- `AppliXmlToDiagramme/srcIhm/` : interface Swing et vues.
- `AppliXmlToDiagramme/srcControleur/` : contrôleurs.
- `AppliXmlToDiagramme/srcMetier/` : modèle UML.
- `AppliXmlToDiagramme/srcXML/` : lecture, écriture et validation XML.
- `AppliXmlToDiagramme/srcService/` : traitements métier et export.
- `AppliXmlToDiagramme/resources/` : exemple XML et DTD.
- `lib/` : dépendance JDOM 2.
- `bin/` : classes compilées générées.

Les classes de `srcControleur`, `srcMetier`, `srcXML` et `srcService` utilisent le package correspondant à leur dossier. `srcIhm` est conservé dans son état précédent.

## Compiler et lancer

Depuis la racine du dépôt :

```bash
./compile.sh       # compile et affiche le diagramme XML d'exemple
./compile.sh --gui # compile et ouvre la fenêtre Swing
```
