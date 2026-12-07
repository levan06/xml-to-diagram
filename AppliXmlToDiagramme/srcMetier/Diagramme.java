package AppliXmlToDiagramme.srcMetier;

import java.util.ArrayList;
import java.util.List;

/** Modèle d'un diagramme UML. */
public class Diagramme {
    private final List<ClasseUML> classes = new ArrayList<>();
    private final List<Relation> relations = new ArrayList<>();

    public List<ClasseUML> getClasses() { return classes; }
    public List<Relation> getRelations() { return relations; }
}
