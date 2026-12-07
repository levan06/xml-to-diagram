package AppliXmlToDiagramme.srcControleur;

import java.awt.Component;
import java.io.File;
import javax.swing.JFileChooser;
import AppliXmlToDiagramme.srcXML.LecteurXML;

/** Coordonne les actions principales de l'application. */
public class ControleurPrincipal
{
	private File fichierCourant;

	public File getFichierCourant() { return fichierCourant; }

	public File ouvrir(Component parent)
	{
		JFileChooser choix = new JFileChooser(new File("./AppliXmlToDiagramme/ressources"));

		if (choix.showOpenDialog(parent) == JFileChooser.APPROVE_OPTION)
		{
			fichierCourant = choix.getSelectedFile();
			return fichierCourant;
		}
		return null;
	}

	public File enregistrerSous(Component parent)
	{
		JFileChooser choix = new JFileChooser(new File("./AppliXmlToDiagramme/ressources"));
		if (choix.showSaveDialog(parent) == JFileChooser.APPROVE_OPTION) {
			fichierCourant = choix.getSelectedFile();
			return fichierCourant;
		}
		return null;
	}
	
	public String[] lireXml(File fichierXml)
	{
		LecteurXML lecteur = new LecteurXML(fichierXml);
		String[] tab_rep = new String[2];
		tab_rep[0] = lecteur.lireXml();
		tab_rep[1] = fichierXml.getName();
		return tab_rep;
	}
}
