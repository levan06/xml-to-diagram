
```mermaid
classDiagram
direction LR

namespace srcIhm {
    class FrameAppli {
        -PanelTravail panel
        -PanelTop panelTop
        -PanelPropriete panelPropriete
        -PanelStructure panelStructure
        -JMenuBar menuBarDown
        -JLabel nomFichierOuvert
        -String fichierXML
        -ControleurPrincipal ctrl
        +FrameAppli(ControleurPrincipal ctrl)
        +getPanel() JPanel
        +getCtrl() ControleurPrincipal
        +changerPanel(PanelTravail panel)
        +lireXml()
        +setClasse(int indexClasse)
        +getClasseSelectionnee() int
        +main(String[] args)$
    }
    class MaBarreMenu {
        -JMenu menuFichier
        -JMenu menuAide
        -JMenuItem menuiFichierOuvrir
        -JMenuItem menuiFichierEnregistrer
        -JMenuItem menuiFichierEnregistrerSous
        -JMenuItem menuiFichierQuitter
        -JMenuItem menuiAide
        -JMenuItem menuiDocUtilisateur
        -FrameAppli frameMere
        +actionPerformed(ActionEvent e)
        -ouvrirDocumentUtilisateur()
    }
    class PanelTop {
        -FrameAppli frameMere
        -JButton btnOuvrir
        -JButton btnEnregistrer
        -JButton btnEnregistrerSous
        -JButton btnAjouterClasse
        -JButton btnAjouterRelation
        -JButton btnSupprimer
        -JLabel statut
        +actionPerformed(ActionEvent e)
    }
    class PanelTravail {
        -Map~Integer,Rectangle~ boitesClasses
        -int classeSelectionnee
        -FrameAppli frameMere
        -Point decalageSouris
        -double zoom
        -double pasZoom
        -double zoomMin
        -double zoomMax
        +mousePressed(MouseEvent e)
        +mouseReleased(MouseEvent e)
        +mouseDragged(MouseEvent e)
        +mouseWheelMoved(MouseWheelEvent e)
        +zoomer()
        +dezoomer()
        +setZoom(double z)
        +getZoom() double
        +dessinerUML()
        +rafraichir()
        #paintComponent(Graphics g)
    }
    class PanelPropriete {
        -FrameAppli frameMere
        -JTextField txtNomAttribut
        -JTextField cbType
        -JComboBox~String~ cbVisibiliteAttribut
        -JTextField txtNomMethode
        -JTextField txtParametres
        -JTextField cbReturnType
        -JComboBox~String~ cbVisibiliteMethode
        -DefaultListModel~String~ modeleAttributs
        -JList~String~ listeAttributs
        -DefaultListModel~String~ modeleMethodes
        -JList~String~ listeMethodes
        -JButton btnAjouterAttribut
        -JButton btnSupprimerAttribut
        -JButton btnAjouterMethode
        -JButton btnSupprimerMethode
        +actionPerformed(ActionEvent e)
        -formaterAttribut(String, String, String) String
        -formaterMethode(String, String, String) String
        +setClasse(int indexClasse)
    }
    class PanelStructure {
        -FrameAppli frameMere
        -JLabel lblTitre
        -JPanel pnlEntete
        -JTabbedPane tabPaneOnglets
        -JTextArea txtAreaZoneXml
        -JTree treeArbreXml
        +afficherArborescenceXml(File fichier)
        -construireNoeud(Node) DefaultMutableTreeNode
        -construireNoeudRelation(Element) DefaultMutableTreeNode
        -remplirMembresClasse(Element, DefaultMutableTreeNode, DefaultMutableTreeNode)
        -ajouterEnfantsMembres(Node, DefaultMutableTreeNode, boolean)
        -lireMembre(Element, boolean) String
    }
}

namespace srcControleur {
    class ControleurPrincipal {
        -File fichierCourant
        -Diagramme diagramme
        -int classeSelectionnee
        +getFichierCourant() File
        +ouvrir(Component parent) File
        +enregistrerSous(Component parent) File
        +lireXml(File f) String[]
        +chargerDiagramme(File f) boolean
        +ajouterClasse(ClasseUML c)
        +getNombreClasses() int
        +getNomClasse(int i) String
        +getXClasse(int i) int
        +getYClasse(int i) int
        +deplacerClasse(int i, int x, int y)
        +getAttributsClasse(int i) List~String~
        +getMethodesClasse(int i) List~String~
        +selectionnerClasse(int i)
        +getClasseSelectionnee() int
        +getNombreRelations() int
        +getIndexClasseSourceRelation(int r) int
        +getIndexClasseCibleRelation(int r) int
        +getTypeRelation(int r) String
        -classe(int i) ClasseUML
    }
    class ControleurDiagramme
    class ControleurProprietes
}

namespace srcXML {
    class LecteurXML {
        -File fichierXML
        +LecteurXML(File f)
        +lireXml() String
        +lireDiagramme() Diagramme
        -entier(String) int
        -valeur(String, String) String
        -visibilite(String) Visibilite
    }
    class EcrivainXML
}

namespace srcService {
    class ExportPDF
    class ServiceDiagramme
    class ServiceDisposition
}

namespace srcMetier {
    class ElementDiagramme {
        <<interface>>
        +getNom() String
    }
    class Diagramme {
        -List~ClasseUML~ classes
        -List~Relation~ relations
        -File fichier
        -boolean modifie
        -ElementDiagramme selection
        +getClasses() List~ClasseUML~
        +getRelations() List~Relation~
        +ajouterClasse(ClasseUML)
        +ajouterRelation(Relation)
        +supprimerClasse(ClasseUML)
        +supprimerRelation(Relation)
    }
    class ClasseUML {
        -String nom
        -int x
        -int y
        -List~Attribut~ attributs
        -List~Methode~ methodes
        +setPosition(int x, int y)
    }
    class Membre {
        <<abstract>>
        ~String nom
        ~String type
        ~Visibilite visibilite
        ~boolean statique
        ~boolean affiche
    }
    class Attribut {
        -boolean constante
        +toString() String
    }
    class Methode {
        -boolean abstraite
        -List~Parametre~ parametres
        +toString() String
        -convertirVisibilite(String)$ Visibilite
    }
    class Parametre {
        -String nom
        -String type
    }
    class Relation {
        -String nom
        -Extremite source
        -Extremite cible
        -TypeRelation type
        -setNom()
    }
    class Extremite {
        -ClasseUML classe
        -String multiplicite
        -String role
        -boolean navigable
    }
    class Visibilite {
        <<enumeration>>
        PUBLIQUE
        PRIVEE
        PROTEGEE
        PAQUETAGE
        -char symbole
        +getSymbole() char
    }
    class TypeRelation {
        <<enumeration>>
        ASSOCIATION
        HERITAGE
        AGREGATION
        COMPOSITION
        DEPENDANCE
    }
    class PlacementAuto {
        +disposerEnGrille(Diagramme d)
    }
}

%% Héritage Swing
JFrame <|-- FrameAppli
JMenuBar <|-- MaBarreMenu
JPanel <|-- PanelTop
JPanel <|-- PanelTravail
JPanel <|-- PanelPropriete
JPanel <|-- PanelStructure
ActionListener <|.. MaBarreMenu
ActionListener <|.. PanelTop
ActionListener <|.. PanelPropriete
MouseListener <|.. PanelTravail
MouseMotionListener <|.. PanelTravail
MouseWheelListener <|.. PanelTravail

%% IHM
FrameAppli *-- "1" PanelTop
FrameAppli *-- "1" PanelTravail
FrameAppli *-- "1" PanelPropriete
FrameAppli *-- "1" PanelStructure
FrameAppli *-- "1" MaBarreMenu
MaBarreMenu --> FrameAppli : frameMere
PanelTop --> FrameAppli : frameMere
PanelTravail --> FrameAppli : frameMere
PanelPropriete --> FrameAppli : frameMere
PanelStructure --> FrameAppli : frameMere
FrameAppli --> "1" ControleurPrincipal : ctrl

%% Contrôleur → Métier / XML
ControleurPrincipal --> "1" Diagramme
ControleurPrincipal ..> LecteurXML : utilise
LecteurXML ..> Diagramme : crée

%% Métier
Diagramme o-- "*" ClasseUML
Diagramme o-- "*" Relation
Diagramme --> "0..1" ElementDiagramme : selection
ClasseUML *-- "*" Attribut
ClasseUML *-- "*" Methode
Methode *-- "*" Parametre
ElementDiagramme <|.. Membre
ElementDiagramme <|.. Relation
Membre <|-- Attribut
Membre <|-- Methode
Membre --> Visibilite
Relation --> "1" Extremite : source
Relation --> "1" Extremite : cible
Relation --> TypeRelation
Extremite --> "1" ClasseUML
PlacementAuto ..> Diagramme
```