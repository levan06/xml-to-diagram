package AppliXmlToDiagramme.srcIhm;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

public class PanelPropriete extends JPanel implements ActionListener
{
	private JPanel pnlEntete;
	private JLabel lblTitre;

	private JPanel pnlCreationAttribut;
	private JPanel pnlPropriete;
	private JLabel lblPropriete;

	private JPanel pnlNomAttribut;
	private JLabel lblNomAttribut;
	private JTextField txtNomAttribut;

	private JPanel pnlNomMethode;
	private JLabel lblNomMethode;
	private JTextField txtNomMethode;

	private JPanel pnlCreationMethode;
	private JPanel pnlParametres;
	private JLabel lblParametres;
	private JTextField txtParametres;

	private JPanel pnlType;
	private JLabel lblType;
	private JTextField txtType;

	private JPanel pnlReturnType;
	private JLabel lblReturnType;
	private JTextField cbReturnType;

	private JPanel pnlVisibiliteAttribut;
	private JLabel lblVisibiliteAttribut;
	private JComboBox<String> cbVisibiliteAttribut;

	private JPanel pnlVisibiliteMethode;
	private JLabel lblVisibiliteMethode;
	private JComboBox<String> cbVisibiliteMethode;

	private JPanel pnlAttributs;
	private JLabel lblAttributs;
	private DefaultListModel<String> modeleAttributs;
	private JList<String> listeAttributs;

	private JPanel pnlMethodes;
	private JLabel lblMethodes;
	private DefaultListModel<String> modeleMethodes;
	private JList<String> listeMethodes;

	private JPanel  pnlBtnAttribut;
	private JButton btnAjouterAttribut;
	private JButton btnSupprimerAttribut;

	private JPanel  pnlBtnMethode;
	private JButton btnAjouterMethode;
	private JButton btnSupprimerMethode;

	private FrameAppli frameMere;

	public PanelPropriete( FrameAppli frameMere )
	{
		this.frameMere = frameMere;

		this.setLayout(new BorderLayout());
		this.setBackground(new Color(242, 242, 240));

		this.lblTitre = new JLabel("Propriétés");

		this.pnlEntete = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));

		this.pnlCreationAttribut = new JPanel(new GridLayout(4, 1, 4, 4));

		this.pnlPropriete = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.lblPropriete = new JLabel("Classe :");
		this.pnlPropriete.add(this.lblPropriete);

		this.pnlNomAttribut = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.lblNomAttribut = new JLabel("Nom :       ");
		this.txtNomAttribut = new JTextField(10);

		this.pnlType = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.lblType = new JLabel("Type :      ");
		this.txtType = new JTextField(10);
		this.txtType.setText("String");

		this.pnlVisibiliteAttribut = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.lblVisibiliteAttribut = new JLabel("Visibilité :");
		String[] options = { "Public", "Private", "Protected" };
		this.cbVisibiliteAttribut = new JComboBox<>(options);

		this.pnlAttributs = new JPanel(new BorderLayout(4, 4));

		this.lblAttributs = new JLabel("Attributs");
		this.modeleAttributs = new DefaultListModel<>();
		this.listeAttributs = new JList<>(this.modeleAttributs);

		this.pnlCreationMethode = new JPanel(new GridLayout(4, 1, 4, 4));

		this.pnlNomMethode = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.lblNomMethode = new JLabel("Nom :       ");
		this.txtNomMethode = new JTextField(10);

		this.pnlVisibiliteMethode = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.lblVisibiliteMethode = new JLabel("Visibilité :");
		this.cbVisibiliteMethode = new JComboBox<>(options);

		this.pnlParametres = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.lblParametres = new JLabel("Paramètres ( séparés par des virgules ) : ");
		this.txtParametres = new JTextField(10);

		this.pnlReturnType = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.lblReturnType = new JLabel("Type de retour :");
		this.cbReturnType = new JTextField(10);
		this.cbReturnType.setText("String");

		this.pnlMethodes = new JPanel(new BorderLayout(4, 4));

		this.lblMethodes = new JLabel("Methodes");
		this.modeleMethodes = new DefaultListModel<>();
		this.listeMethodes = new JList<>(this.modeleMethodes);

		this.pnlBtnAttribut = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
		this.btnAjouterAttribut = new JButton("ajouter");
		this.btnSupprimerAttribut = new JButton("Supprimer");

		this.pnlBtnMethode = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
		this.btnAjouterMethode = new JButton("ajouter");
		this.btnSupprimerMethode = new JButton("Supprimer");

		this.pnlEntete.add(this.lblTitre);

		this.pnlNomAttribut.add(this.lblNomAttribut);
		this.pnlNomAttribut.add(this.txtNomAttribut);

		this.pnlType.add(this.lblType);
		this.pnlType.add(this.txtType);

		this.pnlVisibiliteAttribut.add(this.lblVisibiliteAttribut);
		this.pnlVisibiliteAttribut.add(this.cbVisibiliteAttribut);

		this.pnlNomMethode.add(this.lblNomMethode);
		this.pnlNomMethode.add(this.txtNomMethode);

		this.pnlParametres.add(this.lblParametres);
		this.pnlParametres.add(this.txtParametres);

		this.pnlReturnType.add(this.lblReturnType);
		this.pnlReturnType.add(this.cbReturnType);

		this.pnlVisibiliteAttribut.add(this.lblVisibiliteAttribut);
		this.pnlVisibiliteAttribut.add(this.cbVisibiliteAttribut);

		this.pnlVisibiliteMethode.add(this.lblVisibiliteMethode);
		this.pnlVisibiliteMethode.add(this.cbVisibiliteMethode);

		this.pnlCreationAttribut.add(this.pnlPropriete);
		this.pnlCreationAttribut.add(this.pnlNomAttribut);
		this.pnlCreationAttribut.add(this.pnlType);
		this.pnlCreationAttribut.add(this.pnlVisibiliteAttribut);

		this.pnlCreationMethode.add(this.pnlNomMethode);
		this.pnlCreationMethode.add(this.pnlVisibiliteMethode);
		this.pnlCreationMethode.add(this.pnlParametres);
		this.pnlCreationMethode.add(this.pnlReturnType);

		this.pnlBtnAttribut.add(this.btnAjouterAttribut);
		this.pnlBtnAttribut.add(this.btnSupprimerAttribut);

		this.pnlBtnMethode.add(this.btnAjouterMethode);
		this.pnlBtnMethode.add(this.btnSupprimerMethode);

		this.pnlAttributs.add(this.lblAttributs, BorderLayout.NORTH);
		this.pnlAttributs.add(new JScrollPane(this.listeAttributs), BorderLayout.CENTER);
		this.pnlAttributs.add(this.pnlBtnAttribut, BorderLayout.SOUTH);

		this.pnlMethodes.add(this.lblMethodes, BorderLayout.NORTH);
		this.pnlMethodes.add(new JScrollPane(this.listeMethodes), BorderLayout.CENTER);
		this.pnlMethodes.add(this.pnlBtnMethode, BorderLayout.SOUTH);

		JPanel pnlCentre = new JPanel(new GridLayout(4, 1, 0, 8));
		pnlCentre.add(this.pnlCreationAttribut);
		pnlCentre.add(this.pnlAttributs       );
		pnlCentre.add(this.pnlCreationMethode );
		pnlCentre.add(this.pnlMethodes        );

		this.add(this.pnlEntete, BorderLayout.NORTH);
		this.add(pnlCentre, BorderLayout.CENTER);

		this.btnAjouterAttribut.addActionListener(this);
		this.btnSupprimerAttribut.addActionListener(this);
		this.btnAjouterMethode.addActionListener(this);
		this.btnSupprimerMethode.addActionListener(this);
	}

	public void actionPerformed(ActionEvent e)
	{
		if (e.getSource() == this.btnAjouterAttribut)
		{
			String nom = this.txtNomAttribut.getText().trim();
			String type = this.txtType.getText().trim();
			String visibiliteTexte = (String) this.cbVisibiliteAttribut.getSelectedItem();

			if (!nom.isEmpty())
			{
				this.modeleAttributs.addElement(formaterAttribut(nom, type, visibiliteTexte));
				this.txtNomAttribut.setText("");
				this.txtType.setText("String");
				this.cbVisibiliteAttribut.setSelectedIndex(0);
			}
		}

		if (e.getSource() == this.btnAjouterMethode)
		{
			String nom = this.txtNomMethode.getText().trim();
			String type = this.cbReturnType.getText().trim();
			String parametres = this.txtParametres.getText().trim();
			String visibilite = (String) this.cbVisibiliteMethode.getSelectedItem();

			if (!nom.isEmpty())
			{
				this.modeleMethodes.addElement(formaterMethode(nom, type, parametres, visibilite));
				this.txtNomMethode.setText("");
				this.txtParametres.setText("");
				this.cbReturnType.setText("String");
				this.cbVisibiliteMethode.setSelectedIndex(0);
			}
		}

		if (e.getSource() == this.btnSupprimerAttribut)
		{
			int index = this.listeAttributs.getSelectedIndex();

			if (index != -1)
			{
				this.modeleAttributs.remove(index);
				int nouvelleTaille = this.modeleAttributs.getSize();
				if (nouvelleTaille > 0)
				{
					this.listeAttributs.setSelectedIndex(Math.min(index, nouvelleTaille - 1));
				}
			}
		}

		if (e.getSource() == this.btnSupprimerMethode)
		{
			int index = this.listeMethodes.getSelectedIndex();

			if (index != -1)
			{
				this.modeleMethodes.remove(index);
				int nouvelleTaille = this.modeleMethodes.getSize();
				if (nouvelleTaille > 0)
				{
					this.listeMethodes.setSelectedIndex(Math.min(index, nouvelleTaille - 1));
				}
			}
		}
	}

	private String formaterAttribut(String nom, String type, String visibilite)
	{
		String valeurVisibilite;
		switch (visibilite)
		{
			case "Public": valeurVisibilite = "+"; break;
			case "Private": valeurVisibilite = "-"; break;
			case "Protected": valeurVisibilite = "#"; break;
			default: valeurVisibilite = ""; break;
		}
		return valeurVisibilite + " " + nom + ":" + type;
	}

	private String formaterMethode(String nom, String type, String parametres, String visibilite)
	{
		String symbole;
		switch (visibilite)
		{
			case "Public": symbole = "+"; break;
			case "Private": symbole = "-"; break;
			case "Protected": symbole = "#"; break;
			default: symbole = ""; break;
		}
		return symbole + " " + nom + "(" + parametres + ") : " + type;
	}

	public void setClasse(int indexClasse)
	{
		this.modeleAttributs.clear();
		this.modeleMethodes.clear();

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
