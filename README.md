# XML to Diagram

XML to Diagram est une application de bureau Java qui lit des fichiers XML décrivant des diagrammes UML et les représente dans une interface graphique. Le projet a été réalisé dans le cadre de la SAE 3.01 (équipe 8).

L’application affiche les classes, leurs attributs et méthodes, ainsi que les relations et leurs multiplicités. On peut parcourir la structure du diagramme, sélectionner une classe pour consulter ses propriétés, déplacer les éléments dans la zone de travail et enregistrer le diagramme au format XML.

## Parcours de l’interface

Les captures suivantes montrent les principales étapes d’utilisation :

1. **Écran d’accueil** — ouvrez un fichier XML avec le bouton *Ouvrir XML*.

   ![Écran d’accueil de XML to Diagram](images/uml1.png)

2. **Choix du fichier** — sélectionnez un fichier XML, par exemple un des exemples du dossier `AppliXmlToDiagramme/ressources/`.

   ![Sélection d’un fichier XML](images/uml2.png)

3. **Diagramme chargé** — le diagramme apparaît dans la zone centrale. L’arborescence à gauche résume les classes et les relations ; un clic sur une classe affiche son panneau de propriétés à droite.

   ![Diagramme UML affiché dans l’application](images/uml3.png)

Une autre capture montre une classe sélectionnée et le panneau de propriétés ouvert : [voir l’interface avec les propriétés](<images/Capture du 2026-12-11 14-57-52.png>).

## Fonctionnalités

- Ouverture et lecture d’un diagramme UML depuis un fichier XML.
- Affichage graphique des classes, attributs, méthodes et relations.
- Affichage des stéréotypes d’attributs et de méthodes dans le diagramme.
- Navigation dans l’arborescence du diagramme et consultation des propriétés d’une classe.
- Déplacement des classes et navigation dans la zone de travail (zoom et défilement).
- Enregistrement du diagramme dans un fichier XML.
- Export du diagramme en fichier PDF depuis le bouton « Générer PDF » (PDFBox).

Les commandes d’ajout de classe et d’ajout de relation sont présentes dans l’interface, mais leur traitement est indiqué comme à venir.

## Organisation du projet

- `AppliXmlToDiagramme/srcIhm/` : interface graphique Swing.
- `AppliXmlToDiagramme/srcControleur/` : contrôleurs reliant l’interface au modèle.
- `AppliXmlToDiagramme/srcMetier/` : classes du modèle UML.
- `AppliXmlToDiagramme/srcXML/` : lecture et écriture des fichiers XML.
- `AppliXmlToDiagramme/srcService/` : services de diagramme, disposition et export.
- `AppliXmlToDiagramme/ressources/` : exemples XML et DTD.
- `images/` : captures de l’interface présentées dans ce README.
- `lib/jdom-2.0.6.jar` : bibliothèque JDOM utilisée pour le traitement XML.
- `lib/pdfbox-2.0.35.jar`, `lib/fontbox-2.0.35.jar` et `lib/commons-logging-1.2.jar` : bibliothèques utilisées pour générer les PDF.

## Compiler et lancer

Prérequis : un JDK Java avec `javac` et `java` disponibles dans le `PATH`.

Depuis la racine du dépôt, lancez :

```bash
./compile.sh
```

Le script compile les sources dans `bin/`, puis démarre l’application graphique. Sous Windows, le script `compile.bat` est également fourni.

Les fichiers XML d’exemple se trouvent dans `AppliXmlToDiagramme/ressources/`.
