package AppliXmlToDiagramme.srcXML;

import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.JDOMException;
import org.jdom2.input.SAXBuilder;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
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

public class LecteurXML {

	private File fichierXML;

	public LecteurXML( File fichier )
	{
		this.fichierXML = fichier;
	}

	public String lireXml(){
	
		String sRet = "";

		// Création du lecteur XML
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
			Element racine = new SAXBuilder().build(fichierXML).getRootElement();
			Diagramme diagramme = new Diagramme(fichierXML);

			// Hashmap : nom de la calsse => ClasseUML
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
					classe.getAttributs().add(new Attribut(element.getAttributeValue("nom"), 
														   element.getAttributeValue("type"),
										   visibilite(element.getAttributeValue("visibilite"))));
				}

				// Boucle sur les methodes de la classe
				for (Element element : elementClasse.getChildren("methode"))
				{
					Methode methode = new Methode( element.getAttributeValue("nom"),
											       valeur(element.getAttributeValue("retour"), "void"),
												   valeur(element.getAttributeValue("visibilite"), ""));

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
							new Extremite(classes.get(source), valeur(element.getAttributeValue("multipliciteSource"), "1"), "", false),
							new Extremite(classes.get(cible), valeur(element.getAttributeValue("multipliciteCible"), "1"), "", false),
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

	private int entier(String valeur) 
	{
		try { return Integer.parseInt(valeur); } catch (NumberFormatException e) { return 0; }
	}

	private String valeur(String valeur, String defaut) { return valeur == null ? defaut : valeur; }

	private Visibilite visibilite(String texte)
	{
		if ("-".equals(texte)) return Visibilite.PRIVEE;
		if ("#".equals(texte)) return Visibilite.PROTEGEE;
		if ("~".equals(texte)) return Visibilite.PAQUETAGE;
		return Visibilite.PUBLIQUE;
	}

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
}
