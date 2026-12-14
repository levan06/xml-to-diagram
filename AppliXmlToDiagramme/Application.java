package AppliXmlToDiagramme;

import AppliXmlToDiagramme.srcControleur.ControleurPrincipal;
import AppliXmlToDiagramme.srcIhm.FrameAppli;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

/** Point d'entrée : prépare le contrôleur puis affiche la fenêtre principale. */
public class Application
{
	/**
	 * @param argv les arguments de la ligne de commande (non utilisés).
	 */
	public static void main(String[] argv)
	{
		ControleurPrincipal ctrl;
		FrameAppli frame;


		ctrl = new ControleurPrincipal();

		frame = new FrameAppli(ctrl);
	}
}
