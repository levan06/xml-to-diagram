package AppliXmlToDiagramme.srcControleur;

import AppliXmlToDiagramme.srcDTO.*;
import AppliXmlToDiagramme.srcMetier.*;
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
	private LecteurXML lecteurXML;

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
			return choix.getSelectedFile();
		}
		return null;
	}

	public boolean enregistrer(File fichier)
	{
		if (this.lecteurXML == null || this.diagramme == null || fichier == null) return false;
		if (!this.lecteurXML.sauvegarder(fichier, this.diagramme)) return false;
		this.fichierCourant = fichier;
		return true;
	}

	public boolean enregistrerSous(File fichier)
	{
		return this.lecteurXML != null && this.diagramme != null && fichier != null
			&& this.lecteurXML.sauvegarderSous(fichier, this.diagramme);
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
		LecteurXML lecteur = new LecteurXML(fichier);
		Diagramme diagrammeCharge = lecteur.lireDiagramme();
		if (diagrammeCharge == null) return false;

		this.lecteurXML = lecteur;
		this.diagramme = diagrammeCharge;
		this.fichierCourant = fichier;
		this.classeSelectionnee = -1;
		return true;
	}

	public void reinitialiserDiagramme()
	{
		// Remet le diagramme courant à null ou vide selon la structure de ControleurPrincipal
		this.diagramme = null;
		this.lecteurXML = null;
		this.classeSelectionnee = -1;
	}

	public boolean isMethodesVisible(int index) { return this.classe(index).isMethodesVisible(); }
	public boolean isAttributsVisible(int index) { return this.classe(index).isAttributsVisible(); }
	public void setMethodesVisible(int index, boolean visible) { this.classe(index).setMethodesVisible(visible); }
	public void setAttributsVisible(int index, boolean visible) { this.classe(index).setAttributsVisible(visible); }


	public void addAttribut(int indexClasse, String nom, String type,
	                        String visibiliteTexte, boolean estFinal)
	{
		Visibilite visibilite;
		switch (visibiliteTexte)
		{
			case "Private": visibilite = Visibilite.PRIVEE; break;
			case "Protected": visibilite = Visibilite.PROTEGEE; break;
			default: visibilite = Visibilite.PUBLIQUE; break;
		}

		Attribut attribut = new Attribut(nom, type, visibilite, false, true, estFinal);
		ClasseUML classe = this.classe(indexClasse);
		classe.getAttributs().add(attribut);
		if (this.lecteurXML != null && !this.lecteurXML.addAttribut(classe.getNom(), attribut))
		{
			classe.getAttributs().remove(attribut);
			throw new IllegalStateException("Impossible d'enregistrer l'attribut dans le fichier XML.");
		}
	}

	public void supprimerAttribut(int indexClasse, int indexAttribut)
	{
		List<Attribut> attributs = this.classe(indexClasse).getAttributs();
		if (indexAttribut < 0 || indexAttribut >= attributs.size())
		{
			throw new IllegalArgumentException("Indice d'attribut invalide : " + indexAttribut);
		}
		Attribut attribut = attributs.remove(indexAttribut);
		if (this.lecteurXML != null &&
			!this.lecteurXML.supprimerAttribut(this.classe(indexClasse).getNom(), indexAttribut))
		{
			attributs.add(indexAttribut, attribut);
			throw new IllegalStateException("Impossible de supprimer l'attribut du fichier XML.");
		}
	}

	public void addMethode(int indexClasse, String nom, String type, String visibiliteTexte,
	                       String texteParametres)
	{
		Visibilite visibilite;
		switch (visibiliteTexte)
		{
			case "Private": visibilite = Visibilite.PRIVEE; break;
			case "Protected": visibilite = Visibilite.PROTEGEE; break;
			default: visibilite = Visibilite.PUBLIQUE; break;
		}

		Methode methode = new Methode(nom, type, visibilite, false, true, false, (Parametre) null);
		if (texteParametres != null && !texteParametres.trim().isEmpty())
		{
			for (String texteParametre : texteParametres.split(","))
			{
				String[] morceaux = texteParametre.trim().split(":", 2);
				if (morceaux.length != 2 || morceaux[0].trim().isEmpty() || morceaux[1].trim().isEmpty())
				{
					throw new IllegalArgumentException(
						"Paramètre invalide : « " + texteParametre.trim() + " ». Format attendu : nom : type"
					);
				}
				methode.getParametres().add(new Parametre(morceaux[0].trim(), morceaux[1].trim()));
			}
		}
		ClasseUML classe = this.classe(indexClasse);
		classe.getMethodes().add(methode);
		if (this.lecteurXML != null && !this.lecteurXML.addMethode(classe.getNom(), methode))
		{
			classe.getMethodes().remove(methode);
			throw new IllegalStateException("Impossible d'enregistrer la méthode dans le fichier XML.");
		}
	}

	public void supprimerMethode(int indexClasse, int indexMethode)
	{
		List<Methode> methodes = this.classe(indexClasse).getMethodes();
		if (indexMethode < 0 || indexMethode >= methodes.size())
		{
			throw new IllegalArgumentException("Indice de méthode invalide : " + indexMethode);
		}
		Methode methode = methodes.remove(indexMethode);
		if (this.lecteurXML != null &&
			!this.lecteurXML.supprimerMethode(this.classe(indexClasse).getNom(), indexMethode))
		{
			methodes.add(indexMethode, methode);
			throw new IllegalStateException("Impossible de supprimer la méthode du fichier XML.");
		}
	}

	public void addRelation( ExtremiteDTO dtoSource, ExtremiteDTO dtoCible, int typeRel )
	{
		Extremite relSrc, relCib;
		ClasseUML classeSrc, classeCib;
		int indexClasseSrc, indexClasseCib;
		String role;
		Relation rel;


		indexClasseSrc = dtoSource.indexClasse();
		indexClasseCib = dtoCible .indexClasse();

		if ( indexClasseSrc < 0 || indexClasseSrc >= this.getNombreClasses() )
		{
			System.out.println("Erreur Classe introuvable");
			return;
		}
		
		classeSrc = this.diagramme.getClasses().get(indexClasseSrc);
		classeCib = this.diagramme.getClasses().get(indexClasseCib);
		
		if ( TypeRelation.values()[typeRel] == TypeRelation.ASSOCIATION )
			role = dtoSource.role();
		else
			role = null;


		relSrc = new Extremite( classeSrc, dtoSource.multiplicite(), role, dtoSource.navigable() );
		relCib = new Extremite( classeCib, dtoCible .multiplicite(), role, dtoCible .navigable() );


		rel = new Relation( relSrc, relCib, TypeRelation.values()[typeRel] );

		if ( this.diagramme.getRelations().contains(rel) )
		{
			System.out.println("Erreur : Relation existante");
			return;
		}

		this.diagramme.ajouterRelation(rel);
	}
}
