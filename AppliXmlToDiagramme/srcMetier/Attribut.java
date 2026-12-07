package AppliXmlToDiagramme.srcMetier;

/** Attribut d'une classe UML. */
public class Attribut extends Membre
{
	public Attribut(String nom, String type, Visibilite visibilite, boolean statique, boolean affiche)
	{
        super ( nom, type, visibilite, statique, affiche );
    }

	public Attribut(String nom, String type, Visibilite visibilite )
	{
		this ( nom, type, visibilite, false, true);
	}

	

}
