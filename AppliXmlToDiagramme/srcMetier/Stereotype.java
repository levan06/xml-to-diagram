package AppliXmlToDiagramme.srcMetier;

<<<<<<< HEAD
/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

=======
/** Stéréotypes UML reconnus et libellé affiché dans le diagramme. */
>>>>>>> main
public enum Stereotype
{
    ABSTRAITE("Abstraite"),
    INTERFACE("Interface"),
    ENUMERATION("Énumeration"),
    ENTITY("Entity"),
    CONTROL("Control"),
    BOUNDARY("Boundary"),
    SERVICE("Service"),
    REPOSITORY("Repository");

    private final String libelle;

    Stereotype(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }

    public String toString() {
        return libelle;
    }
}
