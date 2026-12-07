# SAÉ 3.01 – Diagramme de classes (MVC)

```mermaid
classDiagram
direction TB

namespace modele {
  class Observateur {
    <<interface>>
    +majVue() void
  }
  class Sujet {
    <<abstract>>
    -List~Observateur~ observateurs
    +ajouterObservateur(Observateur o) void
    +notifierObservateurs() void
  }
  class Diagramme {
    -File fichier
    -boolean modifie
    -ElementDiagramme selection
    +ajouterClasse(Classe c) void
    +ajouterRelation(Relation l) void
    +supprimer(ElementDiagramme e) void
    +selectionner(ElementDiagramme e) void
    +getClasse(String nom) Classe
  }
  class ElementDiagramme {
    <<interface>>
    +getNom() String
  }
  class Classe {
    -String nom
    -String stereotype
    -TypeClasse type
    -int x
    -int y
    -boolean attributsVisibles
    -boolean methodesVisibles
    +deplacer(int x, int y) void
    +ajouterMembre(Membre m) void
    +estVueIncomplete() boolean
  }
  class Membre {
    <<abstract>>
    -String nom
    -String type
    -Visibilite visibilite
    -boolean statique
    -boolean affiche
  }
  class Attribut {
    -String valeurInitiale
    -boolean constant
  }
  class Methode {
    -boolean abstraite
    +ajouterParametre(Parametre p) void
  }
  class Parametre {
    -String nom
    -String type
  }
  class Relation {
    -TypeRelation type
    -Classe classeAssociation
  }
  class Extremite {
    -String multiplicite
    -String role
    -boolean navigable
  }
  class TypeClasse {
    <<enumeration>>
    CLASSE
    ABSTRAITE
    INTERFACE
    ENUMERATION
  }
  class TypeRelation {
    <<enumeration>>
    ASSOCIATION
    AGREGATION
    COMPOSITION
    GENERALISATION
    IMPLEMENTATION
    DEPENDANCE
  }
  class Visibilite {
    <<enumeration>>
    PUBLIQUE
    PRIVEE
    PROTEGEE
    PAQUETAGE
    +getSymbole() char
  }
  class GestionnaireFichiers {
	-fichierOuvert File
	+importerXML(File f) Diagramme
	+exporterXML(Diagramme d, File f) void
	+exporterPDF() void
	+sauvegarderXML() void
  }
  class PlacementAuto {
    +disposerEnGrille(Diagramme d) void
  }
}

namespace vue {
  class FenetrePrincipale {
    -JMenuBar menu
    -JSplitPane separateur
    +majVue() void
  }
  class PanneauGraphique {
    -double zoom
    +paintComponent(Graphics g) void
    +getElementA(Point p) ElementDiagramme
    +majVue() void
  }
  class VueClasse {
    +dessiner(Graphics2D g, boolean selectionnee) void
    +contient(Point p) boolean
    +getPointAncrage(VueClasse autre) Point
  }
  class VueRelation {
    +dessiner(Graphics2D g, boolean selectionne) void
    +contient(Point p) boolean
  }
  class PanneauParametrage {
    -JTree arbre
    -CardLayout cartes
    +afficher(ElementDiagramme e) void
    +majVue() void
  }
  class Formulaire {
    <<abstract>>
    +remplir(ElementDiagramme e) void
    +valider() boolean
  }
  class FormulaireClasse
  class FormulaireMembre
  class FormulaireRelation
}

namespace controleur {
  class Application {
    +main(String[] args)$ void
  }
  class Controleur {
	-Diagramme diagramme
    +ouvrir(File f) void
    +enregistrer() void
    +enregistrerSous(File f) void
    +exporterPDF(File f) void
    +selectionner(ElementDiagramme e) void
    +deplacerClasse(Classe c, int x, int y) void
    +modifier(ElementDiagramme e, Formulaire f) void
    +ajouterClasse() void
    +ajouterMembre(Classe c) void
    +ajouterRelation() void
    +disposerAuto() void
  }
  class EcouteurSouris {
    +mousePressed(MouseEvent e) void
    +mouseDragged(MouseEvent e) void
  }
  class EcouteurArbre {
    +valueChanged(TreeSelectionEvent e) void
  }
}

%% ---------- Modèle ----------
Sujet <|-- Diagramme
Sujet "1" o-- "*" Observateur
Diagramme "1" *-- "*" Classe
Diagramme "1" *-- "*" Relation
Diagramme --> "0..1" ElementDiagramme : selection
ElementDiagramme <|.. Classe
ElementDiagramme <|.. Membre
ElementDiagramme <|.. Relation
Classe "1" *-- "*" Membre
Membre <|-- Attribut
Membre <|-- Methode
Methode "1" *-- "*" Parametre
Relation "1" *-- "2" Extremite
Extremite --> "1" Classe
Classe --> TypeClasse
Relation --> TypeRelation
Membre --> Visibilite
GestionnaireFichiers ..> Diagramme
PlacementAuto ..> Diagramme

%% ---------- Vue ----------
Observateur <|.. FenetrePrincipale
Observateur <|.. PanneauGraphique
Observateur <|.. PanneauParametrage
FenetrePrincipale *-- PanneauGraphique
FenetrePrincipale *-- PanneauParametrage
PanneauGraphique "1" *-- "*" VueClasse
PanneauGraphique "1" *-- "*" VueRelation
VueClasse --> Classe
VueRelation --> Relation
PanneauGraphique --> Diagramme : lit
PanneauParametrage --> Diagramme : lit
PanneauParametrage *-- Formulaire
Formulaire <|-- FormulaireClasse
Formulaire <|-- FormulaireMembre
Formulaire <|-- FormulaireRelation

%% ---------- Contrôleur ----------
Application ..> Controleur : cree
Controleur --> Diagramme : modifie
Controleur --> FenetrePrincipale
Controleur ..> GestionnaireFichiers
Controleur ..> GestionnaireFichiers
Controleur ..> PlacementAuto
EcouteurSouris --> Controleur
EcouteurArbre --> Controleur
Formulaire --> Controleur
```
