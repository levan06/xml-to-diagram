package AppliXmlToDiagramme.srcMetier;

/** Attribut d'une classe UML. */
public class Attribut {
    private String nom;
    private String type;
    private String visibilite;

    public Attribut(String nom, String type, String visibilite) {
        this.nom = nom; this.type = type; this.visibilite = visibilite;
    }
    public String getNom() { return nom; }
    public String getType() { return type; }
    public String getVisibilite() { return visibilite; }
}
