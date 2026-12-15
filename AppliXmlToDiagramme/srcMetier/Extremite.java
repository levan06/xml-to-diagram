package AppliXmlToDiagramme.srcMetier;

import java.util.Objects;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

/** Représente un bout de relation : classe associée, rôle et multiplicité. */
public class Extremite
{
	private ClasseUML classe;
	private String    multiplicite;
	private String    role;
	private boolean   navigable;

	/** Crée une extrémité de relation avec ses informations UML. */
	public Extremite( ClasseUML classe, String multi, String role, boolean navigable)
	{
		this.classe       = classe;
		this.multiplicite = multi;
		this.role         = role;
		this.navigable    = navigable;
	}

	
	public String    getNom         () { return this.classe.getNom(); }
	public ClasseUML getClasse      () { return this.classe;          }
	public String    getMultiplicite() { return this.multiplicite;    }
	public String    getRole        () { return this.role;            }
	public boolean   isNavigable    () { return this.navigable;       }

	
	public void setClasse      ( ClasseUML classe) { this.classe = classe;      }
	public void setMultiplicite( String multi)     { this.multiplicite = multi; }
	public void setRole        ( String role)      { this.role = role;          }
	public void setNavigable   ( boolean nav)      { this.navigable = nav;      }

	@Override
	public boolean equals(Object o)
	{
		if ( this == o ) return true;

		if ( !(o instanceof Extremite) ) return false;

		Extremite ext = (Extremite)o;

		return this.classe.equals(ext.classe);
	}

	@Override
	public int hashCode()
	{
		return Objects.hashCode(this.classe.getNom());
	}


}
