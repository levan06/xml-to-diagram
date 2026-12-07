package AppliXmlToDiagramme.srcMetier;

/** Relation entre deux classes UML. */
public class Relation {
    private final String source;
    private final String cible;
    private final TypeRelation type;

    public Relation(String source, String cible, TypeRelation type) {
        this.source = source; this.cible = cible; this.type = type;
    }
    public String getSource() { return source; }
    public String getCible() { return cible; }
    public TypeRelation getType() { return type; }
    public Boolean equals(Relation relation) { return this.source == relation.getSource() &&
                                                      this.cible  == relation.getCible()  &&
                                                      this.type   == relation.getType()   ? false : true; }
}
