package AppliXmlToDiagramme.srcMetier;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

/** Modèle d'un diagramme UML. */
public class Diagramme
{
    private final List<ClasseUML> classes;
    private final List<Relation>  relations;
	
	private boolean modifie;
	private ElementDiagramme selection;

	/**
	 * @param fichier le fichier XML associé au diagramme.
	 */
	public Diagramme()
	{
		this.classes   = new ArrayList<>();
		this.relations = new ArrayList<>();
	}


    public List<ClasseUML>  getClasses  () { return Collections.unmodifiableList(classes);   }
    public List<Relation>   getRelations() { return Collections.unmodifiableList(relations); }
	public boolean          isModifie   () { return this.modifie;   }
	public ElementDiagramme getSelection() { return this.selection; }

	public void ajouterClasse    ( ClasseUML cls) { this.classes.add(cls);      }

	public void ajouterRelation  ( Relation  rel)
	{ 
		if ( this.relations.contains(rel) )
			return;

		this.relations.add(rel);
	}

	public void modifierRelation( int indexRel, int indexClasse, char ext, String multi, TypeRelation typeRel, String role)
	{
		if ( indexRel < 0 || indexRel >= this.relations.size() )
			return;
		
		if ( indexClasse < 0 || indexClasse >= this.classes.size() )
			return;
		
		ClasseUML classe = this.classes.get(indexClasse);

		this.relations.get(indexRel).setClasse(ext, classe);

		this.relations.get(indexRel).setType(typeRel);
		
		this.relations.get(indexRel).setMultiplicite(ext, multi);

		this.relations.get(indexRel).setRole(ext, role);
	}

	public void supprimerRelation( int indexRel )
	{
		if ( indexRel < 0 || indexRel >= this.relations.size() )
			return;
		
		this.relations.remove(indexRel);
	}


	public void supprimerClasse  ( ClasseUML cls) { this.classes.remove(cls);   }
	public void supprimerClasse  ( int i)         { this.classes.remove(i);     }
	public void supprimerRelation( Relation rel)  { this.relations.remove(rel); }

}
