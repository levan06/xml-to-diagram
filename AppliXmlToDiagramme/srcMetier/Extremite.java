package AppliXmlToDiagramme.srcMetier;

<<<<<<< HEAD
/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

=======
/** Représente un bout de relation : classe associée, rôle et multiplicité. */
>>>>>>> main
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


}
