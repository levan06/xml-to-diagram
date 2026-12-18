package AppliXmlToDiagramme.srcMetier;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

/** Informations partagées par les attributs et les méthodes d'une classe. */
public abstract class Membre
{
	String nom;
	String type;
	Visibilite visibilite;
	boolean statique;
	boolean affiche;
	private final List<String> stereotypes = new ArrayList<>();

	public Membre(String nom, String type, Visibilite visi, boolean statique, boolean affiche)
	{
		this.nom        = nom;
		this.type       = type;
		this.visibilite = visi;
		this.statique   = statique;
		this.affiche    = affiche;
	}


	public String     getNom       () { return this.nom;        }
    public String     getType      () { return this.type;       }
    public Visibilite getVisibilite() { return this.visibilite; }
	public boolean    isStatique   () { return this.statique;   }
	public boolean    isAffiche    () { return this.affiche;    }
	public List<String> getStereotypes() { return Collections.unmodifiableList(this.stereotypes); }

	
	public void setStatique  (boolean stq)     { this.statique = stq;    }
	public void setAffiche   (boolean afch)    { this.affiche = afch;    }

	public void ajouterStereotype(String stereotype)
	{
		if (stereotype != null && !stereotype.trim().isEmpty())
		{
			this.stereotypes.add(stereotype.trim());
		}
	}


}
