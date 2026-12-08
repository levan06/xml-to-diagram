package AppliXmlToDiagramme.srcMetier;

/** Méthode d'une classe UML. */
public class Methode extends Membre
{
	private boolean   abstraite;
	private Parametre parametre;


    public Methode(String nom, String type, Visibilite visibilite, boolean statique, boolean affiche, boolean abstraite, Parametre param)
	{
        super ( nom, type, visibilite, statique, affiche );
		this.abstraite = abstraite;
		this.parametre = param;
    }

	public Methode(String nom, String type, Visibilite visibilite, Parametre param)
	{
		this ( nom, type, visibilite, false, true, false, param);
	}

	public boolean   isAbstraite () { return this.abstraite; }
	public Parametre getParametre() { return this.parametre; }

	public void setAbstraite(boolean abs)     { this.abstraite = abs;   }
	public void setParametre(Parametre param) { this.parametre = param; }

	



}
