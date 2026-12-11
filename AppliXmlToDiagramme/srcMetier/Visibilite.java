package AppliXmlToDiagramme.srcMetier;

/** Visibilités UML et symbole associé dans les signatures. */
public enum Visibilite
{
	PUBLIQUE ('+'),
	PRIVEE   ('-'),
	PROTEGEE ('#'),
	PAQUETAGE('~');

	private final char symbole;

	private Visibilite(char symbole)
	{
		this.symbole = symbole;
	}

	public char getSymbole() { return this.symbole; }
}
