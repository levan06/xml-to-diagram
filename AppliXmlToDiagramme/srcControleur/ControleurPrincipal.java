package AppliXmlToDiagramme.srcControleur;

import AppliXmlToDiagramme.srcMetier.ClasseUML;
import AppliXmlToDiagramme.srcMetier.Diagramme;
import AppliXmlToDiagramme.srcXML.LecteurXML;
import java.awt.Component;
import java.io.File;
import javax.swing.JFileChooser;

/** Coordonne les actions principales de l'application. */
public class ControleurPrincipal
{
	private File fichierCourant;
	private Diagramme diagramme;

	public ControleurPrincipal()
	{
		this.diagramme = new Diagramme(null);
	}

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

	public void ajouterClasse(ClasseUML classe)
	{
		this.diagramme.ajouterClasse(classe);
	}

	public Diagramme getDiagramme() { return diagramme; }

	public Diagramme chargerDiagramme(File fichier)
	{
		this.diagramme = new LecteurXML(fichier).lireDiagramme();
		return this.diagramme;
	}
}
