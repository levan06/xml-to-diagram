package AppliXmlToDiagramme.srcMetier;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.io.File;

/** Modèle d'un diagramme UML. */
public class Diagramme
{
    private final List<ClasseUML> classes;
    private final List<Relation>  relations;
	
	private File fichier;
	private boolean modifie;
	private ElementDiagramme selection;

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


	public void ajouterClasse  ( ClasseUML cls) { classes  .add(cls); }
	public void ajouterRelation( Relation  rel) { relations.add(rel); }
}
