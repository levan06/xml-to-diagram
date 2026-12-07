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
	private JPanel       panel;
	private JPanel       panelTop;
	
	private JMenuItem     menuiFichierOuvrir;
	private JMenuItem     menuiFichierQuitter;
	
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
		this.panel           = new PanelTravail();
		this.panelTop        = new PanelTop(this, this.ctrl);
		
		this.setJMenuBar      ( new MaBarreMenu(this) );
		this.menuBarDown      = new JMenuBar()         ;
		this.nomFichierOuvert = new JLabel("Aucun fichier ouvert");

		this.setLayout(new BorderLayout());
		
		this.menuBarDown.add(this.nomFichierOuvert);
		
		this.add(this.panelTop   , BorderLayout.NORTH );
		this.add(this.panel      , BorderLayout.CENTER);
		this.add(this.menuBarDown, BorderLayout.SOUTH );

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
	public void changerPanel(JPanel panel)
	{
		this.remove(this.panel);
		this.panel = panel;
		this.add(this.panel, BorderLayout.CENTER);
		this.revalidate();
		this.repaint();
	}
	
	public void lireXml()
	{
		String[] rep = this.ctrl.lireXml(this.ctrl.ouvrir(this));
		this.fichierXML = rep[0];
		this.nomFichierOuvert.setText(rep[1]);
		
		if ( this.fichierXML == null ) { JOptionPane.showMessageDialog(this, "Erreur lors de la tentative d'ouverture ou de lecture du fichier", "Erreur", JOptionPane.ERROR_MESSAGE); }
		
		System.out.println(this.fichierXML);
	}
	
	public static void main(String[] args)
	{
		SwingUtilities.invokeLater(() -> new FrameAppli(new ControleurPrincipal()));
	}
}
