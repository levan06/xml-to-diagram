package AppliXmlToDiagramme.srcMetier;

import java.util.ArrayList;
import java.util.List;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

/** Méthode d'une classe UML. */
public class Methode extends Membre
{
	private boolean   abstraite;
	private boolean   finale;
	private final List<Parametre> parametres = new ArrayList<>();

	/**
	 * @param nom le nom de la méthode.
	 * @param type le type de retour de la méthode.
	 * @param visibilite la visibilité de la méthode.
	 * @param statique indique si la méthode est statique.
	 * @param affiche indique si la méthode est affichée.
	 * @param abstraite indique si la méthode est abstraite.
	 * @param param le paramètre de la méthode.
	 */
    public Methode(String nom, String type, Visibilite visibilite, boolean statique, boolean affiche, boolean abstraite, Parametre param)
	{
        super ( nom, type, visibilite, statique, affiche );
		this.abstraite = abstraite;
		if (param != null) this.parametres.add(param);
    }

	/**
	 * @param nom le nom de la méthode.
	 * @param type le type de retour de la méthode.
	 * @param visibilite la visibilité de la méthode.
	 * @param param le paramètre de la méthode.
	 */
	public Methode(String nom, String type, Visibilite visibilite, Parametre param)
	{
		this ( nom, type, visibilite, false, true, false, param);
	}

	/**
	 * @param nom le nom de la méthode.
	 * @param type le type de retour de la méthode.
	 * @param visibilite la visibilité de la méthode.
	 */
	public Methode(String nom, String type, String visibilite)
	{
		this(nom, type, convertirVisibilite(visibilite), (Parametre) null);
	}

	public boolean   isAbstraite () { return this.abstraite; }
	public boolean   isFinale    () { return this.finale;    }
	public Parametre getParametre() { return this.parametres.isEmpty() ? null : this.parametres.get(0); }
	public List<Parametre> getParametres() { return this.parametres; }

	public void setAbstraite(boolean abs)     { this.abstraite = abs;   }
	public void setFinale   (boolean finale)  { this.finale = finale;   }
	public void setParametre(Parametre param) { this.parametres.clear(); if (param != null) this.parametres.add(param); }

	@Override
	public String toString()
	{
		// Produit une signature lisible, par exemple « + calculer(x : int) : int ».
		StringBuilder signature = new StringBuilder();
		signature.append(getVisibilite().getSymbole()).append(" ").append(getNom()).append("(");
		for (int i = 0; i < parametres.size(); i++)
		{
			if (i > 0) signature.append(", ");
			Parametre parametre = parametres.get(i);
			signature.append(parametre.getNom()).append(" : ").append(parametre.getType());
		}
		return signature.append(") : ").append(getType()).toString();
	}

	private static Visibilite convertirVisibilite(String texte)
	{
		if ("-".equals(texte)) return Visibilite.PRIVEE;
		if ("#".equals(texte)) return Visibilite.PROTEGEE;
		if ("~".equals(texte)) return Visibilite.PAQUETAGE;
		return Visibilite.PUBLIQUE;
	}

	



}
