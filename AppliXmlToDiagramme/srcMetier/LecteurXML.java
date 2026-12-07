package AppliXmlToDiagramme.srcMetier;

import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.JDOMException;
import org.jdom2.input.SAXBuilder;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class LecteurXML {

    public static void main(String[] args) {

        // Création du lecteur XML
        SAXBuilder saxBuilder = new SAXBuilder();

        // Chemin du fichier XML depuis la racine du projet
        File fichierXML = new File(
            "AppliXmlToDiagramme/srcMetier/diagramme.xml"
        );

        try {

            // Vérifier l'existence du fichier
            if (!fichierXML.exists()) {
                System.out.println("Erreur : fichier XML introuvable !");
                System.out.println(
                    "Chemin recherché : " +
                    fichierXML.getAbsolutePath()
                );
                return;
            }

            // Lecture du fichier XML
            Document document = saxBuilder.build(fichierXML);

            // Récupération de la racine
            Element racine = document.getRootElement();

            System.out.println("===== DIAGRAMME UML =====");

            // Récupération des classes
            List<Element> classes = racine.getChildren("classe");

            for (Element classe : classes) {

                String nomClasse = classe.getAttributeValue("nom");
                String x = classe.getAttributeValue("x");
                String y = classe.getAttributeValue("y");

                System.out.println("\nClasse : " + nomClasse);
                System.out.println("Position : X=" + x + ", Y=" + y);

                // Récupération des attributs
                List<Element> attributs =
                    classe.getChildren("attribut");

                System.out.println("Attributs :");

                for (Element attribut : attributs) {

                    String nom = attribut.getAttributeValue("nom");
                    String type = attribut.getAttributeValue("type");
                    String visibilite =
                        attribut.getAttributeValue("visibilite");

                    System.out.println(
                        "  " + visibilite + " " + nom + " : " + type
                    );
                }

                // Récupération des méthodes
                List<Element> methodes =
                    classe.getChildren("methode");

                System.out.println("Méthodes :");

                for (Element methode : methodes) {

                    String nom = methode.getAttributeValue("nom");
                    String retour = methode.getAttributeValue("retour");
                    String visibilite =
                        methode.getAttributeValue("visibilite");

                    System.out.println(
                        "  " + visibilite + " " + nom + "() : " + retour
                    );
                }
            }

            // Récupération des relations
            List<Element> relations = racine.getChildren("relation");

            System.out.println("\n===== RELATIONS =====");

            for (Element relation : relations) {

                String type = relation.getAttributeValue("type");
                String source = relation.getAttributeValue("source");
                String cible = relation.getAttributeValue("cible");

                System.out.println(
                    source + " --(" + type + ")--> " + cible
                );
            }

            System.out.println("\nLecture XML terminée avec succès !");

        } catch (JDOMException | IOException e) {

            System.out.println(
                "Erreur lors de la lecture du XML : " + e.getMessage()
            );
        }
    }
}
