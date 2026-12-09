package AppliXmlToDiagramme.srcControleur;

import AppliXmlToDiagramme.srcMetier.Attribut;
import AppliXmlToDiagramme.srcMetier.ClasseUML;
import AppliXmlToDiagramme.srcMetier.Diagramme;
import AppliXmlToDiagramme.srcMetier.Methode;
import AppliXmlToDiagramme.srcMetier.Visibilite;
import AppliXmlToDiagramme.srcXML.LecteurXML;
import java.awt.Component;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFileChooser;

/** Coordonne les actions principales de l'application. */
public class ControleurPrincipal
{
	private File fichierCourant;
	private Diagramme diagramme;
	private int classeSelectionnee = -1;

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

	public int getNombreClasses()
	{
		return this.diagramme.getClasses().size();
	}

	public String getNomClasse(int index)
	{
		return this.classe(index).getNom();
	}

	public int getXClasse(int index)
	{
		return this.classe(index).getX();
	}

	public int getYClasse(int index)
	{
		return this.classe(index).getY();
	}

	public void deplacerClasse(int index, int x, int y)
	{
		this.classe(index).setPosition(x, y);
	}

	public List<String> getAttributsClasse(int index)
	{
		List<String> attributs = new ArrayList<>();
		for (Attribut attribut : this.classe(index).getAttributs())
		{
			attributs.add(attribut.toString());
		}
		return attributs;
	}

	public List<String> getMethodesClasse(int index)
	{
		List<String> methodes = new ArrayList<>();
		for (Methode methode : this.classe(index).getMethodes())
		{
			methodes.add(methode.toString());
		}
		return methodes;
	}

	public void ajouterAttributClasse(int index, String nom, String type, String visibilite)
	{
		this.classe(index).getAttributs().add(new Attribut(nom, type, convertirVisibilite(visibilite)));
	}

	public void ajouterMethodeClasse(int index, String nom, String type, String visibilite)
	{
		this.classe(index).getMethodes().add(new Methode(nom, type, symboleVisibilite(visibilite)));
	}

	public void supprimerAttributClasse(int classeIndex, int attributIndex)
	{
		this.classe(classeIndex).getAttributs().remove(attributIndex);
	}

	public void supprimerMethodeClasse(int classeIndex, int methodeIndex)
	{
		this.classe(classeIndex).getMethodes().remove(methodeIndex);
	}

	public void selectionnerClasse(int index)
	{
		this.classe(index);
		this.classeSelectionnee = index;
	}

	public int getClasseSelectionnee()
	{
		return this.classeSelectionnee;
	}

	public int getNombreRelations()
	{
		return this.diagramme.getRelations().size();
	}

	public int getIndexClasseSourceRelation(int relationIndex)
	{
		return this.diagramme.getClasses().indexOf(
			this.diagramme.getRelations().get(relationIndex).getSource().getClasse());
	}

	public int getIndexClasseCibleRelation(int relationIndex)
	{
		return this.diagramme.getClasses().indexOf(
			this.diagramme.getRelations().get(relationIndex).getCible().getClasse());
	}

	public String getTypeRelation(int relationIndex)
	{
		return this.diagramme.getRelations().get(relationIndex).getType().toString();
	}

	private ClasseUML classe(int index)
	{
		if (index < 0 || index >= this.diagramme.getClasses().size())
		{
			throw new IllegalArgumentException("Indice de classe invalide : " + index);
		}
		return this.diagramme.getClasses().get(index);
	}

	private Visibilite convertirVisibilite(String texte)
	{
		if ("Public".equals(texte) || "+".equals(texte)) return Visibilite.PUBLIQUE;
		if ("Private".equals(texte) || "-".equals(texte)) return Visibilite.PRIVEE;
		if ("Protected".equals(texte) || "#".equals(texte)) return Visibilite.PROTEGEE;
		return Visibilite.PAQUETAGE;
	}

	private String symboleVisibilite(String texte)
	{
		if ("Public".equals(texte)) return "+";
		if ("Private".equals(texte)) return "-";
		if ("Protected".equals(texte)) return "#";
		return "";
	}

	public boolean chargerDiagramme(File fichier)
	{
		Diagramme diagrammeCharge = new LecteurXML(fichier).lireDiagramme();
		if (diagrammeCharge == null)
		{
			return false;
		}
		this.diagramme = diagrammeCharge;
		this.classeSelectionnee = -1;
		return true;
	}
}
