package AppliXmlToDiagramme.srcMetier;

import java.util.ArrayList;
import java.util.List;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

/** Classe représentée dans le diagramme. */
public class ClasseUML implements ElementDiagramme
{
    private String nom;
    private int x;
    private int y;
    private Stereotype stereotype;
    private final List<Attribut> attributs = new ArrayList<>();
    private final List<Methode> methodes = new ArrayList<>();
    private boolean methodesVisible  = true;
    private boolean attributsVisible = true;
    

    /**
     * @param nom le nom de la classe.
     */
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
    public void setMethodesVisible(Boolean visible)  { this.methodesVisible = visible; }
    public void setAttributsVisible(Boolean visible) { this.attributsVisible = visible; }

    public boolean isMethodesVisible()  { return this.methodesVisible;  }
    public boolean isAttributsVisible() { return this.attributsVisible; }

	public boolean equals( ClasseUML classe )
	{
		return this.nom.equals(classe.nom);
	}
}
