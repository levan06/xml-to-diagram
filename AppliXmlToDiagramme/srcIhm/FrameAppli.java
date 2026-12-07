package AppliXmlToDiagramme.srcIhm;

import javax.swing.*;
import java.awt.*;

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

	private Controleur   ctrl;

	public FrameAppli(Controleur ctrl) 
	{
		this.setTitle   ("ContamiNation");
		this.setMinimumSize(new Dimension(900, 600));
		this.setSize(900, 600);
		this.setLocationRelativeTo(null);              //Pour faire appraitre la frame au millieu de l'écran.
		
		this.ctrl            = ctrl;
		this.panel           = new JPanel();
		this.panelTop        = new PanelTop(this, this.ctrl);
		
		this.setJMenuBar( new MaBarreMenu(this) );

		this.setLayout(new BorderLayout());
		
		this.add(this.panelTop, BorderLayout.NORTH );
		this.add(this.panel   , BorderLayout.CENTER);

		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(true);
	}

	// Création des getters

	public JPanel getPanel()
	{
		return this.panel;
	}

	public Controleur getCtrl()
	{
		return this.ctrl;
	}

	// Méthode permettant de changer le panel de la frame avec celui rentré en paramètre
	public void changerPanel(JPanel panel)
	{
		this.remove(this.panel);
		this.panel = panel;
		this.add(this.panel);
		this.revalidate();
		this.repaint();
	}
	
	public static void main(String[] args)
	{
		new FrameAppli(new Controleur());
	}
}
