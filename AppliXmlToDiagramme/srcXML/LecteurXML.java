package AppliXmlToDiagramme.srcXML;

import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.JDOMException;
import org.jdom2.input.SAXBuilder;
import org.jdom2.output.Format;
import org.jdom2.output.XMLOutputter;

import java.io.File;
import java.io.IOException;
import java.io.FileOutputStream;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import AppliXmlToDiagramme.srcMetier.Attribut;
import AppliXmlToDiagramme.srcMetier.ClasseUML;
import AppliXmlToDiagramme.srcMetier.Diagramme;
import AppliXmlToDiagramme.srcMetier.Methode;
import AppliXmlToDiagramme.srcMetier.Parametre;
import AppliXmlToDiagramme.srcMetier.Relation;
import AppliXmlToDiagramme.srcMetier.Stereotype;
import AppliXmlToDiagramme.srcMetier.TypeRelation;
import AppliXmlToDiagramme.srcMetier.Visibilite;
import AppliXmlToDiagramme.srcMetier.Extremite;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

/** Lit un diagramme XML, le convertit en modèle et écrit les modifications. */
public class LecteurXML {

	private File fichierXML;
	private Document document;

	public LecteurXML( File fichier )
	{
		this.fichierXML = fichier;
	}

	public String lireXml(){
	
		String sRet = "";

		// Cette méthode produit un résumé texte ; lireDiagramme construit le modèle UML.
		SAXBuilder saxBuilder = new SAXBuilder();

		// Chemin du fichier XML depuis la racine du projet

		try {

			// Vérifier l'existence du fichier
			if (this.fichierXML == null) { return null; }

			// Lecture du fichier XML
			Document document = saxBuilder.build(this.fichierXML);

			// Récupération de la racine
			Element racine = document.getRootElement();

			sRet += "===== DIAGRAMME UML ===== \n";

			// Récupération des classes
			List<Element> classes = racine.getChildren("classe");

			for (Element classe : classes) {

				String nomClasse = classe.getAttributeValue("nom");
				String x = classe.getAttributeValue("x");
				String y = classe.getAttributeValue("y");

				sRet += "\nClasse : " + nomClasse + "\n";
				sRet += "Position : X=" + x + ", Y=" + y + "\n";

				// Récupération des attributs
				List<Element> attributs =
					classe.getChildren("attribut");

				sRet += "Attributs :\n";

				for (Element attribut : attributs) {

					String nom = attribut.getAttributeValue("nom");
					String type = attribut.getAttributeValue("type");
					String visibilite =
						attribut.getAttributeValue("visibilite");

					sRet += "  " + visibilite + " " + nom + " : " + type + "\n";
				}

				// Récupération des méthodes
				List<Element> methodes =
					classe.getChildren("methode");

				sRet += "Méthodes :\n";

				for (Element methode : methodes) {

					String nom = methode.getAttributeValue("nom");
					String retour = methode.getAttributeValue("retour");
					String visibilite =
						methode.getAttributeValue("visibilite");

					sRet += "  " + visibilite + " " + nom + "() : " + retour + "\n";
				}
			}

			// Récupération des relations
			List<Element> relations = racine.getChildren("relation");

			sRet += "\n===== RELATIONS ===== \n";

			for (Element relation : relations) {

				String type = relation.getAttributeValue("type");
				String source = relation.getAttributeValue("source");
				String cible = relation.getAttributeValue("cible");

				sRet += source + " --(" + type + ")--> " + cible + "\n";
			}

			sRet += "\nLecture XML terminée avec succès !\n";

		} catch (JDOMException | IOException e) {

			return null;
		}

		return sRet;
	}

	/** Construit le modèle du diagramme à partir du fichier XML. */
	public Diagramme lireDiagramme()
	{
		if (fichierXML == null) return null;

		try
		{
			// Recupere la racine du diagramme
			this.document = new SAXBuilder().build(fichierXML);
			Element racine = this.document.getRootElement();
			Diagramme diagramme = new Diagramme();

			// L'index par nom permet de relier ensuite les extrémités aux objets classe.
			Map<String, ClasseUML> classes = new HashMap<>();

			// Boucke sur les elements de la racine (classes)
			for (Element elementClasse : racine.getChildren("classe"))
			{
				// Recupere le nom de la classe
				String nom = elementClasse.getAttributeValue("nom");
				if (nom == null) continue;

				// Creer l'objet classe avec le nom recuperee
				ClasseUML classe = new ClasseUML(nom);
				classe.setPosition(entier(elementClasse.getAttributeValue("x")), entier(elementClasse.getAttributeValue("y")));

				// Les stéréotypes sont stockés sous la forme <stereotype nom="..."/>.
				for (Element elementStereotype : elementClasse.getChildren("stereotype"))
				{
					Stereotype stereotype = stereotype(elementStereotype.getAttributeValue("nom"));
					if (stereotype != null)
					{
						classe.setStereotype(stereotype);
						break;
					}
				}
				
				// Boucle sur les attribut de la classe
				for (Element element : elementClasse.getChildren("attribut"))
				{
					Attribut attribut = new Attribut(element.getAttributeValue("nom"),
													   element.getAttributeValue("type"),
										   visibilite(element.getAttributeValue("visibilite")),
										   Boolean.parseBoolean(element.getAttributeValue("statique")),
										   true, Boolean.parseBoolean(element.getAttributeValue("final")));
					for (Element elementStereotype : element.getChildren("stereotype"))
					{
						attribut.ajouterStereotype(elementStereotype.getAttributeValue("nom"));
					}
					classe.getAttributs().add(attribut);
				}

				// Boucle sur les methodes de la classe
				for (Element element : elementClasse.getChildren("methode"))
				{
					Methode methode = new Methode( element.getAttributeValue("nom"),
											       valeur(element.getAttributeValue("retour"), "void"),
												   valeur(element.getAttributeValue("visibilite"), ""));
					methode.setStatique(Boolean.parseBoolean(element.getAttributeValue("statique")));
					methode.setFinale(Boolean.parseBoolean(element.getAttributeValue("final")));
					methode.setAbstraite(Boolean.parseBoolean(element.getAttributeValue("abstraite")));

					for (Element elementStereotype : element.getChildren("stereotype"))
					{
						methode.ajouterStereotype(elementStereotype.getAttributeValue("nom"));
					}

					// Boucle sur les parametres de la methode
					for (Element param : element.getChildren("parametre"))
					{
						methode.getParametres().add( new Parametre(param.getAttributeValue("nom"), 
													 param.getAttributeValue("type")));
					}

					// Ajouter la methode a la liste dans classe
					classe.getMethodes().add(methode);
				}

				// Ajouter la calsse dans le diagramme
				diagramme.ajouterClasse(classe);
				classes.put(nom, classe);
			}

			// Boucle sur les relations entre les classes
			for (Element element : racine.getChildren("relation"))
			{
				// Classe source et cible
				String source = element.getAttributeValue("source");
				String cible  = element.getAttributeValue("cible");

				try
				{
					if (classes.containsKey(source) && classes.containsKey(cible))
					{
						diagramme.ajouterRelation(new Relation(
							new Extremite(classes.get(source), valeur(element.getAttributeValue("multipliciteSource"), "1"),
								valeur(element.getAttributeValue("roleSource"), ""), false),
							new Extremite(classes.get(cible), valeur(element.getAttributeValue("multipliciteCible"), "1"),
								valeur(element.getAttributeValue("roleCible"), ""), false),
							TypeRelation.valueOf(element.getAttributeValue("type").toUpperCase())
						));
					}
				} catch (IllegalArgumentException e) { /* Type inconnu : on ignore cette relation. */ }
			}

			return diagramme;

		} catch (JDOMException | IOException e) {
			return null;
		}
	}

	/**
	 * @param valeur la valeur à convertir en entier.
	 * @return l'entier correspondant, ou 0 si la valeur est absente ou
	 */
	private int entier(String valeur) 
	{
		// Une coordonnée absente ou invalide correspond à la position initiale (0).
		try { return Integer.parseInt(valeur); } catch (NumberFormatException e) { return 0; }
	}

	/**
	 * @param valeur la valeur à convertir.
	 * @param defaut la valeur par défaut.
	 * @return la valeur convertie, ou la valeur par défaut si celle-ci est absente.
	 */
	private String valeur(String valeur, String defaut) { return valeur == null ? defaut : valeur; }

	/**
	 * @param texte le texte à convertir en visibilité.
	 * @return la visibilité correspondante, ou la visibilité publique si le texte est inconnu.
	 */
	private Visibilite visibilite(String texte)
	{
		// Les symboles UML sont conservés dans le XML ; les valeurs inconnues sont publiques.
		if ("-".equals(texte)) return Visibilite.PRIVEE;
		if ("#".equals(texte)) return Visibilite.PROTEGEE;
		if ("~".equals(texte)) return Visibilite.PAQUETAGE;
		return Visibilite.PUBLIQUE;
	}

	/**
	 * @param texte le texte à convertir en stéréotype.
	 * @return le stéréotype correspondant, ou null si le texte est inconnu.
	 */
	private Stereotype stereotype(String texte)
	{
		if (texte == null) return null;
		String normalise = texte.trim().toLowerCase().replace("é", "e").replace("è", "e");
		switch (normalise)
		{
			case "abstract": case "abstraite": case "abstrait": return Stereotype.ABSTRAITE;
			case "interface": return Stereotype.INTERFACE;
			case "enumeration": case "enum": return Stereotype.ENUMERATION;
			case "entity": return Stereotype.ENTITY;
			case "control": return Stereotype.CONTROL;
			case "boundary": return Stereotype.BOUNDARY;
			case "service": return Stereotype.SERVICE;
			case "repository": return Stereotype.REPOSITORY;
			default: return null;
		}
	}

	public boolean ajouterClasse(String nomClasse, String stereotype)
	{
		try
		{
			Document document = documentCourant();
			Element classe = trouverClasse(document, nomClasse);
			if (classe != null) return false;

			Element element = new Element("classe");
			element.setAttribute("nom", nomClasse);
			element.setAttribute("y", "10");
			element.setAttribute("x", "10");
			element.setAttribute("visibilite", "public");
			document.getRootElement().addContent(element);

			if (!stereotype.equals(""))
			{
				Element elementStereotype = new Element("stereotype");
				elementStereotype.setAttribute("nom", stereotype);
				element.addContent(elementStereotype);
			}		

			return this.ecrire(document);
		}
		catch (JDOMException | IOException e) { return false; }
	}

	/**
	 * @param nomClasse le nom de la classe à laquelle ajouter l'attribut.
	 * @param attribut l'attribut à ajouter.
	 * @return true si l'attribut a été ajouté avec succès, false sinon.
	 */
	public boolean addAttribut(String nomClasse, Attribut attribut)
	{
		try
		{
			Document document = documentCourant();
			Element classe = trouverClasse(document, nomClasse);
			if (classe == null) return false;

			Element element = new Element("attribut");
			element.setAttribute("nom", attribut.getNom());
			element.setAttribute("type", attribut.getType());
			element.setAttribute("visibilite", symbole(attribut.getVisibilite()));
			element.setAttribute("statique", String.valueOf(attribut.isStatique()));
			element.setAttribute("final", String.valueOf(attribut.isConstante()));
			for (String stereotype : attribut.getStereotypes())
			{
				Element elementStereotype = new Element("stereotype");
				elementStereotype.setAttribute("nom", stereotype);
				element.addContent(elementStereotype);
			}
			List<Element> methodes = classe.getChildren("methode");
			if (methodes.isEmpty()) classe.addContent(element);
			else classe.addContent(classe.indexOf(methodes.get(0)), element);
			return this.ecrire(document);
		}
		catch (JDOMException | IOException e) { return false; }
	}

	/** Remplace les données d'un attribut existant sans modifier sa position dans la classe. */
	public boolean modifierAttribut(String nomClasse, int indexAttribut, Attribut attribut)
	{
		try
		{
			Document document = documentCourant();
			Element classe = trouverClasse(document, nomClasse);
			if (classe == null) return false;
			List<Element> attributs = classe.getChildren("attribut");
			if (indexAttribut < 0 || indexAttribut >= attributs.size()) return false;

			Element element = attributs.get(indexAttribut);
			element.setAttribute("nom", attribut.getNom());
			element.setAttribute("type", attribut.getType());
			element.setAttribute("visibilite", symbole(attribut.getVisibilite()));
			element.setAttribute("statique", String.valueOf(attribut.isStatique()));
			element.setAttribute("final", String.valueOf(attribut.isConstante()));
			element.removeChildren("stereotype");
			for (String stereotype : attribut.getStereotypes())
			{
				Element elementStereotype = new Element("stereotype");
				elementStereotype.setAttribute("nom", stereotype);
				element.addContent(elementStereotype);
			}
			return ecrire(document);
		}
		catch (JDOMException | IOException e) { return false; }
	}

	/**
	 * @param classe la classe à ajouter.
	 * @return true si la classe a été ajoutée avec succès, false sinon.
	 */
	public boolean addClasse(ClasseUML classe)
	{
		try
		{
			Document document = documentCourant();
			if (classe == null) return false;

			Element element = new Element("classe");
			element.setAttribute("nom", classe.getNom());
			element.setAttribute("x", String.valueOf(classe.getX()));
			element.setAttribute("y", String.valueOf(classe.getY()));

			if (classe.getStereotype() != null)
			{
				Element elementStereotype = new Element("stereotype");
				elementStereotype.setAttribute("nom", classe.getStereotype().getLibelle());
				element.addContent(elementStereotype);
			}

			if (!classe.getAttributs().isEmpty())
			{
				for (Attribut attribut : classe.getAttributs())
				{
					Element elementAttribut = new Element("attribut");
					elementAttribut.setAttribute("nom", attribut.getNom());
					elementAttribut.setAttribute("type", attribut.getType());
					elementAttribut.setAttribute("visibilite", symbole(attribut.getVisibilite()));
					elementAttribut.setAttribute("statique", String.valueOf(attribut.isStatique()));
					elementAttribut.setAttribute("final", String.valueOf(attribut.isConstante()));
					for (String stereotype : attribut.getStereotypes())
					{
						Element elementStereotype = new Element("stereotype");
						elementStereotype.setAttribute("nom", stereotype);
						elementAttribut.addContent(elementStereotype);
					}
					element.addContent(elementAttribut);
				}
			}

			if (!classe.getMethodes().isEmpty())
			{
				for (Methode methode : classe.getMethodes())
				{
					Element elementMethode = new Element("methode");
					elementMethode.setAttribute("nom", methode.getNom());
					elementMethode.setAttribute("retour", methode.getType());
					elementMethode.setAttribute("visibilite", symbole(methode.getVisibilite()));
					elementMethode.setAttribute("statique", String.valueOf(methode.isStatique()));
					elementMethode.setAttribute("final", String.valueOf(methode.isFinale()));
					elementMethode.setAttribute("abstraite", String.valueOf(methode.isAbstraite()));
					for (String stereotype : methode.getStereotypes())
					{
						Element elementStereotype = new Element("stereotype");
						elementStereotype.setAttribute("nom", stereotype);
						elementMethode.addContent(elementStereotype);
					}

					if (!methode.getParametres().isEmpty())
					{
						for (Parametre parametre : methode.getParametres())
						{
							Element elementParametre = new Element("parametre");
							elementParametre.setAttribute("nom", parametre.getNom());
							elementParametre.setAttribute("type", parametre.getType());
							elementMethode.addContent(elementParametre);
						}
					}

					element.addContent(elementMethode);
				}
			}

			document.getRootElement().addContent(element);
			return ecrire(document);
		}
		catch (JDOMException | IOException e) { return false; }
	}

	/**
	 * @param nomClasse le nom de la classe à laquelle supprimer l'attribut.
	 * @param indexAttribut l'indice de l'attribut à supprimer.
	 * @return true si l'attribut a été supprimé avec succès, false sinon.
	 */
	public boolean supprimerAttribut(String nomClasse, int indexAttribut)
	{
		try
		{
			Document document = documentCourant();
			Element classe = trouverClasse(document, nomClasse);
			if (classe == null) return false;
			List<Element> attributs = classe.getChildren("attribut");
			if (indexAttribut < 0 || indexAttribut >= attributs.size()) return false;
			classe.removeContent(attributs.get(indexAttribut));
			return ecrire(document);
		}
		catch (JDOMException | IOException e) { return false; }
	}

	/**
	 * @param nomClasse le nom de la classe à laquelle ajouter la méthode.
	 * @param methode la méthode à ajouter.
	 * @return true si la méthode a été ajoutée avec succès, false sinon.
	 */
	public boolean addMethode(String nomClasse, Methode methode)
	{
		try
		{
			Document document = documentCourant();
			Element classe = trouverClasse(document, nomClasse);
			if (classe == null) return false;

			Element element = new Element("methode");
			element.setAttribute("nom", methode.getNom());
			element.setAttribute("retour", methode.getType());
			element.setAttribute("visibilite", symbole(methode.getVisibilite()));
			element.setAttribute("statique", String.valueOf(methode.isStatique()));
			element.setAttribute("final", String.valueOf(methode.isFinale()));
			element.setAttribute("abstraite", String.valueOf(methode.isAbstraite()));
			for (String stereotype : methode.getStereotypes())
			{
				Element elementStereotype = new Element("stereotype");
				elementStereotype.setAttribute("nom", stereotype);
				element.addContent(elementStereotype);
			}
			for (Parametre parametre : methode.getParametres())
			{
				Element elementParametre = new Element("parametre");
				elementParametre.setAttribute("nom", parametre.getNom());
				elementParametre.setAttribute("type", parametre.getType());
				element.addContent(elementParametre);
			}
			classe.addContent(element);
			return ecrire(document);
		}
		catch (JDOMException | IOException e) { return false; }
	}

	/** Remplace les données d'une méthode existante sans modifier sa position dans la classe. */
	public boolean modifierMethode(String nomClasse, int indexMethode, Methode methode)
	{
		try
		{
			Document document = documentCourant();
			Element classe = trouverClasse(document, nomClasse);
			if (classe == null) return false;
			List<Element> methodes = classe.getChildren("methode");
			if (indexMethode < 0 || indexMethode >= methodes.size()) return false;

			Element element = methodes.get(indexMethode);
			element.setAttribute("nom", methode.getNom());
			element.setAttribute("retour", methode.getType());
			element.setAttribute("visibilite", symbole(methode.getVisibilite()));
			element.setAttribute("statique", String.valueOf(methode.isStatique()));
			element.setAttribute("final", String.valueOf(methode.isFinale()));
			element.setAttribute("abstraite", String.valueOf(methode.isAbstraite()));
			element.removeChildren("stereotype");
			element.removeChildren("parametre");
			for (String stereotype : methode.getStereotypes())
			{
				Element elementStereotype = new Element("stereotype");
				elementStereotype.setAttribute("nom", stereotype);
				element.addContent(elementStereotype);
			}
			for (Parametre parametre : methode.getParametres())
			{
				Element elementParametre = new Element("parametre");
				elementParametre.setAttribute("nom", parametre.getNom());
				elementParametre.setAttribute("type", parametre.getType());
				element.addContent(elementParametre);
			}
			return ecrire(document);
		}
		catch (JDOMException | IOException e) { return false; }
	}

	/**
	 * @param nomClasse le nom de la classe à laquelle supprimer la méthode.
	 * @param indexMethode l'indice de la méthode à supprimer.
	 * @return true si la méthode a été supprimée avec succès, false sinon.
	 */
	public boolean supprimerMethode(String nomClasse, int indexMethode)
	{
		try
		{
			Document document = documentCourant();
			Element classe = trouverClasse(document, nomClasse);
			if (classe == null) return false;
			List<Element> methodes = classe.getChildren("methode");
			if (indexMethode < 0 || indexMethode >= methodes.size()) return false;
			classe.removeContent(methodes.get(indexMethode));
			return ecrire(document);
		}
		catch (JDOMException | IOException e) { return false; }
	}

	/**
	 * @param document le document XML.
	 * @param nomClasse le nom de la classe à trouver.
	 * @return l'élément XML correspondant à la classe, ou null si elle n'existe pas.
	 */
	private Element trouverClasse(Document document, String nomClasse)
	{
		for (Element classe : document.getRootElement().getChildren("classe"))
		{
			if (nomClasse.equals(classe.getAttributeValue("nom"))) return classe;
		}
		return null;
	}

	private Document documentCourant() throws JDOMException, IOException
	{
		if (this.document == null) this.document = new SAXBuilder().build(this.fichierXML);
		return this.document;
	}

	private boolean ecrire(Document document) throws IOException
	{
		// Les éditions restent en mémoire jusqu'au clic sur « Enregistrer ».
		this.document = document;
		return true;
	}

	/**
	 * @param fichier le fichier dans lequel écrire les changements.
	 * @param diagramme le diagramme à sauvegarder.
	 * @param classesSupprimees la liste des indices des classes supprimées.
	 * @return true si les changements ont été sauvegardés avec succès, false sinon.
	 */
	public boolean sauvegarder(File fichier, Diagramme diagramme, ArrayList<String> classesSupprimees)
	{
		return ecrireVers(fichier, diagramme, true, classesSupprimees);
	}

	/**
	 * @param fichier le fichier dans lequel écrire les changements.
	 * @param diagramme le diagramme à sauvegarder.
	 * @param classesSupprimees la liste des indices des classes supprimées.
	 * @return true si les changements ont été sauvegardés avec succès, false sinon.
	 */
	public boolean sauvegarderSous(File fichier, Diagramme diagramme , ArrayList<String> classesSupprimees)
	{
		return ecrireVers(fichier, diagramme, false, classesSupprimees);
	}

	/**
	 * @param fichier le fichier dans lequel écrire les changements.
	 * @param diagramme le diagramme à sauvegarder.
	 * @param remplacerFichierCourant true si le fichier courant doit être remplacé, false sinon.
	 * @param classesSupprimees la liste des indices des classes supprimées.
	 * @return true si les changements ont été sauvegardés avec succès, false sinon.
	 */
	private boolean ecrireVers(File fichier, Diagramme diagramme, boolean remplacerFichierCourant, ArrayList<String> classesSupprimees)
	{
		// Les positions proviennent du modèle ; les autres données XML sont conservées.
		if (this.document == null || fichier == null) return false;
		for (ClasseUML classeModele : diagramme.getClasses())
		{
			Element classeXml = trouverClasse(this.document, classeModele.getNom());
			if (classeXml != null)
			{
				classeXml.setAttribute("x", String.valueOf(classeModele.getX()));
				classeXml.setAttribute("y", String.valueOf(classeModele.getY()));
			}
			if (classeXml == null)
			{
				this.addClasse(classeModele);
			}
		}

		for (String nomClasse : classesSupprimees)
		{
			Element classeXml = trouverClasse(this.document, nomClasse);

			if (classeXml != null)
			{
				this.document.getRootElement().removeContent(classeXml);
			}
		}

		try (FileOutputStream sortie = new FileOutputStream(fichier))
		{
			new XMLOutputter(Format.getPrettyFormat()).output(this.document, sortie);
			if (remplacerFichierCourant) this.fichierXML = fichier;
			return true;
		}
		catch (IOException e) { return false; }
	}

	/**
	 * @param visibilite la visibilité pour laquelle obtenir le symbole.
	 * @return le symbole correspondant à la visibilité.
	 */
	private String symbole(Visibilite visibilite)
	{
		return String.valueOf(visibilite.getSymbole());
	}

}
