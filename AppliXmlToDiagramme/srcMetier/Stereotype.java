package AppliXmlToDiagramme.srcMetier;

/** Stéréotypes UML reconnus et libellé affiché dans le diagramme. */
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
