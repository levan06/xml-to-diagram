package AppliXmlToDiagramme.srcMetier;

import java.util.ArrayList;
import java.util.List;

/** Méthode d'une classe UML. */
public class Methode {
    private String nom;
    private String retour;
    private String visibilite;
    private final List<Parametre> parametres = new ArrayList<>();

    public Methode(String nom, String retour, String visibilite) {
        this.nom = nom; this.retour = retour; this.visibilite = visibilite;
    }
    public String getNom() { return nom; }
    public String getRetour() { return retour; }
    public String getVisibilite() { return visibilite; }
    public List<Parametre> getParametres() { return parametres; }
    public Boolean equals(Methode methode) { return this.nom    == methode.getNom() &&
                                                    this.retour == methode.getRetour() ? false : true; }
    public String toString() { return this.visibilite + " " + this.nom + this.parametres + " : " + this.retour; }
}
