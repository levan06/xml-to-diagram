package AppliXmlToDiagramme.srcIhm;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

public class PanelTop extends JPanel implements ActionListener
{
	private FrameAppli frameMere;
	private Controleur ctrl;
	
	private JButton btnOuvrir;
	private JButton btnEnregistrer;
	private JButton btnAjouterClasse;
	private JButton btnAjouterRelation;
	private JButton btnSupprimer;
	
	public PanelTop(FrameAppli frameMere, Controleur ctrl) 
	{
		this.frameMere = frameMere;
		this.ctrl      = ctrl;
		
		this.setLayout(new GridLayout(0, 10));
		
		this.btnOuvrir          = new JButton("Ouvrir XML");
		this.btnEnregistrer     = new JButton("Enregistrer");
		this.btnAjouterClasse   = new JButton("Ajouter Classe");
		this.btnAjouterRelation = new JButton("Ajouter Relation");
		this.btnSupprimer       = new JButton("Supprimer");
		
		this.add(this.btnOuvrir         );
		this.add(this.btnEnregistrer    );
		this.add(this.btnAjouterClasse  );
		this.add(this.btnAjouterRelation);
		this.add(this.btnSupprimer      );
	}
	
	public void actionPerformed ( ActionEvent e )
	{
	}
}
