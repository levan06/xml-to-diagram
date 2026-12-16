package AppliXmlToDiagramme.srcIhm;

import AppliXmlToDiagramme.srcMetier.Attribut;
import AppliXmlToDiagramme.srcMetier.Methode;
import AppliXmlToDiagramme.srcMetier.Parametre;
import AppliXmlToDiagramme.srcMetier.Visibilite;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

/** Panneau de consultation et de modification des attributs et méthodes sélectionnés. */
public class PanelPropriete extends JPanel implements ActionListener
{
	private JPanel pnlEntete;
	private JLabel lblTitre;

	private JPanel pnlCreationAttribut;
	private JPanel pnlPropriete;
	private JLabel lblPropriete;

	private JPanel     pnlNomFinalStaticAttribut;
	private JLabel     lblNomAttribut;
	private JTextField txtNomAttribut;
	private JLabel     lblFinalAttribut;
	private JCheckBox  chkFinalAttribut;
	private JLabel     lblStaticAttribut;
	private JCheckBox  chkStaticAttribut;

	private JPanel     pnlNomFinalStaticMethode;
	private JLabel     lblNomMethode;
	private JTextField txtNomMethode;
	private JLabel     lblFinalMethode;
	private JCheckBox  chkFinalMethode;
	private JLabel     lblStaticMethode;
	private JCheckBox  chkStaticMethode;

	private JPanel     pnlCreationMethode;
	private JPanel     pnlParametres;
	private JLabel     lblParametres;
	private JTextField txtParametres;

	private JPanel     pnlTypeStereo;
	private JLabel     lblType;
	private JTextField txtType;
	private JLabel     lblStereo;
	private JTextField txtStereo;

	private JPanel     pnlReturnType;
	private JLabel     lblReturnType;
	private JTextField cbReturnType;

	private JPanel     		  pnlVisibiliteAttribut;
	private JLabel            lblVisibiliteAttribut;
	private JComboBox<String> cbVisibiliteAttribut;

	private JPanel            pnlVisibiliteStrereoMethode;
	private JLabel            lblVisibiliteMethode;
	private JComboBox<String> cbVisibiliteMethode;
	private JLabel            lblStereoMethode;
	private JTextField 	      txtStereoMethode;

	private JPanel 					 pnlAttributs;
	private JLabel 					 lblAttributs;
	private DefaultListModel<String> modeleAttributs;
	private JList<String> 			 listeAttributs;

	private JPanel 					 pnlMethodes;
	private JLabel 					 lblMethodes;
	private DefaultListModel<String> modeleMethodes;
	private JList<String>			 listeMethodes;
	
	private JPanel  pnlBtnAttribut;
	private JButton btnAjouterAttribut;
	private JButton btnModifierAttribut;
	private JButton btnSupprimerAttribut;

	private JPanel  pnlBtnMethode;
	private JButton btnAjouterMethode;
	private JButton btnModifierMethode;
	private JButton btnSupprimerMethode;

	private FrameAppli frameMere;

	/**
	 * @param frameMere La fenêtre principale de l'application, qui sera notifiée des actions du panneau.
	 */
	public PanelPropriete( FrameAppli frameMere )
	{
		this.frameMere = frameMere;
		
		this.setLayout(new BorderLayout());
		this.setBackground(new Color(242, 242, 240));

		String[] options = { "Public", "Private", "Protected" };
		JPanel pnlCentre;
		
		/*----------------------------*/
		/* Création des composants    */
		/*----------------------------*/
		
		this.lblTitre = new JLabel("Propriétés");
		
		this.pnlEntete                   = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlPropriete                = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlNomFinalStaticAttribut   = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlBtnAttribut              = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
		this.pnlTypeStereo               = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlVisibiliteAttribut       = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlNomFinalStaticMethode    = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlVisibiliteStrereoMethode = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlParametres               = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlReturnType               = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlBtnMethode               = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
		this.pnlCreationAttribut         = new JPanel(new GridLayout(4, 1, 4, 4));
		this.pnlCreationMethode          = new JPanel(new GridLayout(4, 1, 4, 4));
		pnlCentre                        = new JPanel(new GridLayout(4, 1, 0, 8));
		this.pnlMethodes                 = new JPanel(new BorderLayout(4, 4));
		this.pnlAttributs                = new JPanel(new BorderLayout(4, 4));
		
		this.lblPropriete          = new JLabel("Classe :");
		this.lblNomAttribut        = new JLabel("Nom :       ");
		this.lblFinalAttribut      = new JLabel("Final :");
		this.lblStaticAttribut     = new JLabel("Static :");
		this.lblType               = new JLabel("Type :      ");
		this.lblStereo             = new JLabel("Stéréotypes :");
		this.lblVisibiliteAttribut = new JLabel("Visibilité :");
		this.lblAttributs          = new JLabel("Attributs");
		this.lblNomMethode         = new JLabel("Nom :       ");
		this.lblFinalMethode       = new JLabel("Final :");
		this.lblStaticMethode      = new JLabel("Static");
		this.lblVisibiliteMethode  = new JLabel("Visibilité :");
		this.lblStereoMethode      = new JLabel("Stéréotypes :");
		this.lblParametres         = new JLabel("Paramètres ( séparés par des virgules ) : ");
		this.lblReturnType         = new JLabel("Type de retour :");
		this.lblMethodes           = new JLabel("Methodes");
		
		
		this.txtNomAttribut   = new JTextField(10);
		this.txtType          = new JTextField(10);
		this.txtStereo        = new JTextField(10);
		this.txtNomMethode    = new JTextField(10);
		this.txtStereoMethode = new JTextField(10);
		this.txtParametres    = new JTextField(10);
		this.cbReturnType     = new JTextField(10);
		
		this.btnAjouterAttribut   = new JButton("Ajouter");
		this.btnModifierAttribut  = new JButton("Modifier");
		this.btnSupprimerAttribut = new JButton("Supprimer");
		this.btnAjouterMethode    = new JButton("Ajouter");
		this.btnModifierMethode   = new JButton("Modifier");
		this.btnSupprimerMethode  = new JButton("Supprimer");
		this.btnModifierAttribut.setEnabled(false);
		this.btnModifierMethode.setEnabled(false);
		
		this.chkFinalAttribut = new JCheckBox("");
		this.chkStaticAttribut = new JCheckBox("");
		
		this.cbVisibiliteAttribut = new JComboBox<>(options);
		this.cbVisibiliteMethode  = new JComboBox<>(options);
		
		this.chkFinalMethode = new JCheckBox("");
		this.chkStaticMethode = new JCheckBox("");
		
		this.modeleAttributs = new DefaultListModel<>();
		this.modeleMethodes = new DefaultListModel<>();
		
		this.listeAttributs = new JList<>(this.modeleAttributs);
		this.listeMethodes  = new JList<>(this.modeleMethodes);
		
		
		
		this.cbReturnType.setText("String");
		this.txtStereoMethode.setText("");
		this.txtType.setText("String");
		this.txtStereo.setText("");
		



		/*-------------------------------*/
		/* positionnement des composants */
		/*-------------------------------*/
		
		this.pnlPropriete.add(this.lblPropriete);
		this.pnlEntete.add(this.lblTitre);
		
		this.pnlNomFinalStaticAttribut.add(this.lblNomAttribut);
		this.pnlNomFinalStaticAttribut.add(this.txtNomAttribut);
		this.pnlNomFinalStaticAttribut.add(this.lblFinalAttribut);
		this.pnlNomFinalStaticAttribut.add(this.chkFinalAttribut);
		this.pnlNomFinalStaticAttribut.add(this.lblStaticAttribut);
		this.pnlNomFinalStaticAttribut.add(this.chkStaticAttribut);
		this.pnlTypeStereo.add(this.lblType);
		this.pnlTypeStereo.add(this.txtType);
		this.pnlTypeStereo.add(this.lblStereo);
		this.pnlTypeStereo.add(this.txtStereo);

		this.pnlVisibiliteAttribut.add(this.lblVisibiliteAttribut);
		this.pnlVisibiliteAttribut.add(this.cbVisibiliteAttribut);

		this.pnlNomFinalStaticMethode.add(this.lblNomMethode);
		this.pnlNomFinalStaticMethode.add(this.txtNomMethode);
		this.pnlNomFinalStaticMethode.add(this.lblFinalMethode);
		this.pnlNomFinalStaticMethode.add(this.chkFinalMethode);
		this.pnlNomFinalStaticMethode.add(this.lblStaticMethode);
		this.pnlNomFinalStaticMethode.add(this.chkStaticMethode);

		this.pnlParametres.add(this.lblParametres);
		this.pnlParametres.add(this.txtParametres);

		this.pnlReturnType.add(this.lblReturnType);
		this.pnlReturnType.add(this.cbReturnType);

		this.pnlVisibiliteAttribut.add(this.lblVisibiliteAttribut);
		this.pnlVisibiliteAttribut.add(this.cbVisibiliteAttribut);

		this.pnlVisibiliteStrereoMethode.add(this.lblVisibiliteMethode);
		this.pnlVisibiliteStrereoMethode.add(this.cbVisibiliteMethode);
		this.pnlVisibiliteStrereoMethode.add(this.lblStereoMethode);
		this.pnlVisibiliteStrereoMethode.add(this.txtStereoMethode);

		this.pnlCreationAttribut.add(this.pnlPropriete);
		this.pnlCreationAttribut.add(this.pnlNomFinalStaticAttribut);
		this.pnlCreationAttribut.add(this.pnlTypeStereo);
		this.pnlCreationAttribut.add(this.pnlVisibiliteAttribut);

		this.pnlCreationMethode.add(this.pnlNomFinalStaticMethode);
		this.pnlCreationMethode.add(this.pnlVisibiliteStrereoMethode);
		this.pnlCreationMethode.add(this.pnlParametres);
		this.pnlCreationMethode.add(this.pnlReturnType);

		this.pnlBtnAttribut.add(this.btnAjouterAttribut);
		this.pnlBtnAttribut.add(this.btnModifierAttribut);
		this.pnlBtnAttribut.add(this.btnSupprimerAttribut);

		this.pnlBtnMethode.add(this.btnAjouterMethode);
		this.pnlBtnMethode.add(this.btnModifierMethode);
		this.pnlBtnMethode.add(this.btnSupprimerMethode);

		this.pnlAttributs.add(this.lblAttributs, BorderLayout.NORTH);
		this.pnlAttributs.add(new JScrollPane(this.listeAttributs), BorderLayout.CENTER);
		this.pnlAttributs.add(this.pnlBtnAttribut, BorderLayout.SOUTH);

		this.pnlMethodes.add(this.lblMethodes, BorderLayout.NORTH);
		this.pnlMethodes.add(new JScrollPane(this.listeMethodes), BorderLayout.CENTER);
		this.pnlMethodes.add(this.pnlBtnMethode, BorderLayout.SOUTH);

		pnlCentre.add(this.pnlCreationAttribut);
		pnlCentre.add(this.pnlAttributs       );
		pnlCentre.add(this.pnlCreationMethode );
		pnlCentre.add(this.pnlMethodes        );

		this.add(this.pnlEntete, BorderLayout.NORTH);
		this.add(pnlCentre, BorderLayout.CENTER);





		/*-------------------------------*/
		/* Activation des composants     */
		/*-------------------------------*/

		this.btnAjouterAttribut  .addActionListener(this);
		this.btnModifierAttribut .addActionListener(this);
		this.btnSupprimerAttribut.addActionListener(this);
		this.btnAjouterMethode   .addActionListener(this);
		this.btnModifierMethode  .addActionListener(this);
		this.btnSupprimerMethode .addActionListener(this);

		this.listeAttributs.addListSelectionListener(e ->
		{
			if (!e.getValueIsAdjusting())
			{
				int index = this.listeAttributs.getSelectedIndex();
				this.btnModifierAttribut.setEnabled(index >= 0);
				if (index >= 0) remplirAttribut(index);
			}
		});
		this.listeMethodes.addListSelectionListener(e ->
		{
			if (!e.getValueIsAdjusting())
			{
				int index = this.listeMethodes.getSelectedIndex();
				this.btnModifierMethode.setEnabled(index >= 0);
				if (index >= 0) remplirMethode(index);
			}
		});
	}

	@Override
	public void actionPerformed(ActionEvent e)
	{
		// Chaque action met à jour le modèle, puis rafraîchit la liste et le dessin.
		if (e.getSource() == this.btnAjouterAttribut)
		{
			String nom             = this.txtNomAttribut.getText().trim();
			String type            = this.txtType       .getText().trim();
			String stereo          = this.txtStereo     .getText().trim();
			boolean estFinal       = this.chkFinalAttribut.isSelected();
			boolean estStatic      = this.chkStaticAttribut.isSelected();
			String visibiliteTexte = (String) this.cbVisibiliteAttribut.getSelectedItem();

			if (!nom.isEmpty())
			{
				if ( estFinal ) { nom = nom.toUpperCase(); }

				int indexClasse = this.frameMere.getClasseSelectionnee();
				try
				{
					this.frameMere.getCtrl().addAttribut(
						indexClasse, nom, type, visibiliteTexte, estFinal, estStatic, stereo);
				}
				catch (IllegalStateException erreur)
				{
					JOptionPane.showMessageDialog(this, erreur.getMessage(), "Erreur XML", JOptionPane.ERROR_MESSAGE);
					return;
				}

				this.modeleAttributs.addElement(formaterAttribut(stereo, nom, type, visibiliteTexte, estFinal));
				this.txtNomAttribut.setText("");
				this.txtType.setText("String");
				this.txtStereo.setText("");
				this.cbVisibiliteAttribut.setSelectedIndex(0);
				this.chkFinalAttribut.setSelected(false);
				this.chkStaticAttribut.setSelected(false);
				this.frameMere.dessinerUML();
			}
		}

		if (e.getSource() == this.btnModifierAttribut)
		{
			int index = this.listeAttributs.getSelectedIndex();
			String nom = this.txtNomAttribut.getText().trim();
			String type = this.txtType.getText().trim();
			String stereo = this.txtStereo.getText().trim();
			boolean estFinal = this.chkFinalAttribut.isSelected();
			boolean estStatic = this.chkStaticAttribut.isSelected();
			String visibilite = (String) this.cbVisibiliteAttribut.getSelectedItem();

			if (index < 0) return;
			if (nom.isEmpty())
			{
				JOptionPane.showMessageDialog(this, "Le nom de l'attribut ne peut pas être vide.",
					"Attribut invalide", JOptionPane.WARNING_MESSAGE);
				return;
			}
			if (estFinal) nom = nom.toUpperCase();
			try
			{
				this.frameMere.getCtrl().modifierAttribut(this.frameMere.getClasseSelectionnee(),
					index, nom, type, visibilite, estFinal, estStatic, stereo);
			}
			catch (IllegalArgumentException erreur)
			{
				JOptionPane.showMessageDialog(this, erreur.getMessage(),
					"Attribut invalide", JOptionPane.ERROR_MESSAGE);
				return;
			}
			catch (IllegalStateException erreur)
			{
				JOptionPane.showMessageDialog(this, erreur.getMessage(), "Erreur XML", JOptionPane.ERROR_MESSAGE);
				return;
			}
			this.modeleAttributs.set(index, formaterAttribut(stereo, nom, type, visibilite, estFinal));
			this.frameMere.dessinerUML();
		}

		if (e.getSource() == this.btnAjouterMethode)
		{
			String nom        = this.txtNomMethode   .getText().trim();
			String type       = this.cbReturnType    .getText().trim();
			String parametres = this.txtParametres   .getText().trim();
			String stereo     = this.txtStereoMethode.getText().trim();
			String visibilite = (String) this.cbVisibiliteMethode.getSelectedItem();
			boolean estFinal  = this.chkFinalMethode.isSelected();
			boolean estStatic = this.chkStaticMethode.isSelected();

			if (!nom.isEmpty())
			{
				int indexClasse = this.frameMere.getClasseSelectionnee();
				try
				{
					this.frameMere.getCtrl().addMethode(
						 indexClasse, nom, type, visibilite, parametres, estFinal, estStatic
					);
				}
				catch (IllegalArgumentException erreur)
				{
					JOptionPane.showMessageDialog(this, erreur.getMessage(),
						"Paramètres invalides", JOptionPane.ERROR_MESSAGE);
					return;
				}
				catch (IllegalStateException erreur)
				{
					JOptionPane.showMessageDialog(this, erreur.getMessage(), "Erreur XML", JOptionPane.ERROR_MESSAGE);
					return;
				}

				this.modeleMethodes.addElement(formaterMethode(stereo, nom, type, parametres, visibilite, estFinal));
				this.txtNomMethode   .setText("");
				this.txtParametres   .setText("");
				this.txtStereoMethode.setText("");
				this.cbReturnType    .setText("String");
				this.cbVisibiliteMethode.setSelectedIndex(0);
				this.chkFinalMethode    .setSelected(false);
				this.frameMere.dessinerUML();
			}
		}

		if (e.getSource() == this.btnModifierMethode)
		{
			int index = this.listeMethodes.getSelectedIndex();
			String nom = this.txtNomMethode.getText().trim();
			String type = this.cbReturnType.getText().trim();
			String parametres = this.txtParametres.getText().trim();
			String stereo = this.txtStereoMethode.getText().trim();
			String visibilite = (String) this.cbVisibiliteMethode.getSelectedItem();
			boolean estFinal = this.chkFinalMethode.isSelected();
			boolean estStatic = this.chkStaticMethode.isSelected();

			if (index < 0) return;
			if (nom.isEmpty())
			{
				JOptionPane.showMessageDialog(this, "Le nom de la méthode ne peut pas être vide.",
					"Méthode invalide", JOptionPane.WARNING_MESSAGE);
				return;
			}
			try
			{
				this.frameMere.getCtrl().modifierMethode(this.frameMere.getClasseSelectionnee(),
					index, nom, type, visibilite, parametres, estFinal, estStatic, stereo);
			}
			catch (IllegalArgumentException erreur)
			{
				JOptionPane.showMessageDialog(this, erreur.getMessage(),
					"Paramètres invalides", JOptionPane.ERROR_MESSAGE);
				return;
			}
			catch (IllegalStateException erreur)
			{
				JOptionPane.showMessageDialog(this, erreur.getMessage(), "Erreur XML", JOptionPane.ERROR_MESSAGE);
				return;
			}
			this.modeleMethodes.set(index,
				formaterMethode(stereo, nom, type, parametres, visibilite, estFinal));
			this.frameMere.dessinerUML();
		}

		if (e.getSource() == this.btnSupprimerAttribut)
		{
			int index = this.listeAttributs.getSelectedIndex();

			if (index != -1)
			{
				try
				{
					this.frameMere.getCtrl().supprimerAttribut(this.frameMere.getClasseSelectionnee(), index);
				}
				catch (IllegalStateException erreur)
				{
					JOptionPane.showMessageDialog(this, erreur.getMessage(), "Erreur XML", JOptionPane.ERROR_MESSAGE);
					return;
				}
				this.modeleAttributs.remove(index);
				int nouvelleTaille = this.modeleAttributs.getSize();
				if (nouvelleTaille > 0)
				{
					this.listeAttributs.setSelectedIndex(Math.min(index, nouvelleTaille - 1));
				}
				this.frameMere.dessinerUML();
			}
		}

		if (e.getSource() == this.btnSupprimerMethode)
		{
			int index = this.listeMethodes.getSelectedIndex();

			if (index != -1)
			{
				try
				{
					this.frameMere.getCtrl().supprimerMethode(this.frameMere.getClasseSelectionnee(), index);
				}
				catch (IllegalStateException erreur)
				{
					JOptionPane.showMessageDialog(this, erreur.getMessage(), "Erreur XML", JOptionPane.ERROR_MESSAGE);
					return;
				}
				this.modeleMethodes.remove(index);
				int nouvelleTaille = this.modeleMethodes.getSize();
				if (nouvelleTaille > 0)
				{
					this.listeMethodes.setSelectedIndex(Math.min(index, nouvelleTaille - 1));
				}
				this.frameMere.dessinerUML();
			}
		}
	}

	private void remplirAttribut(int index)
	{
		Attribut attribut = this.frameMere.getCtrl().getAttributClasse(this.frameMere.getClasseSelectionnee(), index);
		this.txtNomAttribut.setText(attribut.getNom());
		this.txtType.setText(attribut.getType());
		this.txtStereo.setText(String.join(", ", attribut.getStereotypes()));
		this.chkFinalAttribut.setSelected(attribut.isConstante());
		this.chkStaticAttribut.setSelected(attribut.isStatique());
		this.cbVisibiliteAttribut.setSelectedItem(texteVisibilite(attribut.getVisibilite()));
	}

	private void remplirMethode(int index)
	{
		Methode methode = this.frameMere.getCtrl().getMethodeClasse(this.frameMere.getClasseSelectionnee(), index);
		this.txtNomMethode.setText(methode.getNom());
		this.cbReturnType.setText(methode.getType());
		this.txtStereoMethode.setText(String.join(", ", methode.getStereotypes()));
		this.chkFinalMethode.setSelected(methode.isFinale());
		this.chkStaticMethode.setSelected(methode.isStatique());
		this.cbVisibiliteMethode.setSelectedItem(texteVisibilite(methode.getVisibilite()));

		StringBuilder parametres = new StringBuilder();
		for (Parametre parametre : methode.getParametres())
		{
			if (parametres.length() > 0) parametres.append(", ");
			parametres.append(parametre.getNom()).append(" : ").append(parametre.getType());
		}
		this.txtParametres.setText(parametres.toString());
	}

	private String texteVisibilite(Visibilite visibilite)
	{
		switch (visibilite)
		{
			case PRIVEE: return "Private";
			case PROTEGEE: return "Protected";
			default: return "Public";
		}
	}

	/**
	 * Formate un attribut selon les règles de notation UML.
	 * @param stereo le stéréotype de l'attribut.
	 * @param nom le nom de l'attribut.
	 * @param type le type de l'attribut.
	 * @param visibilite la visibilité de l'attribut.
	 * @param estFinal indique si l'attribut est final.
	 * @return la chaîne formatée représentant l'attribut.
	 */
	private String formaterAttribut(String stereo, String nom, String type, String visibilite, boolean estFinal)
	{
		String valeurVisibilite;
		switch (visibilite)
		{
			case "Public"   : valeurVisibilite = "+"; break;
			case "Private"  : valeurVisibilite = "-"; break;
			case "Protected": valeurVisibilite = "#"; break;
			default         : valeurVisibilite = "" ; break;
		}

		return (stereo.isEmpty() ? "" : "<<" + stereo + ">> ") + (estFinal ? " <<gelé>>" : "") + valeurVisibilite + " " + nom + ":" + type;
	}

	/**
	 * Formate une méthode selon les règles de notation UML.
	 * @param stereo le stéréotype de la méthode.
	 * @param nom le nom de la méthode.
	 * @param type le type de retour de la méthode.
	 * @param parametres les paramètres de la méthode.
	 * @param visibilite la visibilité de la méthode.
	 * @param estFinal indique si la méthode est finale.
	 * @return la chaîne formatée représentant la méthode.
	 */
	private String formaterMethode(String stereo, String nom, String type, String parametres, String visibilite, boolean estFinal)
	{
		String symbole;
		switch (visibilite)
		{
			case "Public"   : symbole = "+"; break;
			case "Private"  : symbole = "-"; break;
			case "Protected": symbole = "#"; break;
			default         : symbole = "" ; break;
		}
		return (stereo.isEmpty() ? "" : "<<" + stereo + ">> ") + (estFinal ? " <<gelé>>" : "") + symbole + " " + nom + "(" + parametres + ") : " + type;
	}

	/**
	 * Met à jour le panneau de propriétés pour afficher les attributs et méthodes de la classe sélectionnée.
	 * @param indexClasse l'index de la classe sélectionnée dans le modèle.
	 */
	public void setClasse(int indexClasse)
	{
		this.modeleAttributs.clear();
		this.modeleMethodes .clear();
		this.btnModifierAttribut.setEnabled(false);
		this.btnModifierMethode.setEnabled(false);

		if (indexClasse < 0 || indexClasse >= this.frameMere.getCtrl().getNombreClasses())
		{
			this.lblPropriete.setText("Classe :");
			return;
		}

		this.lblPropriete.setText("Classe : " + this.frameMere.getCtrl().getNomClasse(indexClasse));

		for (String attribut : this.frameMere.getCtrl().getAttributsClasse(indexClasse))
		{
			this.modeleAttributs.addElement(attribut);
		}

		for (String methode : this.frameMere.getCtrl().getMethodesClasse(indexClasse))
		{
			this.modeleMethodes.addElement(methode);
		}
	}
	
}
