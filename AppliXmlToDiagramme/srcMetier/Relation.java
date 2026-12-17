package AppliXmlToDiagramme.srcMetier;

import java.util.Objects;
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


		if ( this.type != TypeRelation.ASSOCIATION )
		{
			this.source.setRole(null);
			this.cible .setRole(null);

			this.source.setMultiplicite("1");
			this.cible .setMultiplicite("1");
		}

		this.majNom();
    }
	
	
	@Override
	public String       getNom   () { return this.nom;    }
    public Extremite    getSource() { return this.source; }
    public Extremite    getCible () { return this.cible;  }
    public TypeRelation getType  () { return this.type;   }

	public void setType(TypeRelation type)
	{
		this.type = type;

		if ( this.type == TypeRelation.ASSOCIATION )
		{
			this.source.setNavigable(true);
			this.cible .setNavigable(true);
		}
		else
		{
			this.source.setNavigable(false);
			this.cible .setNavigable(true);
		}

	}

	public void setClasse( char ext, ClasseUML classe)
	{
		switch (ext)
		{
			case 'S', 's' : this.source.setClasse(classe);
							break;
			case 'C', 'c' : this.cible.setClasse(classe);
							break;
		}

		this.majNom();
	}

	public void setMultiplicite( char ext, String multi)
	{
		if ( this.type == TypeRelation.ASSOCIATION )
		{
			switch (ext)
			{
				case 'S', 's' : this.source.setMultiplicite(multi);
								break;
				case 'C', 'c' : this.cible.setMultiplicite(multi);
								break;
			}
		}
		else
		{
			this.source.setMultiplicite("1");
			this.cible .setMultiplicite("1");
		}
	}

	public void setRole( char ext, String role)
	{
		if ( this.type == TypeRelation.ASSOCIATION )
		{
			switch (ext)
			{
				case 'S', 's' : this.source.setRole(role);
								break;
				case 'C', 'c' : this.cible.setRole(role);
								break;
			}
		}
		else
		{
			this.source.setRole(null);
			this.cible .setRole(null);
		}
	}

	/** Met à jour le nom interne quand une extrémité change. */
	private void majNom()
	{
		this.nom = this.source.getNom() + " à " + this.cible.getNom();
	}

	private static boolean memeExtremite( Extremite a, Extremite b )
	{
		return a.equals(b) && Objects.equals( a.getRole(), b.getRole() );
	}

	private static int hashExtremite(Extremite ext)
	{
		return Objects.hash( ext.hashCode(), ext.getRole());
	}

	@Override
	public boolean equals( Object o )
	{
		if ( this == o ) return true;
		
		if (!(o instanceof Relation)) return false;
		
		Relation rel = (Relation)o;
		boolean sens, sensInv;
		
		if ( this.type != rel.type ) return false;


		sens    = Relation.memeExtremite(this.source, rel.source) && Relation.memeExtremite( this.cible, rel.cible );
		sensInv = Relation.memeExtremite(this.source, rel.cible ) && Relation.memeExtremite( this.cible, rel.source);

		if ( this.type == TypeRelation.ASSOCIATION )
			return sens || sensInv;

		return sens;
	}

	@Override
	public int hashCode()
	{
		int hRel;
		int hSrc = Relation.hashExtremite(source);
		int hCib = Relation.hashExtremite(cible );
		

		if ( this.type == TypeRelation.ASSOCIATION )
			hRel = hSrc + hCib;
		else
			hRel = Objects.hash(hSrc, hCib);

		return Objects.hash( this.type, hRel);
	}
}
