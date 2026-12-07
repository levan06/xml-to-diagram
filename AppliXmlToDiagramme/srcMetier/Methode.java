package AppliXmlToDiagramme.srcMetier;

/** Méthode d'une classe UML. */
public class Methode extends Membre
{
	private boolean abstraite;


    public Methode(String nom, String type, Visibilite visibilite, boolean statique, boolean affiche, boolean abstraite)
	{
        super ( nom, type, visibilite, statique, affiche );
		this.abstraite = abstraite;
    }

	public Methode(String nom, String type, Visibilite visibilite)
	{
		this ( nom, type, visibilite, false, true, false);
	}

	public boolean isAbstraite() { return this.abstraite; }

	public void setAbstraite(boolean abs) { this.abstraite = abs; }

	



}
