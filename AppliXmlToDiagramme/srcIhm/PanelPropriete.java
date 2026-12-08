package AppliXmlToDiagramme.srcIhm;

import AppliXmlToDiagramme.srcMetier.Attribut;
import AppliXmlToDiagramme.srcMetier.ClasseUML;
import AppliXmlToDiagramme.srcMetier.Methode;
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

	private JPanel pnlHaut;
	private JPanel pnlPropriete;
	private JLabel lblPropriete;

	private JPanel pnlNom;
	private JLabel lblNom;
	private JTextField txtNom;

	private JPanel pnlType;
	private JLabel lblType;
	private JComboBox<String> cbType;

	private JPanel pnlVisibilite;
	private JLabel lblVisibilite;
	private JComboBox<String> cbVisibilite;

	private JPanel pnlAttributs;
	private JLabel lblAttributs;
	private DefaultListModel<Attribut> modeleAttributs;
	private JList<Attribut> listeAttributs;

	private JPanel pnlMethodes;
	private JLabel lblMethodes;
	private DefaultListModel<Methode> modeleMethodes;
	private JList<Methode> listeMethodes;

	private JPanel pnlBtnAttribut;
	private JButton btnAjouterAttribut;
	private JButton btnSupprimerAttribut;

	private JPanel pnlBtnMethode;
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

		this.pnlHaut = new JPanel(new GridLayout(4, 1, 4, 4));

		this.pnlPropriete = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.lblPropriete = new JLabel("Classe :");
		this.pnlPropriete.add(this.lblPropriete);

		this.pnlNom = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.lblNom = new JLabel("Nom :       ");
		this.txtNom = new JTextField(10);

		this.pnlType = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.lblType = new JLabel("Type :      ");
		this.cbType = new JComboBox<>(new String[]{"String", "int", "boolean"});

		this.pnlVisibilite = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.lblVisibilite = new JLabel("Visibilité :");
		String[] options = { "Public", "Private", "Protected" };
		this.cbVisibilite = new JComboBox<>(options);

		this.pnlAttributs = new JPanel(new BorderLayout(4, 4));

		this.lblAttributs = new JLabel("Attributs");
		this.modeleAttributs = new DefaultListModel<>();
		this.listeAttributs = new JList<>(this.modeleAttributs);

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

		this.pnlNom.add(this.lblNom);
		this.pnlNom.add(this.txtNom);

		this.pnlType.add(this.lblType);
		this.pnlType.add(this.cbType);

		this.pnlVisibilite.add(this.lblVisibilite);
		this.pnlVisibilite.add(this.cbVisibilite);

		this.pnlHaut.add(this.pnlPropriete);
		this.pnlHaut.add(this.pnlNom);
		this.pnlHaut.add(this.pnlType);
		this.pnlHaut.add(this.pnlVisibilite);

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

		JPanel pnlCentre = new JPanel(new GridLayout(3, 1, 0, 8));
		pnlCentre.add(this.pnlHaut, BorderLayout.NORTH);
		pnlCentre.add(this.pnlAttributs, BorderLayout.CENTER);
		pnlCentre.add(this.pnlMethodes, BorderLayout.SOUTH);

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
			String nom = this.txtNom.getText().trim();
			String type = (String) this.cbType.getSelectedItem();
			String visibilite = (String) this.cbVisibilite.getSelectedItem();
			switch (visibilite) {
				case "Public":
					visibilite = "+";
					break;
				case "Private":
					visibilite = "-";
					break;
				case "Protected":
					visibilite = "#";
					break;
				default:
					visibilite = "";
					break;
			}

			if (!nom.isEmpty())
			{
				Attribut attribut = new Attribut(nom, type,visibilite);
				this.modeleAttributs.addElement(attribut);
				this.txtNom.setText("");
				this.cbType.setSelectedIndex(0);
				this.cbVisibilite.setSelectedIndex(0);
			}
		}

		if (e.getSource() == this.btnAjouterMethode)
		{
			String nom = this.txtNom.getText().trim();
			String type = (String) this.cbType.getSelectedItem();
			String visibilite = (String) this.cbVisibilite.getSelectedItem();

			if (!nom.isEmpty())
			{
				Methode methode = new Methode(nom, type,visibilite);
				this.modeleMethodes.addElement(methode);
				this.txtNom.setText("");
				this.cbType.setSelectedIndex(0);
				this.cbVisibilite.setSelectedIndex(0);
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

	public void setClasse( ClasseUML classe )
	{
		if ( classe == null ) return;

		this.modeleAttributs.clear();
		this.modeleMethodes.clear();

		this.lblPropriete.setText("Classe : " + classe.getNom());

		for ( Attribut attribut : classe.getAttributs() )
		{
			this.modeleAttributs.addElement(attribut);
		}

		for ( Methode methode : classe.getMethodes() )
		{
			this.modeleMethodes.addElement(methode);
		}
	}
}
