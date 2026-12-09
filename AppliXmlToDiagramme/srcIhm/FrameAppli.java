package AppliXmlToDiagramme.srcIhm;

import AppliXmlToDiagramme.srcControleur.ControleurPrincipal;
import java.awt.*;
import javax.swing.*;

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
		this.setTitle   ("XmlToDiagram");
		this.setMinimumSize(new Dimension(900, 600));
		this.setSize(900, 600);
		this.setLocationRelativeTo(null);              //Pour faire appraitre la frame au millieu de l'écran.
		
		this.ctrl            = ctrl;
		this.panel           = new PanelTravail(this);
		this.panelTop        = new PanelTop(this);
		this.panelPropriete  = new PanelPropriete(this);
		this.panelPropriete.setVisible(false);
		this.panelStructure  = new PanelStructure(this);
		
		this.setJMenuBar      ( new MaBarreMenu(this) );
		this.menuBarDown      = new JMenuBar()         ;
		this.nomFichierOuvert = new JLabel("Aucun fichier ouvert");

		this.setLayout(new BorderLayout());
		
		this.menuBarDown.add(this.nomFichierOuvert);
		
		this.add(this.panelTop      , BorderLayout.NORTH );
		this.add(this.panel         , BorderLayout.CENTER);
		this.add(this.panelPropriete, BorderLayout.EAST  );
		this.add(this.panelStructure, BorderLayout.WEST  );
		this.add(this.menuBarDown   , BorderLayout.SOUTH );

		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(true);
	}

	// Création des getters

	public JPanel getPanel()
	{
		return this.panel;
	}

	public ControleurPrincipal getCtrl()
	{
		return this.ctrl;
	}

	// Méthode permettant de changer le panel de la frame avec celui rentré en paramètre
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

	public void lireXml()
	{
		java.io.File fichier = this.ctrl.ouvrir(this);
		if (fichier == null) return;
			this.fichierXML = fichier.getName();
		if (!this.ctrl.chargerDiagramme(fichier))
		{
				this.panelPropriete.setClasse(-1);
				this.panel.repaint();
			JOptionPane.showMessageDialog(this, "Erreur lors de la lecture du fichier XML", "Erreur", JOptionPane.ERROR_MESSAGE);
			return;
		}
		this.nomFichierOuvert.setText(this.fichierXML);
		this.panelStructure.afficherArborescenceXml(fichier);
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
