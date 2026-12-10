package AppliXmlToDiagramme.srcMetier;

import java.util.ArrayList;
import java.util.List;

/** Classe représentée dans le diagramme. */
public class ClasseUML implements ElementDiagramme
{
    private String nom;
    private int x;
    private int y;
    private Stereotype stereotype;
    private final List<Attribut> attributs = new ArrayList<>();
    private final List<Methode> methodes = new ArrayList<>();
    

    public ClasseUML(String nom) { this.nom = nom; }

	@Override
    public String getNom() { return nom; }
    public int getX() { return x; }
    public int getY() { return y; }
    public Stereotype getStereotype() { return stereotype; }
    public List<Attribut> getAttributs() { return attributs; }
    public List<Methode> getMethodes() { return methodes; }

    public void setNom(String nom) { this.nom = nom; }
    public void setPosition(int x, int y) { this.x = x; this.y = y; }
    public void setStereotype(Stereotype stereotype) { this.stereotype = stereotype; }
}