package AppliXmlToDiagramme.srcMetier;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

/** Relation entre deux classes UML. */
public class Relation implements ElementDiagramme
{
    private String       nom;
	private Extremite    source;
    private Extremite    cible;
    private TypeRelation type;
	

    public Relation(Extremite source, Extremite cible, TypeRelation type)
	{
        this.source = source;
		this.cible  = cible;
		this.type   = type;

		this.setNom();
    }
	
	
	@Override
	public String       getNom   () { return this.nom;    }
    public Extremite    getSource() { return this.source; }
    public Extremite    getCible () { return this.cible;  }
    public TypeRelation getType  () { return this.type;   }

	public void setSource(Extremite source)
	{
		this.source = source;
		this.setNom(); 
	}
	public void setCible(Extremite cible)
	{
		this.cible = cible;
		this.setNom();
	} 
	public void setType(TypeRelation type)
	{
		this.type = type;
	}

	/** Met à jour le nom interne quand une extrémité change. */
	private void setNom()
	{
		this.nom = this.source.getNom() + "To" + this.cible.getNom();
	}
}
