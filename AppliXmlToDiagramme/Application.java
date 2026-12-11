package AppliXmlToDiagramme;

import AppliXmlToDiagramme.srcControleur.ControleurPrincipal;
import AppliXmlToDiagramme.srcIhm.FrameAppli;


public class Application
{
	public static void main(String[] argv)
	{
		ControleurPrincipal ctrl;
		FrameAppli frame;


		ctrl = new ControleurPrincipal();

		frame = new FrameAppli(ctrl);
	}
}
