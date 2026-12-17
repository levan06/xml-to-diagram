package AppliXmlToDiagramme.srcControleur;

import AppliXmlToDiagramme.srcDTO.*;
import AppliXmlToDiagramme.srcMetier.*;
import AppliXmlToDiagramme.srcService.ExportPDF;
import AppliXmlToDiagramme.srcXML.LecteurXML;
import java.awt.Component;
import java.awt.Dimension;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFileChooser;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

/** 
 * Contrôleur principal de l'application.
 */
public class ControleurPrincipal
{
	private File fichierCourant;
	private Diagramme diagramme;
	private ExportPDF exportPDF;
	private int classeSelectionnee = -1;
	private LecteurXML lecteurXML;
	private ArrayList<String> classesSupprimees;

	public ControleurPrincipal()
	{
		this.diagramme = new Diagramme();
	}

	public File getFichierCourant() { return fichierCourant; }

	/** 
	 * Ouvre un fichier XML.
	 * @param parent le composant parent.
	 * @return le fichier ouvert, ou null si l'opération est annulée.
	 */
	public File ouvrir(Component parent)
	{
		// Le sélecteur démarre dans le dossier contenant les exemples XML.
		JFileChooser choix = new JFileChooser(new File("./AppliXmlToDiagramme/ressources"));

		if (choix.showOpenDialog(parent) == JFileChooser.APPROVE_OPTION)
		{
			fichierCourant = choix.getSelectedFile();
			this.classesSupprimees = new ArrayList<>();
			return fichierCourant;
		}
		return null;
	}

	/** 
	 * Enregistre le diagramme dans un nouveau fichier.
	 * @param parent le composant parent.
	 * @return le fichier où le diagramme est enregistré, ou null si l'opération est annulée.
	 */
	public File enregistrerSous(Component parent)
	{
		JFileChooser choix = new JFileChooser(new File("./AppliXmlToDiagramme/ressources"));
		
		if (choix.showSaveDialog(parent) == JFileChooser.APPROVE_OPTION) {
			return choix.getSelectedFile();
		}
		return null;
	}

	/** 
	 * Enregistre le diagramme dans un fichier existant.
	 * @param fichier le fichier où le diagramme est enregistré.
	 * @return true si l'opération est réussie, false sinon.
	 */
	public boolean enregistrer(File fichier)
	{
		// Le lecteur conserve aussi le document XML chargé et sait le réécrire.
		if (this.lecteurXML == null || this.diagramme == null || fichier == null) return false;
		if (!this.lecteurXML.sauvegarder(fichier, this.diagramme, this.classesSupprimees)) return false;
		this.fichierCourant = fichier;
		return true;
	}
	
	/** 
	 * Enregistre le diagramme dans un nouveau fichier.
	 * @param fichier le fichier où le diagramme est enregistré.
	 * @return true si l'opération est réussie, false sinon.
	 */
	public boolean enregistrerSous(File fichier)
	{
		return this.lecteurXML != null && this.diagramme != null && fichier != null
			&& this.lecteurXML.sauvegarderSous(fichier, this.diagramme, this.classesSupprimees);
	}
	
	/** 
	 * Lit un fichier XML.
	 * @param fichierXml le fichier XML à lire.
	 * @return un tableau contenant le contenu lu et le nom du fichier.
	 */
	public String[] lireXml(File fichierXml)
	{
		LecteurXML lecteur = new LecteurXML(fichierXml);
		String[] tab_rep = new String[2];
		tab_rep[0] = lecteur.lireXml();
		tab_rep[1] = fichierXml.getName();
		return tab_rep;
	}

	/** 
	 * Ajoute une classe au diagramme.
	 * @param classe la classe à ajouter.
	 */
	public void ajouterClasse(ClasseUML classe)
	{
		this.diagramme.ajouterClasse(classe);
	}

	/** 
	 * Crée une nouvelle classe.
	 * @param nom le nom de la classe.
	 * @param stereo le stéréotype de la classe.
	 */
	public void creerClasse(String nom, String stereo)
	{
		Stereotype stereotype = null;

		if (stereo != null && !stereo.isBlank())
		{
			try
			{
				stereotype = Stereotype.valueOf(stereo.trim().toUpperCase());
			}
			catch (IllegalArgumentException e)
			{
				throw new IllegalArgumentException("Stéréotype invalide : " + stereo, e);
			}
		}

		ClasseUML classe = new ClasseUML(nom);

		if (stereotype != null)
		{
			classe.setStereotype(stereotype);
		}
		
		classe.setPosition(10, 10);

		this.ajouterClasse(classe);
	}

	public void suprrimerClasse()
	{
		if (this.classeSelectionnee >= 0 && this.classeSelectionnee < this.diagramme.getClasses().size())
		{
			ClasseUML classeSupprimee = this.classe(this.classeSelectionnee);
			this.classesSupprimees.add(classeSupprimee.getNom());

			// Retire les relations incidentes pour éviter qu'elles référencent une classe absente.
			for (int i = this.diagramme.getRelations().size() - 1; i >= 0; i--)
			{
				Relation relation = this.diagramme.getRelations().get(i);
				if (relation.getSource().getClasse() == classeSupprimee ||
					relation.getCible().getClasse() == classeSupprimee)
				{
					this.diagramme.supprimerRelation(i);
				}
			}

			this.diagramme.supprimerClasse(this.classeSelectionnee);
			this.classeSelectionnee = -1;
		}
	}

	public boolean exporter(Component parent, Component composant, Dimension tailleReelle, double zoom)
		throws IOException
	{
		return this.exportPDF.exporter(parent, composant, tailleReelle, zoom);
	}

	public int getNombreClasses()
	{
		return this.diagramme == null ? 0 : this.diagramme.getClasses().size();
	}

	/** 
	 * Retourne le nom d'une classe.
	 * @param index l'indice de la classe.
	 * @return le nom de la classe.
	 */
	public String getNomClasse(int index)
	{
		return this.classe(index).getNom();
	}

	/** 
	 * Retourne le stéréotype d'une classe.
	 * @param index l'indice de la classe.
	 * @return le stéréotype de la classe.
	 */
	public String getStereotypeClasse(int index)
	{
		Stereotype stereotype = this.classe(index).getStereotype();
		return stereotype == null ? "" : stereotype.getLibelle();
	}

	/** 
	 * Retourne la position X d'une classe.
	 * @param index l'indice de la classe.
	 * @return la position X de la classe.
	 */
	public int getXClasse(int index)
	{
		return this.classe(index).getX();
	}

	/** 
	 * Retourne la position Y d'une classe.
	 * @param index l'indice de la classe.
	 * @return la position Y de la classe.
	 */
	public int getYClasse(int index)
	{
		return this.classe(index).getY();
	}

	/** 
	 * Déplace une classe dans le diagramme.
	 * @param index l'indice de la classe.
	 * @param x la nouvelle abscisse de la classe.
	 * @param y la nouvelle ordonnée de la classe.
	 */
	public void deplacerClasse(int index, int x, int y)
	{
		this.classe(index).setPosition(x, y);
	}

	/** 
	 * Retourne les attributs d'une classe.
	 * @param index l'indice de la classe.
	 * @return une liste contenant les attributs de la classe.
	 */
	public List<String> getAttributsClasse(int index)
	{
		List<String> attributs = new ArrayList<>();
		for (Attribut attribut : this.classe(index).getAttributs())
		{
			attributs.add(attribut.toString());
		}
		return attributs;
	}

	public Attribut getAttributClasse(int indexClasse, int indexAttribut)
	{
		return this.classe(indexClasse).getAttributs().get(indexAttribut);
	}

	public List<String> getAttributsDiagramme(int index)
	{
		return formaterMembresPourDiagramme(this.classe(index).getAttributs());
	}

	/** Modifie l'affichage d'un attribut sans le supprimer de la classe. */
	public void setAttributAffiche(int indexClasse, int indexAttribut, boolean affiche)
	{
		this.classe(indexClasse).getAttributs().get(indexAttribut).setAffiche(affiche);
	}

	/** Indique si l'attribut est actuellement visible dans le diagramme. */
	public boolean isAttributAffiche(int indexClasse, int indexAttribut)
	{
		return this.classe(indexClasse).getAttributs().get(indexAttribut).isAffiche();
	}

	/** Indique si un attribut d'une classe est statique. */
	public boolean isAttributStatiqueClasse(int indexClasse, int indexAttribut)
	{
		// L'index reçu correspond à la liste filtrée affichée dans le diagramme.
		int indexVisible = 0;
		for (Attribut attribut : this.classe(indexClasse).getAttributs())
		{
			if (!attribut.isAffiche()) continue;
			if (indexVisible++ == indexAttribut) return attribut.isStatic();
		}
		return false;
	}

	/** Indique si une méthode d'une classe est statique. */
	public boolean isMethodeStatiqueClasse(int indexClasse, int indexMethode)
	{
		return this.classe(indexClasse).getMethodes().get(indexMethode).isStatique();
	}

	/** 
	 * Retourne les méthodes d'une classe.
	 * @param index l'indice de la classe.
	 * @return une liste contenant les méthodes de la classe.
	 */
	public List<String> getMethodesClasse(int index)
	{
		List<String> methodes = new ArrayList<>();
		for (Methode methode : this.classe(index).getMethodes())
		{
			methodes.add(methode.toString());
		}
		return methodes;
	}

	public Methode getMethodeClasse(int indexClasse, int indexMethode)
	{
		return this.classe(indexClasse).getMethodes().get(indexMethode);
	}

	public List<String> getMethodesDiagramme(int index)
	{
		return formaterMembresPourDiagramme(this.classe(index).getMethodes());
	}

	/** Modifie l'affichage d'une méthode sans la supprimer de la classe. */
	public void setMethodeAffiche(int indexClasse, int indexMethode, boolean affiche)
	{
		this.classe(indexClasse).getMethodes().get(indexMethode).setAffiche(affiche);
	}

	/** Indique si la méthode est actuellement visible dans le diagramme. */
	public boolean isMethodeAffiche(int indexClasse, int indexMethode)
	{
		return this.classe(indexClasse).getMethodes().get(indexMethode).isAffiche();
	}

	private List<String> formaterMembresPourDiagramme(List<? extends Membre> membres)
	{
		List<String> lignes = new ArrayList<>();
		for (Membre membre : membres)
		{
			// Les membres masqués restent dans le modèle, mais ne sont pas dessinés.
			if (!membre.isAffiche()) continue;
			StringBuilder ligne = new StringBuilder(membre.toString());
			if (!membre.getStereotypes().isEmpty())
			{
				ligne.append(" «");
				for (int i = 0; i < membre.getStereotypes().size(); i++)
				{
					if (i > 0)
					{
						ligne.append(", ");
					}
					ligne.append(membre.getStereotypes().get(i));
				}
				ligne.append('»');
			}
			lignes.add(ligne.toString());
		}
		return lignes;
	}

	/** 
	 * Sélectionne une classe dans le diagramme.
	 * @param index l'indice de la classe.
	 */
	public void selectionnerClasse(int index)
	{
		this.classe(index);
		this.classeSelectionnee = index;
	}

	public int getClasseSelectionnee()
	{
		return this.classeSelectionnee;
	}

	public String getNomRelation(int indexRel)
	{
		if ( indexRel < 0 || indexRel >= this.diagramme.getRelations().size() )
		{
			System.out.println("Index relations out of bound");
			return "";
		}

		return this.diagramme.getRelations().get(indexRel).getNom();
	}

	public int getNombreRelations()
	{
		return this.diagramme == null ? 0 : this.diagramme.getRelations().size();
	}

	/** 
	 * Retourne l'indice de la classe source d'une relation.
	 * @param relationIndex l'indice de la relation.
	 * @return l'indice de la classe source.
	 */
	public int getIndexClasseSourceRelation(int relationIndex)
	{
		return this.diagramme.getClasses().indexOf(
			this.diagramme.getRelations().get(relationIndex).getSource().getClasse());
	}

	/** 
	 * Retourne l'indice de la classe cible d'une relation.
	 * @param relationIndex l'indice de la relation.
	 * @return l'indice de la classe cible.
	 */
	public int getIndexClasseCibleRelation(int relationIndex)
	{
		return this.diagramme.getClasses().indexOf(
			this.diagramme.getRelations().get(relationIndex).getCible().getClasse());
	}

	/** 
	 * Retourne le type d'une relation.
	 * @param relationIndex l'indice de la relation.
	 * @return le type de la relation.
	 */
	public String getTypeRelation(int relationIndex)
	{
		return this.diagramme.getRelations().get(relationIndex).getType().toString();
	}

	public int getIndexTypeRelation(int relationIndex)
	{
		return this.diagramme.getRelations().get(relationIndex).getType().ordinal();
	}

	/** 
	 * Retourne la multiplicité de la source d'une relation.
	 * @param relationIndex l'indice de la relation.
	 * @return la multiplicité de la source.
	 */
	public String getMultipliciteSourceRelation(int relationIndex)
	{
		return this.diagramme.getRelations().get(relationIndex).getSource().getMultiplicite();
	}

	/** 
	 * Retourne la multiplicité de la cible d'une relation.
	 * @param relationIndex l'indice de la relation.
	 * @return la multiplicité de la cible.
	 */
	public String getMultipliciteCibleRelation(int relationIndex)
	{
		return this.diagramme.getRelations().get(relationIndex).getCible().getMultiplicite();
	}

	/**
	 * Retourne une classe du diagramme.
	 * @param index l'indice de la classe.
	 * @return la classe correspondante.
	 */
	public String getRoleSourceRelation(int relationIndex)
	{
		return this.diagramme.getRelations().get(relationIndex).getSource().getRole();
	}

	public String getRoleCibleRelation(int relationIndex)
	{
		return this.diagramme.getRelations().get(relationIndex).getCible().getRole();
	}

	private ClasseUML classe(int index)
	{
		// Centralise la validation des indices avant tout accès au modèle.
		if (this.diagramme == null || index < 0 || index >= this.diagramme.getClasses().size())
		{
			throw new IllegalArgumentException("Indice de classe invalide : " + index);
		}
		return this.diagramme.getClasses().get(index);
	}

	/**
	 * Charge un diagramme à partir d'un fichier.
	 * @param fichier le fichier contenant le diagramme.
	 * @return true si le diagramme a été chargé avec succès, false sinon.
	 */
	public boolean chargerDiagramme(File fichier)
	{
		// Ne remplace le diagramme courant que si le nouveau fichier a été lu.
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
		// Supprime le modèle et le lecteur pour qu'aucune donnée de l'ancien fichier ne subsiste.
		this.diagramme = null;
		this.lecteurXML = null;
		this.classeSelectionnee = -1;
	}

	/** 
	 * Retourne si les méthodes d'une classe sont visibles.
	 * @param index l'indice de la classe.
	 * @return true si les méthodes sont visibles, false sinon.
	 */
	public boolean isMethodesVisible(int index) { return this.classe(index).isMethodesVisible(); }
	/** 
	 * Retourne si les attributs d'une classe sont visibles.
	 * @param index l'indice de la classe.
	 * @return true si les attributs sont visibles, false sinon.
	 */
	public boolean isAttributsVisible(int index) { return this.classe(index).isAttributsVisible(); }
	/** 
	 * Définit si les méthodes d'une classe sont visibles.
	 * @param index l'indice de la classe.
	 * @param visible true si les méthodes doivent être visibles, false sinon.
	 */
	public void setMethodesVisible(int index, boolean visible) { this.classe(index).setMethodesVisible(visible); }
	/** 
	 * Définit si les attributs d'une classe sont visibles.
	 * @param index l'indice de la classe.
	 * @param visible true si les attributs doivent être visibles, false sinon.
	 */
	public void setAttributsVisible(int index, boolean visible) { this.classe(index).setAttributsVisible(visible); }

	/** 
	 * Retourne l'indice de la classe source d'une relation.
	 * @param relationIndex l'indice de la relation.
	 * @return l'indice de la classe source.
	 */
	public void addAttribut(int indexClasse, String nom, String type, String visibiliteTexte,
		boolean estFinal, boolean estStatic, String stereotypes)
	{
		Attribut attribut = creerAttribut(nom, type, visibiliteTexte, estFinal, estStatic, stereotypes);
		ClasseUML classe = this.classe(indexClasse);
		classe.getAttributs().add(attribut);
		if (this.lecteurXML != null && !this.lecteurXML.addAttribut(classe.getNom(), attribut))
		{
			classe.getAttributs().remove(attribut);
			throw new IllegalStateException("Impossible d'enregistrer l'attribut dans le fichier XML.");
		}
	}

	public void modifierAttribut(int indexClasse, int indexAttribut, String nom, String type,
		String visibiliteTexte, boolean estFinal, boolean estStatic, String stereotypes)
	{
		List<Attribut> attributs = this.classe(indexClasse).getAttributs();
		if (indexAttribut < 0 || indexAttribut >= attributs.size())
		{
			throw new IllegalArgumentException("Indice d'attribut invalide : " + indexAttribut);
		}

		Attribut attribut = creerAttribut(nom, type, visibiliteTexte, estFinal, estStatic, stereotypes);
		ClasseUML classe = this.classe(indexClasse);
		if (this.lecteurXML != null
			&& !this.lecteurXML.modifierAttribut(classe.getNom(), indexAttribut, attribut))
		{
			throw new IllegalStateException("Impossible de modifier l'attribut dans le fichier XML.");
		}
		attributs.set(indexAttribut, attribut);
	}

	private Attribut creerAttribut(String nom, String type, String visibiliteTexte,
		boolean estFinal, boolean estStatic, String stereotypes)
	{
		Visibilite visibilite = convertirVisibilite(visibiliteTexte);
		Attribut attribut = new Attribut(nom, type, visibilite, estStatic, true, estFinal);
		ajouterStereotypes(attribut, stereotypes);
		return attribut;
	}

	/** 
	 * Supprime un attribut d'une classe.
	 * @param indexClasse l'indice de la classe.
	 * @param indexAttribut l'indice de l'attribut à supprimer.
	 */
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

	/** 
	 * Ajoute une méthode à une classe.
	 * @param indexClasse l'indice de la classe.
	 * @param nom le nom de la méthode.
	 * @param type le type de retour de la méthode.
	 * @param visibiliteTexte le texte représentant la visibilité de la méthode.
	 * @param texteParametres le texte représentant les paramètres de la méthode.
	 */
	public void addMethode(int indexClasse, String nom, String type, String visibiliteTexte,
	                       String texteParametres, boolean estFinal, boolean estStatic)
	{
		Methode methode = creerMethode(nom, type, visibiliteTexte, texteParametres, estFinal, estStatic);
		ClasseUML classe = this.classe(indexClasse);
		classe.getMethodes().add(methode);
		if (this.lecteurXML != null && !this.lecteurXML.addMethode(classe.getNom(), methode))
		{
			classe.getMethodes().remove(methode);
			throw new IllegalStateException("Impossible d'enregistrer la méthode dans le fichier XML.");
		}
	}

	public void modifierMethode(int indexClasse, int indexMethode, String nom, String type,
		String visibiliteTexte, String texteParametres, boolean estFinal, boolean estStatic, String stereotypes)
	{
		List<Methode> methodes = this.classe(indexClasse).getMethodes();
		if (indexMethode < 0 || indexMethode >= methodes.size())
		{
			throw new IllegalArgumentException("Indice de méthode invalide : " + indexMethode);
		}

		Methode ancienneMethode = methodes.get(indexMethode);
		Methode methode = creerMethode(nom, type, visibiliteTexte, texteParametres, estFinal, estStatic);
		methode.setAbstraite(ancienneMethode.isAbstraite());
		ajouterStereotypes(methode, stereotypes);
		ClasseUML classe = this.classe(indexClasse);
		if (this.lecteurXML != null
			&& !this.lecteurXML.modifierMethode(classe.getNom(), indexMethode, methode))
		{
			throw new IllegalStateException("Impossible de modifier la méthode dans le fichier XML.");
		}
		methodes.set(indexMethode, methode);
	}

	private Methode creerMethode(String nom, String type, String visibiliteTexte,
		String texteParametres, boolean estFinal, boolean estStatic)
	{
		Methode methode = new Methode(nom, type, convertirVisibilite(visibiliteTexte),
			estStatic, true, false, (Parametre) null);
		methode.setFinale(estFinal);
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
		return methode;
	}

	private Visibilite convertirVisibilite(String texte)
	{
		switch (texte)
		{
			case "Private": return Visibilite.PRIVEE;
			case "Protected": return Visibilite.PROTEGEE;
			default: return Visibilite.PUBLIQUE;
		}
	}

	private void ajouterStereotypes(Membre membre, String stereotypes)
	{
		if (stereotypes == null || stereotypes.trim().isEmpty())
		{
			return;
		}

		for (String stereotype : stereotypes.split(","))
		{
			membre.ajouterStereotype(stereotype);
		}
	}

	/** 
	 * Supprime une méthode d'une classe.
	 * @param indexClasse l'indice de la classe.
	 * @param indexMethode l'indice de la méthode à supprimer.
	 */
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

	public void ajouterRelation( ExtremiteDTO dtoSource, ExtremiteDTO dtoCible, int typeRel )
	{
		Extremite relSrc, relCib;
		ClasseUML classeSrc, classeCib;
		int indexClasseSrc, indexClasseCib;
		String roleSrc, roleCib;
		Relation rel;


		indexClasseSrc = dtoSource.indexClasse();
		indexClasseCib = dtoCible .indexClasse();

		if ( indexClasseSrc < 0 || indexClasseSrc >= this.getNombreClasses() ||
		     indexClasseCib < 0 || indexClasseCib >= this.getNombreClasses()    )
		{
			System.out.println("index classe outOfBound");
			return;
		}
		
		classeSrc = this.diagramme.getClasses().get(indexClasseSrc);
		classeCib = this.diagramme.getClasses().get(indexClasseCib);
		
		if ( TypeRelation.values()[typeRel] == TypeRelation.ASSOCIATION )
		{
			roleSrc = dtoSource.role();
			roleCib = dtoCible .role();
		}
		else
		{
			roleSrc = null;
			roleCib = null;
		}

		


		relSrc = new Extremite( classeSrc, dtoSource.multiplicite(), roleSrc, dtoSource.navigable() );
		relCib = new Extremite( classeCib, dtoCible .multiplicite(), roleCib, dtoCible .navigable() );

		rel = new Relation( relSrc, relCib, TypeRelation.values()[typeRel] );

		this.diagramme.ajouterRelation(rel);
	}

	public void modifierRelation( int indexRel, ExtremiteDTO dtoSource, ExtremiteDTO dtoCible, int indexTypeRel )
	{

		TypeRelation typeRel = TypeRelation.values()[indexTypeRel];

		this.diagramme.modifierRelation( indexRel, dtoSource.indexClasse(), 'S', dtoSource.multiplicite(), typeRel, dtoSource.role());
		this.diagramme.modifierRelation( indexRel, dtoCible .indexClasse(), 'C', dtoCible .multiplicite(), typeRel, dtoCible .role());
		
	}
}
