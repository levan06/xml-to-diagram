package AppliXmlToDiagramme.srcIhm;

import AppliXmlToDiagramme.srcMetier.Attribut;
import AppliXmlToDiagramme.srcMetier.Methode;
import AppliXmlToDiagramme.srcMetier.Parametre;
import AppliXmlToDiagramme.srcMetier.Visibilite;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.font.TextAttribute;
import java.util.Collections;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.UIManager;

/* 
SAE 3.01 | Développement d'une application
- @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
- Groupe   : 8
*/

/** Panneau de consultation et de modification des attributs et méthodes sélectionnés. */
public class PanelPropriete extends JPanel implements ActionListener
{
	private JPanel pnlEntete;
	private JLabel lblTitre;

	private JPanel pnlCreationAttribut;
	private JPanel pnlPropriete;
	private JLabel lblPropriete;

	private JPanel     pnlNomFinalAttribut;
	private JLabel     lblNomAttribut;
	private JTextField txtNomAttribut;
	private JLabel     lblFinalAttribut;
	private JCheckBox  chkFinalAttribut;
	private JLabel     lblStaticAttribut;
	private JCheckBox  chkStaticAttribut;

	private JPanel     pnlNomFinalMethode;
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

	private JPanel            pnlVisibiliteAttribut;
	private JLabel            lblVisibiliteAttribut;
	private JComboBox<String> cbVisibiliteAttribut;

	private JPanel            pnlVisibiliteStrereoMethode;
	private JLabel            lblVisibiliteMethode;
	private JComboBox<String> cbVisibiliteMethode;
	private JLabel            lblStereoMethode;
	private JTextField        txtStereoMethode;

	private JPanel pnlAttributs;
	private JLabel lblAttributs;
	private JPanel listeAttributs;
	private int    indexAttributSelectionne;
	private JPanel ligneAttributSelectionnee;

	private JPanel pnlMethodes;
	private JLabel lblMethodes;
	private JPanel listeMethodes;
	private int    indexMethodeSelectionnee;
	private JPanel ligneMethodeSelectionnee;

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
- @param frameMere La fenêtre principale de l'application, qui sera notifiée des actions du panneau.
	 */
	public PanelPropriete(FrameAppli frameMere)
	{
		this.frameMere = frameMere;
		this.indexAttributSelectionne = -1;
		this.indexMethodeSelectionnee = -1;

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
		this.pnlNomFinalAttribut         = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlBtnAttribut              = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
		this.pnlTypeStereo               = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlVisibiliteAttribut       = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlNomFinalMethode          = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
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
		this.lblStaticMethode      = new JLabel("Static :");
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

		this.chkFinalAttribut  = new JCheckBox("");
		this.chkStaticAttribut = new JCheckBox("");

		this.cbVisibiliteAttribut = new JComboBox<>(options);
		this.cbVisibiliteMethode  = new JComboBox<>(options);

		this.chkFinalMethode  = new JCheckBox("");
		this.chkStaticMethode = new JCheckBox("");

		// Un panneau vertical permet d'afficher chaque membre avec sa propre case.
		this.listeAttributs = new JPanel();
		this.listeAttributs.setLayout(new BoxLayout(this.listeAttributs, BoxLayout.Y_AXIS));
		this.listeMethodes = new JPanel();
		this.listeMethodes.setLayout(new BoxLayout(this.listeMethodes, BoxLayout.Y_AXIS));

		this.cbReturnType.setText("String");
		this.txtStereoMethode.setText("");
		this.txtType.setText("String");
		this.txtStereo.setText("");

		/*-------------------------------*/
		/* positionnement des composants */
		/*-------------------------------*/

		this.pnlPropriete.add(this.lblPropriete);
		this.pnlEntete.add(this.lblTitre);

		this.pnlNomFinalAttribut.add(this.lblNomAttribut);
		this.pnlNomFinalAttribut.add(this.txtNomAttribut);
		this.pnlNomFinalAttribut.add(this.lblFinalAttribut);
		this.pnlNomFinalAttribut.add(this.chkFinalAttribut);
		this.pnlNomFinalAttribut.add(this.lblStaticAttribut);
		this.pnlNomFinalAttribut.add(this.chkStaticAttribut);

		this.pnlTypeStereo.add(this.lblType);
		this.pnlTypeStereo.add(this.txtType);
		this.pnlTypeStereo.add(this.lblStereo);
		this.pnlTypeStereo.add(this.txtStereo);

		this.pnlVisibiliteAttribut.add(this.lblVisibiliteAttribut);
		this.pnlVisibiliteAttribut.add(this.cbVisibiliteAttribut);

		this.pnlNomFinalMethode.add(this.lblNomMethode);
		this.pnlNomFinalMethode.add(this.txtNomMethode);
		this.pnlNomFinalMethode.add(this.lblFinalMethode);
		this.pnlNomFinalMethode.add(this.chkFinalMethode);
		this.pnlNomFinalMethode.add(this.lblStaticMethode);
		this.pnlNomFinalMethode.add(this.chkStaticMethode);

		this.pnlParametres.add(this.lblParametres);
		this.pnlParametres.add(this.txtParametres);

		this.pnlReturnType.add(this.lblReturnType);
		this.pnlReturnType.add(this.cbReturnType);

		this.pnlVisibiliteStrereoMethode.add(this.lblVisibiliteMethode);
		this.pnlVisibiliteStrereoMethode.add(this.cbVisibiliteMethode);
		this.pnlVisibiliteStrereoMethode.add(this.lblStereoMethode);
		this.pnlVisibiliteStrereoMethode.add(this.txtStereoMethode);

		this.pnlCreationAttribut.add(this.pnlPropriete);
		this.pnlCreationAttribut.add(this.pnlNomFinalAttribut);
		this.pnlCreationAttribut.add(this.pnlTypeStereo);
		this.pnlCreationAttribut.add(this.pnlVisibiliteAttribut);

		this.pnlCreationMethode.add(this.pnlNomFinalMethode);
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
				if (estFinal)
				{
					nom = nom.toUpperCase();
				}

				int indexClasse = this.frameMere.getClasseSelectionnee();
				try
				{
					this.frameMere.getCtrl().addAttribut(
						indexClasse, nom, type, visibiliteTexte, estFinal, estStatic, stereo
					);
				}
				catch (IllegalStateException erreur)
				{
					JOptionPane.showMessageDialog(this, erreur.getMessage(), "Erreur XML", JOptionPane.ERROR_MESSAGE);
					return;
				}

				int indexAttribut = this.frameMere.getCtrl().getAttributsClasse(indexClasse).size() - 1;
				this.listeAttributs.add(creerCaseAttribut(indexClasse, indexAttribut,
					formaterAttribut(stereo, nom, type, visibiliteTexte, estFinal), true));
				this.listeAttributs.revalidate();
				this.listeAttributs.repaint();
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
			int index = this.indexAttributSelectionne;
			String nom = this.txtNomAttribut.getText().trim();
			String type = this.txtType.getText().trim();
			String stereo = this.txtStereo.getText().trim();
			boolean estFinal = this.chkFinalAttribut.isSelected();
			boolean estStatic = this.chkStaticAttribut.isSelected();
			String visibilite = (String) this.cbVisibiliteAttribut.getSelectedItem();

			if (index < 0 || index >= this.listeAttributs.getComponentCount()) return;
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

			JPanel ligneAttribut = (JPanel) this.listeAttributs.getComponent(index);
			JCheckBox caseAttribut = (JCheckBox) ligneAttribut.getComponent(0);
			JLabel texteAttribut = (JLabel) ligneAttribut.getComponent(1);
			mettreTexteCase(texteAttribut, formaterAttribut(stereo, nom, type, visibilite, estFinal), caseAttribut.isSelected());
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

				int indexMethode = this.frameMere.getCtrl().getMethodesClasse(indexClasse).size() - 1;
				this.listeMethodes.add(creerCaseMethode(indexClasse, indexMethode,
					formaterMethode(stereo, nom, type, parametres, visibilite, estFinal), true));
				this.listeMethodes.revalidate();
				this.listeMethodes.repaint();
				this.txtNomMethode    .setText("");
				this.txtParametres    .setText("");
				this.txtStereoMethode .setText("");
				this.cbReturnType     .setText("String");
				this.cbVisibiliteMethode.setSelectedIndex(0);
				this.chkFinalMethode  .setSelected(false);
				this.chkStaticMethode .setSelected(false);
				this.frameMere.dessinerUML();
			}
		}

		if (e.getSource() == this.btnModifierMethode)
		{
			int index = this.indexMethodeSelectionnee;
			String nom = this.txtNomMethode.getText().trim();
			String type = this.cbReturnType.getText().trim();
			String parametres = this.txtParametres.getText().trim();
			String stereo = this.txtStereoMethode.getText().trim();
			String visibilite = (String) this.cbVisibiliteMethode.getSelectedItem();
			boolean estFinal = this.chkFinalMethode.isSelected();
			boolean estStatic = this.chkStaticMethode.isSelected();

			if (index < 0 || index >= this.listeMethodes.getComponentCount()) return;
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

			JPanel ligneMethode = (JPanel) this.listeMethodes.getComponent(index);
			JCheckBox caseMethode = (JCheckBox) ligneMethode.getComponent(0);
			JLabel texteMethode = (JLabel) ligneMethode.getComponent(1);
			mettreTexteCase(texteMethode, formaterMethode(stereo, nom, type, parametres, visibilite, estFinal), caseMethode.isSelected());
			this.frameMere.dessinerUML();
		}

		if (e.getSource() == this.btnSupprimerAttribut)
		{
			int indexClasse = this.frameMere.getClasseSelectionnee();
			int index = this.indexAttributSelectionne;
			if (index >= 0)
			{
				try
				{
					this.frameMere.getCtrl().supprimerAttribut(indexClasse, index);
				}
				catch (IllegalStateException erreur)
				{
					JOptionPane.showMessageDialog(this, erreur.getMessage(), "Erreur XML", JOptionPane.ERROR_MESSAGE);
					return;
				}
				this.setClasse(indexClasse);
				this.frameMere.dessinerUML();
			}
		}

		if (e.getSource() == this.btnSupprimerMethode)
		{
			int indexClasse = this.frameMere.getClasseSelectionnee();
			int index = this.indexMethodeSelectionnee;
			if (index >= 0)
			{
				try
				{
					this.frameMere.getCtrl().supprimerMethode(indexClasse, index);
				}
				catch (IllegalStateException erreur)
				{
					JOptionPane.showMessageDialog(this, erreur.getMessage(), "Erreur XML", JOptionPane.ERROR_MESSAGE);
					return;
				}
				this.setClasse(indexClasse);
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

	/** Construit la case d'un attribut et la relie à son entrée dans le modèle. */
	private JPanel creerCaseAttribut(int indexClasse, int indexAttribut, String texte, boolean affiche)
	{
		return creerCaseMembre(indexClasse, indexAttribut, texte, affiche, true);
	}

	/** Construit la case d'une méthode et la relie à son entrée dans le modèle. */
	private JPanel creerCaseMethode(int indexClasse, int indexMethode, String texte, boolean affiche)
	{
		return creerCaseMembre(indexClasse, indexMethode, texte, affiche, false);
	}

	/**
	 * Crée une case qui masque ou réaffiche un membre dans le diagramme.
	 * Une case cochée signifie que le membre est masqué et doit être barré dans le panneau.
	 */
	private JPanel creerCaseMembre(int indexClasse, int indexMembre, String texte, boolean affiche, boolean attribut)
	{
		JPanel ligne = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
		JCheckBox caseMembre = new JCheckBox();
		JLabel texteMembre = new JLabel();
		caseMembre.setSelected(!affiche);
		mettreTexteCase(texteMembre, texte, !affiche);
		ligne.setOpaque(true);
		ligne.add(caseMembre);
		ligne.add(texteMembre);
		caseMembre.addItemListener(e ->
		{
			boolean masquer = e.getStateChange() == ItemEvent.SELECTED;
			mettreTexteCase(texteMembre, texte, masquer);
			if (attribut)
			{
				this.frameMere.getCtrl().setAttributAffiche(indexClasse, indexMembre, !masquer);
			}
			else
			{
				this.frameMere.getCtrl().setMethodeAffiche(indexClasse, indexMembre, !masquer);
			}
			this.frameMere.dessinerUML();
		});

		// Seul le clic sur la case change la visibilité; le texte sélectionne la ligne.
		texteMembre.addMouseListener(new MouseAdapter()
		{
			@Override
			public void mouseClicked(MouseEvent e)
			{
				selectionnerLigne(ligne, indexClasse, indexMembre, attribut);
			}
		});
		return ligne;
	}

	/** Sélectionne une ligne pour les actions Modifier ou Supprimer, sans toucher à sa case. */
	private void selectionnerLigne(JPanel ligne, int indexClasse, int indexMembre, boolean attribut)
	{
		if (attribut)
		{
			if (this.ligneAttributSelectionnee != null)
			{
				this.ligneAttributSelectionnee.setBackground(UIManager.getColor("Panel.background"));
			}
			this.ligneAttributSelectionnee = ligne;
			this.indexAttributSelectionne = indexMembre;
			this.btnModifierAttribut.setEnabled(true);
			remplirAttribut(indexMembre);
		}
		else
		{
			if (this.ligneMethodeSelectionnee != null)
			{
				this.ligneMethodeSelectionnee.setBackground(UIManager.getColor("Panel.background"));
			}
			this.ligneMethodeSelectionnee = ligne;
			this.indexMethodeSelectionnee = indexMembre;
			this.btnModifierMethode.setEnabled(true);
			remplirMethode(indexMembre);
		}
		ligne.setBackground(UIManager.getColor("List.selectionBackground"));
	}

	/** Affiche le texte normal ou barré selon l'état de visibilité du membre. */
	private void mettreTexteCase(JLabel texteMembre, String texte, boolean barre)
	{
		Font policeNormale = UIManager.getFont("CheckBox.font");
		texteMembre.setText(texte);
		texteMembre.setFont(barre
			? policeNormale.deriveFont(Collections.singletonMap(
				TextAttribute.STRIKETHROUGH, TextAttribute.STRIKETHROUGH_ON))
			: policeNormale);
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
		this.indexAttributSelectionne = -1;
		this.indexMethodeSelectionnee = -1;
		this.ligneAttributSelectionnee = null;
		this.ligneMethodeSelectionnee = null;
		this.btnModifierAttribut.setEnabled(false);
		this.btnModifierMethode.setEnabled(false);
		// Reconstruit les deux listes en conservant l'état de visibilité enregistré dans le modèle.
		this.listeAttributs.removeAll();
		this.listeMethodes.removeAll();

		if (indexClasse < 0 || indexClasse >= this.frameMere.getCtrl().getNombreClasses())
		{
			this.lblPropriete.setText("Classe :");
			return;
		}

		this.lblPropriete.setText("Classe : " + this.frameMere.getCtrl().getNomClasse(indexClasse));

		int indexMembre = 0;
		for (String attribut : this.frameMere.getCtrl().getAttributsClasse(indexClasse))
		{
			this.listeAttributs.add(creerCaseAttribut(indexClasse, indexMembre, attribut,
				this.frameMere.getCtrl().isAttributAffiche(indexClasse, indexMembre)));
			indexMembre++;
		}
		this.listeAttributs.revalidate();
		this.listeAttributs.repaint();

		indexMembre = 0;
		for (String methode : this.frameMere.getCtrl().getMethodesClasse(indexClasse))
		{
			this.listeMethodes.add(creerCaseMethode(indexClasse, indexMembre, methode,
				this.frameMere.getCtrl().isMethodeAffiche(indexClasse, indexMembre)));
			indexMembre++;
		}
		this.listeMethodes.revalidate();
		this.listeMethodes.repaint();
	}
}
