package AppliXmlToDiagramme.srcMetier;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

/** Attribut d'une classe UML. */
public class Attribut extends Membre
{
	private boolean constante;
	
	/**
	 * @param nom le nom de l'attribut.
	 * @param type le type de l'attribut.
	 * @param visibilite la visibilité de l'attribut.
	 * @param statique indique si l'attribut est statique.
	 * @param affiche indique si l'attribut est affiché.
	 * @param constante indique si l'attribut est constant.
	 */
	public Attribut(String nom, String type, Visibilite visibilite, boolean statique, boolean affiche, boolean constante)
	{
        super ( nom, type, visibilite, statique, affiche );
		this.constante = constante;
    }

	public boolean isConstante() { return this.constante; }

	/** Formate l'attribut comme une ligne UML avec son symbole de visibilité. */
	@Override
	public String toString(){ 
		switch (this.visibilite)
		{
			case PRIVEE: return "- " + this.nom + " : " + this.type;
			case PROTEGEE: return "# " + this.nom + " : " + this.type;
			default: return "+ " + this.nom + " : " + this.type;
		}
	}
}
