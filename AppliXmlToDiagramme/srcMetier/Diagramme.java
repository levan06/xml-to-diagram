package AppliXmlToDiagramme.srcMetier;

import java.io.File;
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
	
	private File fichier;
	private boolean modifie;
	private ElementDiagramme selection;

	/** Initialise un diagramme vide et mémorise son fichier d'origine éventuel. */
	public Diagramme( File fichier )
	{
		this.fichier = fichier;
		
		this.classes   = new ArrayList<>();
		this.relations = new ArrayList<>();
	}


    public List<ClasseUML>  getClasses  () { return Collections.unmodifiableList(classes);   }
    public List<Relation>   getRelations() { return Collections.unmodifiableList(relations); }
	public boolean          isModifie   () { return this.modifie;   }
	public ElementDiagramme getSelection() { return this.selection; }


	public void ajouterClasse    ( ClasseUML cls) { this.classes.add(cls);      }
	public void ajouterRelation  ( Relation  rel) { this.relations.add(rel);    }

	public void supprimerClasse  ( ClasseUML cls) { this.classes.remove(cls);   }
	public void supprimerClasse  ( int i)         { this.classes.remove(i);     }
	public void supprimerRelation( Relation rel)  { this.relations.remove(rel); }
	public void supprimerRelation( int i)         { this.relations.remove(i);   }

}
