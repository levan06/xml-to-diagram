package AppliXmlToDiagramme.srcMetier;

<<<<<<< HEAD
/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

=======
/** Visibilités UML et symbole associé dans les signatures. */
>>>>>>> main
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
