package AppliXmlToDiagramme.srcIhm;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

/** Barre d'actions rapides au-dessus de la zone de dessin. */
public class PanelTop extends JPanel implements ActionListener
{
	private FrameAppli frameMere;
	
	private JButton    btnOuvrir;
	private JButton    btnEnregistrer;
	private JButton    btnEnregistrerSous;
	private JButton    btnAjouterClasse;
	private JButton    btnAjouterRelation;
	private JButton    btnSupprimerClasse;
	private JButton    btnSupprimerRelation;	
	private JButton    btnPdf;
	private JButton    btnDisposition;

	private JPanel     actions;

	private JLabel     statut;
	
	/**
	 * @param frameMere La fenêtre principale de l'application, qui sera notifiée des actions du panneau.
	 */
	public PanelTop(FrameAppli frameMere ) 
	{
		this.frameMere = frameMere;
		
		this.setLayout(new BorderLayout(12, 0));
		this.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 226, 234)),
			BorderFactory.createEmptyBorder(10, 14, 10, 14)));

		this.setBackground(Color.WHITE);

		this.actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
		this.actions.setOpaque(false);
		
		this.btnOuvrir          = new JButton("Ouvrir XML");
		this.btnEnregistrer     = new JButton("Enregistrer");
		this.btnEnregistrerSous = new JButton("EnregistrerSous");
		this.btnAjouterClasse   = new JButton("Ajouter Classe");
		this.btnAjouterRelation = new JButton("Ajouter Relation");
		this.btnSupprimerClasse = new JButton("Supprimer Classe");
		this.btnSupprimerRelation = new JButton("Supprimer Relation");
		this.btnPdf = new JButton("Générer PDF");
		this.btnDisposition = new JButton("Disposition auto");
		this.statut = new JLabel("");
		this.statut.setForeground(new Color(105, 117, 132));
		
		for (JButton bouton : new JButton[] {btnOuvrir, btnEnregistrer, btnEnregistrerSous, btnAjouterClasse, btnAjouterRelation,
			                                 btnSupprimerClasse, btnSupprimerRelation, btnPdf, btnDisposition}) {
			bouton.setFocusPainted(false);
			bouton.setMargin(new Insets(8, 12, 8, 12));
		}
		
		this.actions.add(this.btnOuvrir);

		this.add(this.actions, BorderLayout.CENTER);
		this.add(this.statut, BorderLayout.EAST);
		
		btnOuvrir.addActionListener(this);
		btnEnregistrer.addActionListener(this);
		btnEnregistrerSous.addActionListener(this);
		btnAjouterClasse.addActionListener(this);
		btnAjouterRelation.addActionListener(this);
		btnSupprimerClasse.addActionListener(this);
		btnSupprimerRelation.addActionListener(this);
		btnPdf.addActionListener(this);
		btnDisposition.addActionListener(this);
	}
	
	public void actionPerformed ( ActionEvent e )
	{
		// Certaines commandes restent des indications d'interface en attendant leur implémentation.
		Object source = e.getSource();
		
		if (source == btnOuvrir)
		{
			frameMere.lireXml();
		} 
		else if (source == btnEnregistrer)
		{
			java.io.File fichier = this.frameMere.getCtrl().getFichierCourant();

			if (fichier == null) fichier = this.frameMere.getCtrl().enregistrerSous(frameMere);
			if (fichier != null) statut.setText(this.frameMere.getCtrl().enregistrer(fichier)
				? "Enregistré : " + fichier.getName() : "Échec de l'enregistrement");
		}
		else if (source == btnEnregistrerSous)
		{
			java.io.File fichier = this.frameMere.getCtrl().enregistrerSous(frameMere);
			if (fichier != null) statut.setText(this.frameMere.getCtrl().enregistrerSous(fichier)
				? "Copie enregistrée : " + fichier.getName() : "Échec de l'enregistrement");
		}
		else if (source == btnAjouterClasse)
		{
			if (this.frameMere.getCtrl().getFichierCourant() == null)
			{
				statut.setText("Veuillez ouvrir un fichier XML avant d'ajouter une classe");
				return;
			}
			
			PanelCreateClasse panelClasse = new PanelCreateClasse(this.frameMere.getCtrl());

			int choix = JOptionPane.showConfirmDialog(
					this.frameMere,
					panelClasse,
					"Ajouter une classe",
					JOptionPane.OK_CANCEL_OPTION,
					JOptionPane.PLAIN_MESSAGE
			);

			if (choix == JOptionPane.OK_OPTION)
			{
				String nom = panelClasse.getNomClasse().trim();
				String stereotype = panelClasse.getStereotypeClasse().trim();

				if (nom.isEmpty())
				{
					statut.setText("Le nom de la classe est obligatoire");
				}
				else
				{
					this.frameMere.getCtrl().creerClasse(nom, stereotype);
				}
			}

			else
			{
				statut.setText("Ajout de classe annulé");
			}
		}
		else if (source == btnAjouterRelation)
		{
			this.frameMere.afficherRelation();
		}
		else if (source == btnSupprimerClasse)
		{
			if(this.frameMere.getCtrl().getFichierCourant() == null)
			{
				statut.setText("Veuillez ouvrir un fichier XML avant de supprimer une classe");
				return;
			}
			this.frameMere.getCtrl().suprrimerClasse();
			if (this.frameMere.getCtrl().getNombreClasses() == 0)
			{
				this.frameMere.afficherAccueil();
				statut.setText("Toutes les classes ont été supprimées");
			}
			else
			{
				this.frameMere.dessinerUML();
				statut.setText("Classe supprimée");
			}
		}
		else if (source == btnSupprimerRelation)
		{
			statut.setText("Sélectionnez une relation à supprimer");
		}
		else if (source == btnDisposition)
		{
			this.frameMere.getCtrl().disposerAutomatiquement();
			this.frameMere.dessinerUML();
			statut.setText("Diagramme réorganisé automatiquement");
		}
		else if (source == btnPdf)
		{

			statut.setText("Choisissez où enregistrer le PDF.");
			try
			{
				if (this.frameMere.exporterDiagramme())
				{
					statut.setText("PDF enregistré.");
				}
			}
			catch (java.io.IOException ex)
			{
				JOptionPane.showMessageDialog(
					this.frameMere,
					"Erreur lors de la génération du PDF : " + ex.getMessage(),
					"Export PDF",
					JOptionPane.ERROR_MESSAGE
				);
			}
		}
	}

	public void AfficherBoutons()
	{
		this.actions.add(this.btnEnregistrer);
		this.actions.add(this.btnEnregistrerSous);
		this.actions.add(this.btnAjouterClasse);
		this.actions.add(this.btnAjouterRelation);
		this.actions.add(this.btnSupprimerClasse);
		this.actions.add(this.btnSupprimerRelation);
		this.actions.add(this.btnPdf);
		this.actions.add(this.btnDisposition);

		this.repaint();
	}

	public void CacherBoutons()
	{
		this.actions.remove(this.btnEnregistrer);
		this.actions.remove(this.btnEnregistrerSous);
		this.actions.remove(this.btnAjouterClasse);
		this.actions.remove(this.btnAjouterRelation);
		this.actions.remove(this.btnSupprimerClasse);
		this.actions.remove(this.btnSupprimerRelation);
		this.actions.remove(this.btnPdf);
		this.actions.remove(this.btnDisposition);

		this.repaint();
	}
}
