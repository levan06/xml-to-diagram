package AppliXmlToDiagramme.srcMetier;

/** Attribut d'une classe UML. */
public class Attribut extends Membre
{
	private boolean constante;
	
	public Attribut(String nom, String type, Visibilite visibilite, boolean statique, boolean affiche, boolean constante)
	{
        super ( nom, type, visibilite, statique, affiche );
		this.constante = constante;
    }

	public Attribut(String nom, String type, Visibilite visibilite )
	{
		this ( nom, type, visibilite, false, true, false);
	}

	public boolean isConstante() { return this.constante; }

	public void setConstante(boolean constante) { this.constante = constante; }

	/** Formate l'attribut comme une ligne UML avec son symbole de visibilité. */
	public String toString(){ 
		switch (this.visibilite)
		{
			case PRIVEE: return "- " + this.nom + " : " + this.type;
			case PROTEGEE: return "# " + this.nom + " : " + this.type;
			default: return "+ " + this.nom + " : " + this.type;
		}
	}
}
