package AppliXmlToDiagramme.srcIhm;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.io.File;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class PanelStructure extends JPanel
{
	private FrameAppli frameMere;

	private JLabel      lblTitre;
	private JPanel      pnlEntete;
	private JTabbedPane tabPaneOnglets;
	private JTextArea   txtAreaZoneXml;
	private JTree       treeArbreXml;

	public PanelStructure(FrameAppli frameMere)
	{
		this.frameMere = frameMere;

		this.setLayout(new BorderLayout());
		this.setPreferredSize(new Dimension(350, 0));

		this.lblTitre = new JLabel("Structure (XML)");
		this.lblTitre.setFont(new Font("SansSerif", Font.BOLD, 13));

		this.pnlEntete = new JPanel(new BorderLayout());
		this.pnlEntete.setBackground(new Color(238, 238, 238));

		this.txtAreaZoneXml = new JTextArea();
		this.txtAreaZoneXml.setFont(new Font("Monospaced", Font.PLAIN, 13));
		this.txtAreaZoneXml.setBackground(Color.WHITE);
		this.txtAreaZoneXml.setEditable(false);

		this.treeArbreXml = new JTree(new DefaultMutableTreeNode("Aucun XML"));
		this.treeArbreXml.setBackground(Color.WHITE);

		this.tabPaneOnglets = new JTabbedPane();
		this.tabPaneOnglets.setFont(new Font("SansSerif", Font.PLAIN, 12));		
        
        this.pnlEntete.add(this.lblTitre, BorderLayout.WEST);
		this.tabPaneOnglets.addTab("[Arbre XML]", new JScrollPane(this.treeArbreXml));
		this.add(this.pnlEntete, BorderLayout.NORTH);
		this.add(this.tabPaneOnglets, BorderLayout.CENTER);
	}

	public void afficherArborescenceXml(File fichier)
	{
		if (fichier == null)
		{
			return;
		}

		try
		{
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document doc = builder.parse(fichier);
			doc.getDocumentElement().normalize();

			DefaultMutableTreeNode racine = this.construireNoeud(doc.getDocumentElement());
			this.treeArbreXml.setModel(new DefaultTreeModel(racine));
		}
		catch (Exception ex)
		{
			this.treeArbreXml.setModel(new DefaultTreeModel(new DefaultMutableTreeNode("Erreur XML")));
		}
	}

	private DefaultMutableTreeNode construireNoeud(Node noeud)
	{
		String nomBalise = noeud.getNodeName().toLowerCase();

		if (nomBalise.equals("classe") && noeud instanceof Element)
		{
			Element elemClasse = (Element) noeud;
			String nomClasse = elemClasse.getAttribute("nom");
			if (nomClasse.isEmpty())
			{
				nomClasse = "Classe";
			}

			DefaultMutableTreeNode noeudClasse = new DefaultMutableTreeNode(nomClasse);
			DefaultMutableTreeNode noeudAttributs = new DefaultMutableTreeNode("Attributs");
			DefaultMutableTreeNode noeudMethodes = new DefaultMutableTreeNode("Méthodes");

			remplirMembresClasse(elemClasse, noeudAttributs, noeudMethodes);

			noeudClasse.add(noeudAttributs);
			noeudClasse.add(noeudMethodes);
			return noeudClasse;
		}

		if (nomBalise.equals("relation") && noeud instanceof Element)
		{
			return construireNoeudRelation((Element) noeud);
		}

		DefaultMutableTreeNode arbreNoeud = new DefaultMutableTreeNode(noeud.getNodeName());
		NodeList enfants = noeud.getChildNodes();

		for (int i = 0; i < enfants.getLength(); i++)
		{
			Node enfant = enfants.item(i);

			if (enfant.getNodeType() == Node.ELEMENT_NODE)
			{
				arbreNoeud.add(construireNoeud(enfant));
			}
			else if (enfant.getNodeType() == Node.TEXT_NODE)
			{
				String texte = enfant.getTextContent().trim();

				if (!texte.isEmpty())
				{
					arbreNoeud.add(new DefaultMutableTreeNode(texte));
				}
			}
		}

		return arbreNoeud;
	}

	private DefaultMutableTreeNode construireNoeudRelation(Element elemRelation)
	{
		String nom = elemRelation.getAttribute("nom");
		String titre = nom.isEmpty() ? "relation" : "relation : " + nom;
		DefaultMutableTreeNode noeudRelation = new DefaultMutableTreeNode(titre);

		NamedNodeMap attrs = elemRelation.getAttributes();
		for (int i = 0; i < attrs.getLength(); i++)
		{
			Node attr = attrs.item(i);
			if (!attr.getNodeName().equalsIgnoreCase("nom"))
			{
				noeudRelation.add(new DefaultMutableTreeNode(attr.getNodeName() + " = " + attr.getNodeValue()));
			}
		}

		NodeList enfants = elemRelation.getChildNodes();
		for (int i = 0; i < enfants.getLength(); i++)
		{
			Node enfant = enfants.item(i);
			if (enfant.getNodeType() == Node.ELEMENT_NODE)
			{
				noeudRelation.add(construireNoeud(enfant));
			}
		}

		return noeudRelation;
	}

	private void remplirMembresClasse(Element elemClasse, DefaultMutableTreeNode noeudAttributs, DefaultMutableTreeNode noeudMethodes)
	{
		NodeList enfants = elemClasse.getChildNodes();

		for (int i = 0; i < enfants.getLength(); i++)
		{
			Node enfant = enfants.item(i);

			if (enfant.getNodeType() != Node.ELEMENT_NODE)
			{
				continue;
			}

			String tag = enfant.getNodeName().toLowerCase();

			if (tag.equals("attributs"))
			{
				ajouterEnfantsMembres(enfant, noeudAttributs, false);
			}
			else if (tag.equals("attribut"))
			{
				noeudAttributs.add(new DefaultMutableTreeNode(lireMembre((Element) enfant, false)));
			}
			else if (tag.equals("methodes") || tag.equals("méthodes"))
			{
				ajouterEnfantsMembres(enfant, noeudMethodes, true);
			}
			else if (tag.equals("methode") || tag.equals("méthode"))
			{
				noeudMethodes.add(new DefaultMutableTreeNode(lireMembre((Element) enfant, true)));
			}
		}
	}

	private void ajouterEnfantsMembres(Node conteneur, DefaultMutableTreeNode cible, boolean estMethode)
	{
		NodeList enfants = conteneur.getChildNodes();

		for (int i = 0; i < enfants.getLength(); i++)
		{
			Node enfant = enfants.item(i);

			if (enfant.getNodeType() == Node.ELEMENT_NODE)
			{
				cible.add(new DefaultMutableTreeNode(lireMembre((Element) enfant, estMethode)));
			}
		}
	}

	private String lireMembre(Element elem, boolean estMethode)
	{
		String visibilite = elem.getAttribute("visibilite");
		if (visibilite.isEmpty())
		{
			visibilite = elem.getAttribute("visibilité");
		}

		String nom = elem.getAttribute("nom");
		if (nom.isEmpty())
		{
			nom = elem.getTextContent().trim();
		}

		String typeInfo = "";
		if (estMethode)
		{
			typeInfo = elem.getAttribute("retour");
			if (typeInfo.isEmpty())
			{
				typeInfo = elem.getAttribute("typeRetour");
			}
			if (typeInfo.isEmpty())
			{
				typeInfo = elem.getAttribute("type");
			}
		}
		else
		{
			typeInfo = elem.getAttribute("type");
		}

		StringBuilder sb = new StringBuilder();
		if (!visibilite.isEmpty())
		{
			sb.append(visibilite).append(" ");
		}

		sb.append(nom);

		if (!typeInfo.isEmpty())
		{
			sb.append(" : ").append(typeInfo);
		}

		return sb.toString();
	}
}