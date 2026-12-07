package AppliXmlToDiagramme.srcMetier;

import java.util.ArrayList;
import java.util.List;

/** Modèle d'un diagramme UML. */
public class Diagramme
{
    private final List<ClasseUML> classes = new ArrayList<>();
    private final List<Relation> relations = new ArrayList<>();

    public List<ClasseUML> getClasses() { return classes; }
    public List<Relation> getRelations() { return relations; }

    public void setClasse(ClasseUML classe)
    {
        if (classe != null) classes.add(classe);
    }

    public void setRelation(Relation relation)
    {
        if (relation != null) relations.add(relation);
    }

}
