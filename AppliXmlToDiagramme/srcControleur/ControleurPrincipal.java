package AppliXmlToDiagramme.srcControleur;

import AppliXmlToDiagramme.srcMetier.Attribut;
import AppliXmlToDiagramme.srcMetier.ClasseUML;
import AppliXmlToDiagramme.srcMetier.Diagramme;
import AppliXmlToDiagramme.srcMetier.Methode;
import AppliXmlToDiagramme.srcMetier.Stereotype;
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
		return this.diagramme == null ? 0 : this.diagramme.getClasses().size();
	}

	public String getNomClasse(int index)
	{
		return this.classe(index).getNom();
	}

	public String getStereotypeClasse(int index)
	{
		Stereotype stereotype = this.classe(index).getStereotype();
		return stereotype == null ? "" : stereotype.getLibelle();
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
		return this.diagramme == null ? 0 : this.diagramme.getRelations().size();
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

	public String getMultipliciteSourceRelation(int relationIndex)
	{
		return this.diagramme.getRelations().get(relationIndex).getSource().getMultiplicite();
	}

	public String getMultipliciteCibleRelation(int relationIndex)
	{
		return this.diagramme.getRelations().get(relationIndex).getCible().getMultiplicite();
	}

	private ClasseUML classe(int index)
	{
		if (this.diagramme == null || index < 0 || index >= this.diagramme.getClasses().size())
		{
			throw new IllegalArgumentException("Indice de classe invalide : " + index);
		}
		return this.diagramme.getClasses().get(index);
	}

	public boolean chargerDiagramme(File fichier)
	{
		this.diagramme = new LecteurXML(fichier).lireDiagramme();
		this.classeSelectionnee = -1;
		return this.diagramme != null;
	}

	public void reinitialiserDiagramme()
	{
		// Remet le diagramme courant à null ou vide selon la structure de ControleurPrincipal
		this.diagramme = null;
		this.classeSelectionnee = -1;
	}

	public boolean isMethodesVisible(int index) { return this.classe(index).isMethodesVisible(); }
	public boolean isAttributsVisible(int index) { return this.classe(index).isAttributsVisible(); }
	public void setMethodesVisible(int index, boolean visible) { this.classe(index).setMethodesVisible(visible); }
	public void setAttributsVisible(int index, boolean visible) { this.classe(index).setAttributsVisible(visible); }
}
