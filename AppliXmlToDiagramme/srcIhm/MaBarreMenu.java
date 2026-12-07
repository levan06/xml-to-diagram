package AppliXmlToDiagramme.srcIhm;

import javax.swing.*;
import java.awt.event.*;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

public class MaBarreMenu extends JMenuBar implements ActionListener
{
	private JMenuItem     menuiFichierOuvrir;
	private JMenuItem     menuiFichierQuitter;
	private JMenuItem     menuiFichierEnregistrer;
	private JMenuItem     menuiFichierEnregistrerSous;
	
	private JMenuItem     menuiAide;
	
	private FrameAppli frameMere;
	
	public MaBarreMenu(FrameAppli frameMere)
	{
		
		this.frameMere = frameMere;

	  /*----------------------------*/
	  /* Création des composants    */
	  /*----------------------------*/

	  // les JMenu
		JMenu menuFichier   = new JMenu("Fichier");
		JMenu menuAide      = new JMenu("Aide"   );

      // les JItemMenu
		this.menuiFichierOuvrir           = new JMenuItem ("Ouvrir"           );
		this.menuiFichierEnregistrer      = new JMenuItem ("Enregistrer"      );
		this.menuiFichierEnregistrerSous  = new JMenuItem ("Enregistrer Sous" );
		this.menuiFichierQuitter          = new JMenuItem ("Quitter"          );
		
		this.menuiAide                    = new JMenuItem ("Chercher"         );

      /*-------------------------------*/
      /* positionnement des composants */
      /*-------------------------------*/

		menuFichier.add( this.menuiFichierOuvrir          );
		menuFichier.addSeparator();
		menuFichier.add( this.menuiFichierEnregistrer     );
		menuFichier.add( this.menuiFichierEnregistrerSous );
		menuFichier.addSeparator();
		menuFichier.add( this.menuiFichierQuitter         );
		
		menuAide.add( this.menuiAide                      );
	
		this.menuiFichierOuvrir.setMnemonic('O');
		this.menuiFichierEnregistrer.setMnemonic('S');
		this.menuiFichierEnregistrerSous.setMnemonic('E');
		this.menuiFichierQuitter.setMnemonic('Q');

		this.menuiAide.setMnemonic('H');

		this.menuiFichierOuvrir.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK));
		this.menuiFichierEnregistrer.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
		this.menuiFichierQuitter.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));

	  // Des JMenu dans la JMenuBar
	  this.add( menuFichier   );
	  this.add( menuAide   );

	  /*-------------------------------*/
	  /* Activation des composants     */
	  /*-------------------------------*/
	  this.menuiFichierQuitter        .addActionListener ( this );
	  this.menuiFichierOuvrir         .addActionListener ( this );
		this.menuiFichierEnregistrer    .addActionListener ( this );
		this.menuiFichierEnregistrerSous.addActionListener ( this );
		this.menuiAide.addActionListener(this);

   }

   public void actionPerformed ( ActionEvent e )
   {
		Object source = e.getSource();
		if (source == menuiFichierOuvrir) {
			frameMere.getCtrl().ouvrir(frameMere);
		} else if (source == menuiFichierEnregistrer) {
			if (frameMere.getCtrl().getFichierCourant() == null)
				frameMere.getCtrl().enregistrerSous(frameMere);
		} else if (source == menuiFichierEnregistrerSous) {
			frameMere.getCtrl().enregistrerSous(frameMere);
		} else if (source == menuiAide) {
			JOptionPane.showMessageDialog(frameMere, "ContamiNation — éditeur de diagrammes UML", "À propos", JOptionPane.INFORMATION_MESSAGE);
		} else if (source == menuiFichierQuitter) {
			System.exit(0);
		}
   }

}
