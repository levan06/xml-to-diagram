package AppliXmlToDiagramme.srcIhm;

import java.awt.Desktop;
import java.awt.event.*;
import java.io.File;
import javax.swing.*;

/* 
SAE 3.01 | Développement d'une application
- @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
- Groupe   : 8
*/

/** Menus Fichier et Aide, reliés aux actions de la fenêtre principale. */
public class MaBarreMenu extends JMenuBar implements ActionListener
{
	private JMenuItem menuiFichierOuvrir;
	private JMenuItem menuiFichierQuitter;
	private JMenuItem menuiFichierEnregistrer;
	private JMenuItem menuiFichierEnregistrerSous;

	private JMenuItem menuiAide;
	private JMenuItem menuiDocUtilisateur;

	private JMenu menuFichier;
	private JMenu menuAide;

	private FrameAppli frameMere;
	
	/**
	 * @param frameMere La fenêtre principale de l'application, qui sera notifiée des actions de menu.
	*/
	public MaBarreMenu(FrameAppli frameMere)
	{
		this.frameMere = frameMere;

		/*----------------------------*/
		/* Création des composants    */
		/*----------------------------*/

		this.menuFichier = new JMenu("Fichier");
		this.menuAide    = new JMenu("Aide");

		this.menuiFichierOuvrir          = new JMenuItem("Ouvrir");
		this.menuiFichierEnregistrer     = new JMenuItem("Enregistrer");
		this.menuiFichierEnregistrerSous = new JMenuItem("Enregistrer Sous");
		this.menuiFichierQuitter         = new JMenuItem("Quitter");

		this.menuiAide            = new JMenuItem("À propos");
		this.menuiDocUtilisateur = new JMenuItem("Document utilisateur");

		/*-------------------------------*/
		/* positionnement des composants */
		/*-------------------------------*/

		this.menuFichier.add(this.menuiFichierOuvrir);
		this.menuFichier.addSeparator();
		this.menuFichier.add(this.menuiFichierEnregistrer);
		this.menuFichier.add(this.menuiFichierEnregistrerSous);
		this.menuFichier.addSeparator();
		this.menuFichier.add(this.menuiFichierQuitter);

		this.menuAide.add(this.menuiAide);
		this.menuAide.addSeparator();
		this.menuAide.add(this.menuiDocUtilisateur);

		this.menuiFichierOuvrir.setMnemonic('O');
		this.menuiFichierEnregistrer.setMnemonic('S');
		this.menuiFichierEnregistrerSous.setMnemonic('E');
		this.menuiFichierQuitter.setMnemonic('Q');

		this.menuiAide.setMnemonic('H');
		this.menuiDocUtilisateur.setMnemonic('U');

		this.menuiFichierOuvrir.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK));
		this.menuiFichierEnregistrer.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
		this.menuiFichierQuitter.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));

		this.add(this.menuFichier);
		this.add(this.menuAide);

		/*-------------------------------*/
		/* Activation des composants     */
		/*-------------------------------*/
		this.menuiFichierQuitter        .addActionListener(this);
		this.menuiFichierOuvrir         .addActionListener(this);
		this.menuiFichierEnregistrer    .addActionListener(this);
		this.menuiFichierEnregistrerSous.addActionListener(this);
		this.menuiAide                  .addActionListener(this);
		this.menuiDocUtilisateur        .addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e)
	{
		Object source = e.getSource();

		if (source == this.menuiFichierOuvrir)
		{
			this.frameMere.lireXml();
		}
		
		if (source == this.menuiFichierEnregistrer)
		{
			java.io.File fichier = this.frameMere.getCtrl().getFichierCourant();

			if (fichier == null) fichier = this.frameMere.getCtrl().enregistrerSous(frameMere);
			if (fichier != null) this.frameMere.getCtrl().enregistrer(fichier);
		}
		
		if (source == this.menuiFichierEnregistrerSous)
		{
			java.io.File fichier = this.frameMere.getCtrl().enregistrerSous(frameMere);
			if (fichier != null) this.frameMere.getCtrl().enregistrerSous(fichier);
		}
		
		if (source == this.menuiAide)
		{
			JOptionPane.showMessageDialog(this.frameMere, "Aide — éditeur de diagrammes UML", "À propos", JOptionPane.INFORMATION_MESSAGE);
		}
		
		if (source == this.menuiDocUtilisateur)
		{
			ouvrirDocumentUtilisateur();
		}
		
		if (source == this.menuiFichierQuitter)
		{
			System.exit(0);
		}
	}

	private void ouvrirDocumentUtilisateur()
	{
		File pdf = new File("./document_utilisateur.pdf");

		if (!pdf.exists())
		{
			JOptionPane.showMessageDialog(this.frameMere, "Fichier introuvable : " + pdf.getPath(), "Erreur", JOptionPane.ERROR_MESSAGE);
			return;
		}

		try
		{
			if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.OPEN))
			{
				Desktop.getDesktop().open(pdf);
			}
			else
			{
				JOptionPane.showMessageDialog(this.frameMere, "Ouverture de fichier non supportée sur ce système.", "Erreur", JOptionPane.ERROR_MESSAGE);
			}
		}
		catch (Exception ex)
		{
			JOptionPane.showMessageDialog(this.frameMere, "Impossible d'ouvrir le document utilisateur.", "Erreur", JOptionPane.ERROR_MESSAGE);
		}
	}
}
