package AppliXmlToDiagramme.srcIhm;

import AppliXmlToDiagramme.srcControleur.ControleurPrincipal;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.File;
import java.io.IOException;
import javax.swing.*;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

/***
 * Fenêtre principale de l'application.
*/
public class FrameAppli extends JFrame
{
	private PanelTravail   panel;
	private JScrollPane    scrollPanel;
	private PanelTop       panelTop;
	private PanelPropriete panelPropriete;
	private PanelRelation  panelRelation;
	private PanelStructure panelStructure;
	private final int largeurMinimumProprietes;

	private JMenuBar menuBarDown;
	private JLabel   nomFichierOuvert;

	private String fichierXML;

	private ControleurPrincipal ctrl;

	/***
	 * @param ctrl Le contrôleur principal de l'application.
	 * Construit la fenêtre principale de l'application.
	 */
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
		this.largeurMinimumProprietes = this.panelPropriete.getPreferredSize().width;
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

		this.addComponentListener(new ComponentAdapter()
		{
			public void componentResized(ComponentEvent e)
			{
				redimensionnerPanel();
			}
		});

		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(true);
	}

	public void redimensionnerPanel()
	{
		int contentWidth = this.getContentPane().getWidth();
		if (contentWidth <= 0)
			return;

		int width = (int) (contentWidth * 0.2);

		boolean structureChanged = appliquerLargeurPreferee(this.panelStructure, width);
		int largeurProprietes = Math.max(width, this.largeurMinimumProprietes);
		boolean proprieteChanged = appliquerLargeurPreferee(this.panelPropriete, largeurProprietes);

		if (structureChanged || proprieteChanged)
			this.getContentPane().revalidate();
	}

	private boolean appliquerLargeurPreferee(JComponent composant, int largeur)
	{
		if (composant == null)
			return false;

		if (composant.getPreferredSize().width == largeur)
			return false;

		composant.setPreferredSize(new Dimension(largeur, 0));
		return true;
	}

	/***
	 * @return Le panneau de travail.
	 */
	public JScrollPane getPanel()
	{
		return this.scrollPanel;
	}

	/***
	 * @return Le panneau de défilement.
	 */
	public JScrollPane getScrollPane()
	{
		return this.scrollPanel;
	}

	/***
	 * @return Le controleur principal de l'application.
	 */
	public ControleurPrincipal getCtrl()
	{
		return this.ctrl;
	}

	/***
	 * @param panel Le panneau de travail à afficher.
	 * Change le panneau de travail affiché dans la fenêtre principale.
	 * @return Le panneau de propriétés.
	 */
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

	/** Revient à l'écran d'accueil après la suppression de toutes les classes. */
	public void afficherAccueil()
	{
		this.panelTop.CacherBoutons();
		this.cacherProprietes();
		this.cacherRelation();
		this.panelPropriete.setClasse(-1);
		this.panelStructure.effacerArborescence();
		this.panelStructure.setVisible(false);
		this.changerPanel(new PanelTravail(this));
		this.revalidate();
		this.repaint();
	}

	public boolean exporterDiagramme() throws IOException
	{
		return this.panel.exporterDiagramme();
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

	/***
	 * @param fichier Le fichier à vérifier.
	 * @return true si le fichier est un fichier XML, false sinon.
	 */
	private boolean estFichierXml(File fichier)
	{
		if (fichier == null || !fichier.isFile())
			return false;

		String nom = fichier.getName().toLowerCase();
		return nom.endsWith(".xml");
	}

	/**
	 * Réinitialise l'application en cas d'erreur de lecture du fichier XML.
	 * @param messageErreur Le message d'erreur à afficher.
	 */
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

	/***
	 * Lit le fichier XML sélectionné.
	 */
	public void lireXml()
	{
		// En cas d'erreur, on efface aussi l'ancien diagramme pour éviter une vue trompeuse.
		File fichier = this.ctrl.ouvrir(this);

		if (fichier == null)
			return;

		if (!estFichierXml(fichier))
		{
			reinitialiserSansXml("Le fichier sélectionné n'est pas un fichier XML.");
			try
			{
				this.panelTop.CacherBoutons();
			}
			catch (Exception e){}
			return;
		}

		if (!this.ctrl.chargerDiagramme(fichier))
		{
			reinitialiserSansXml("Erreur lors de la lecture du fichier XML");
			try
			{
				this.panelTop.CacherBoutons();
			}
			catch (Exception e){}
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

		this.panelTop.AfficherBoutons();
	}

	/***
	 * @param indexClasse L'index de la classe à sélectionner.
	 */
	public void setClasse(int indexClasse)
	{
		this.ctrl.selectionnerClasse(indexClasse);
		this.panelPropriete.setClasse(indexClasse);
	}

	/***
	 * @return L'index de la classe sélectionnée.
	 */
	public int getClasseSelectionnee()
	{
		return this.ctrl.getClasseSelectionnee();
	}
	
}
