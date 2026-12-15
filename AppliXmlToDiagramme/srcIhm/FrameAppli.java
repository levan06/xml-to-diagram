package AppliXmlToDiagramme.srcIhm;

import AppliXmlToDiagramme.srcControleur.ControleurPrincipal;
import java.awt.*;
import java.io.File;
import javax.swing.*;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

public class FrameAppli extends JFrame
{
	private PanelTravail   panel;
	private JScrollPane    scrollPanel;
	private PanelTop       panelTop;
	private PanelPropriete panelPropriete;
	private PanelRelation  panelRelation;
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


		/*----------------------------*/
		/* Création des composants    */
		/*----------------------------*/

		this.ctrl           = ctrl;
		this.panel          = new PanelTravail(this);
		this.panelTop       = new PanelTop(this);
		this.panelPropriete = new PanelPropriete(this);
		this.panelRelation  = new PanelRelation(this);
		this.panelStructure = new PanelStructure(this);
		this.scrollPanel    = new JScrollPane(
			this.panel,
			JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
			JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		
		this.menuBarDown      = new JMenuBar();
		this.nomFichierOuvert = new JLabel("Aucun fichier ouvert");
		

		this.panelStructure.setVisible(false);
		this.panelPropriete.setVisible(false);
		this.panelRelation .setVisible(false);
		this.setJMenuBar(new MaBarreMenu(this));
		this.setLayout(new BorderLayout());
		


		/*-------------------------------*/
		/* positionnement des composants */
		/*-------------------------------*/

		this.menuBarDown.add(this.nomFichierOuvert);

		this.add(this.panelTop,       BorderLayout.NORTH);
		this.add(this.scrollPanel,    BorderLayout.CENTER);
		this.add(this.panelStructure, BorderLayout.WEST);
		this.add(this.menuBarDown,    BorderLayout.SOUTH);

		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(true);
	}

	public JScrollPane getPanel()
	{
		return this.scrollPanel;
	}

	public JScrollPane getScrollPane()
	{
		return this.scrollPanel;
	}

	public ControleurPrincipal getCtrl()
	{
		return this.ctrl;
	}

	public void changerPanel(PanelTravail panel)
	{
		this.panel = panel;
		this.scrollPanel.setViewportView(this.panel);
		this.revalidate();
		this.repaint();
	}

	public void dessinerUML()
	{
		this.panel.dessinerUML();
		this.panelStructure.afficherDiagramme();
	}

	public void afficherProprietes()
	{
		this.cacherRelation();
		this.add(this.panelPropriete, BorderLayout.EAST);
		this.panelPropriete.setVisible(true);
	}

	public void cacherProprietes()
	{
		this.panelPropriete.setVisible(false);
		this.remove(this.panelPropriete);
		this.revalidate();
		this.repaint();
	}

	public void afficherRelation()
	{
		this.cacherProprietes();
		this.add(this.panelRelation, BorderLayout.EAST);
		this.panelRelation.afficher();
	}
	
	public void afficherRelation( int source, int cible )
	{
		this.cacherProprietes();
		this.add(this.panelRelation, BorderLayout.EAST);
		this.panelRelation.afficher( source, cible );
	}

	public void cacherRelation()
	{
		this.panelRelation.cacher();
		this.remove(this.panelRelation);
		this.revalidate();
		this.repaint();
	}

	private boolean estFichierXml(File fichier)
	{
		if (fichier == null || !fichier.isFile())
			return false;

		String nom = fichier.getName().toLowerCase();
		return nom.endsWith(".xml");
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
			this.ctrl.reinitialiserDiagramme();

		if (this.panel != null)
			this.panel.removeAll();

		this.changerPanel(new PanelTravail(this));

		if (messageErreur != null)
			JOptionPane.showMessageDialog(this, messageErreur, "Erreur", JOptionPane.ERROR_MESSAGE);

	}

	public void lireXml()
	{
		File fichier = this.ctrl.ouvrir(this);

		if (fichier == null)
			return;

		if (!estFichierXml(fichier))
		{
			reinitialiserSansXml("Le fichier sélectionné n'est pas un fichier XML.");
			return;
		}

		if (!this.ctrl.chargerDiagramme(fichier))
		{
			reinitialiserSansXml("Erreur lors de la lecture du fichier XML");
			return;
		}

		this.fichierXML = fichier.getName();
		this.panelPropriete.setVisible(false);
		this.nomFichierOuvert.setText(this.fichierXML);

		this.panelStructure.afficherDiagramme();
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
	
}
