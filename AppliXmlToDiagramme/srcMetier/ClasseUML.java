package AppliXmlToDiagramme.srcMetier;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Classe représentée dans le diagramme. */
public class ClasseUML implements ElementDiagramme
{
    private final List<Membre> membres;

    private String nom;
    private int x;
    private int y;

	
    public ClasseUML(String nom)
	{
		this.nom = nom;

		this.membres = new ArrayList<>();
	}
    
	
	@Override
	public String getNom() { return nom; }
    public int    getX  () { return x;   }
    public int    getY  () { return y;   }

	public List<Membre> getMembres()
	{
		return Collections.unmodifiableList(this.membres);
	}
    
	
	public void setPosition(int x, int y)
	{
		this.x = x;
		this.y = y;
	}

    public void setNom(String nom) { this.nom = nom; }


	public void ajouterMembre(Membre mbr)   { this.membres.add(mbr);    }
	
	public void supprimerMembre(Membre mbr) { this.membres.remove(mbr); }
	public void supprimerMembre(int i)      { this.membres.remove(i);   }
}
