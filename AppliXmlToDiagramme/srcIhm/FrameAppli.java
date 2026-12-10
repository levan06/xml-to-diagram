package AppliXmlToDiagramme.srcIhm;

import AppliXmlToDiagramme.srcControleur.ControleurPrincipal;
import java.awt.*;
import java.io.File;
import javax.swing.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

public class FrameAppli extends JFrame
{
	private PanelTravail   panel;
	private PanelTop       panelTop;
	private PanelPropriete panelPropriete;
	private PanelStructure panelStructure;

	private JMenuBar menuBarDown;
	private JLabel   nomFichierOuvert;

	private String fichierXML;

	private ControleurPrincipal ctrl;

	public FrameAppli(ControleurPrincipal ctrl)
	{
		this.setTitle("XmlToDiagram");
		this.setMinimumSize(new Dimension(900, 600));
		this.setExtendedState(JFrame.MAXIMIZED_BOTH);

		this.ctrl           = ctrl;
		this.panel          = new PanelTravail(this);
		this.panelTop       = new PanelTop(this);
		this.panelPropriete = new PanelPropriete(this);
		this.panelPropriete.setVisible(false);
		this.panelStructure = new PanelStructure(this);
		this.panelStructure.setVisible(false);

		this.setJMenuBar(new MaBarreMenu(this));
		this.menuBarDown      = new JMenuBar();
		this.nomFichierOuvert = new JLabel("Aucun fichier ouvert");

		this.setLayout(new BorderLayout());

		this.menuBarDown.add(this.nomFichierOuvert);

		this.add(this.panelTop,       BorderLayout.NORTH);
		this.add(this.panel,          BorderLayout.CENTER);
		this.add(this.panelPropriete, BorderLayout.EAST);
		this.add(this.panelStructure, BorderLayout.WEST);
		this.add(this.menuBarDown,    BorderLayout.SOUTH);

		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(true);
	}

	public JPanel getPanel()
	{
		return this.panel;
	}

	public ControleurPrincipal getCtrl()
	{
		return this.ctrl;
	}

	public void changerPanel(PanelTravail panel)
	{
		this.remove(this.panel);

		this.panel = panel;
		this.add(this.panel, BorderLayout.CENTER);
		this.revalidate();
		this.repaint();
	}

	public void afficherProprietes()
	{
		this.panelPropriete.setVisible(true);
	}

	public void cacherProprietes()
	{
		this.panelPropriete.setVisible(false);
	}

	private boolean estFichierXml(File fichier)
	{
		if (fichier == null || !fichier.isFile())
		{
			return false;
		}
		String nom = fichier.getName().toLowerCase();
		return nom.endsWith(".xml");
	}

	private Document parserDocumentXml(File fichier)
	{
		try
		{
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document doc = builder.parse(fichier);
			doc.getDocumentElement().normalize();
			return doc;
		}
		catch (Exception ex)
		{
			return null;
		}
	}

	private void reinitialiserSansXml(String messageErreur)
	{
		this.fichierXML = null;
		this.nomFichierOuvert.setText("Aucun fichier ouvert");
		this.panelPropriete.setVisible(false);
		this.panelPropriete.setClasse(-1);
		this.panelStructure.effacerArborescence();
		this.panelStructure.setVisible(false);

		if (this.ctrl != null)
		{
			this.ctrl.reinitialiserDiagramme();
		}

		if (this.panel != null)
		{
			this.panel.removeAll();
		}
		this.changerPanel(new PanelTravail(this));

		if (messageErreur != null)
		{
			JOptionPane.showMessageDialog(this, messageErreur, "Erreur", JOptionPane.ERROR_MESSAGE);
		}
	}

	public void lireXml()
	{
		File fichier = this.ctrl.ouvrir(this);
		if (fichier == null)
		{
			return;
		}

		if (!estFichierXml(fichier))
		{
			reinitialiserSansXml("Le fichier sélectionné n'est pas un fichier XML.");
			return;
		}

		Document doc = parserDocumentXml(fichier);
		if (doc == null || !this.ctrl.chargerDiagramme(fichier))
		{
			reinitialiserSansXml("Erreur lors de la lecture du fichier XML");
			return;
		}

		this.fichierXML = fichier.getName();
		this.panelPropriete.setVisible(false);
		this.nomFichierOuvert.setText(this.fichierXML);

		this.panelStructure.afficherDocumentXml(doc);
		this.panelStructure.setVisible(true);

		PanelTravail nouveauPanel = new PanelTravail(this);
		nouveauPanel.rafraichir();
		this.changerPanel(nouveauPanel);
	}

	public void setClasse(int indexClasse)
	{
		this.ctrl.selectionnerClasse(indexClasse);
		this.panelPropriete.setClasse(indexClasse);
	}

	public int getClasseSelectionnee()
	{
		return this.ctrl.getClasseSelectionnee();
	}

	public static void main(String[] args)
	{
		SwingUtilities.invokeLater(() -> new FrameAppli(new ControleurPrincipal()));
	}
}