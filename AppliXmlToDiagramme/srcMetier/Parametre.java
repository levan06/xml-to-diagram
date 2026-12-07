package AppliXmlToDiagramme.srcMetier;

/** Paramètre d'une méthode UML. */
public class Parametre {
    private final String nom;
    private final String type;

    public Parametre(String nom, String type) { this.nom = nom; this.type = type; }
    public String getNom() { return nom; }
    public String getType() { return type; }
}
