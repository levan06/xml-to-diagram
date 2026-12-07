package AppliXmlToDiagramme.srcXML;

import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.JDOMException;
import org.jdom2.input.SAXBuilder;

import java.io.File;
import java.io.IOException;
import java.util.List;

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
}
