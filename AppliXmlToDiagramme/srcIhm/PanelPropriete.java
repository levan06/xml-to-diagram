package AppliXmlToDiagramme.srcIhm;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.Dimension;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

public class PanelPropriete extends JPanel implements ActionListener, FocusListener, KeyListener
{
	private JPanel pnlEntete;
	private JLabel lblTitre;

	private JPanel pnlHaut;
	private JPanel pnlPropriete;
	private JLabel lblPropriete;

	private JPanel pnlNom;
	private JLabel lblNom;
	private JTextField txtNom;

	private JPanel pnlVisibilite;
	private JLabel lblVisibilite;
	private JComboBox<String> cbVisibilite;

	private JPanel pnlAttributs;
	private JLabel lblAttributs;
	private DefaultListModel<String> modeleAttributs;
	private JList<String> listeAttributs;

	private JPanel pnlBasAttributs;
	private JTextField txtAttribut;
	private JPanel pnlBtn;
	private JButton btnAjouter;
	private JButton btnSupprimer;

	private FrameAppli frameMere;

	public PanelPropriete( FrameAppli frameMere )
	{
		this.frameMere = frameMere;

		this.setLayout(new BorderLayout());
		this.setBackground(new Color(242, 242, 240));

		this.lblTitre = new JLabel("Propriétés");

		this.pnlEntete = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlEntete.add(this.lblTitre);

		this.pnlHaut = new JPanel(new GridLayout(3, 1, 4, 4));

		this.pnlPropriete = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.lblPropriete = new JLabel("Propriétés :");
		this.pnlPropriete.add(this.lblPropriete);

		this.pnlNom = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.lblNom = new JLabel("Nom :       ");
		this.txtNom = new JTextField(10);
		this.pnlNom.add(this.lblNom);
		this.pnlNom.add(this.txtNom);

		this.pnlVisibilite = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.lblVisibilite = new JLabel("Visibilité :");
		String[] options = { "Public", "Private", "Protected" };
		this.cbVisibilite = new JComboBox<>(options);
		this.pnlVisibilite.add(this.lblVisibilite);
		this.pnlVisibilite.add(this.cbVisibilite);

		this.pnlHaut.add(this.pnlPropriete);
		this.pnlHaut.add(this.pnlNom);
		this.pnlHaut.add(this.pnlVisibilite);

		this.pnlAttributs = new JPanel(new BorderLayout(4, 4));

		this.lblAttributs = new JLabel("Attributs");
		this.modeleAttributs = new DefaultListModel<>();
		this.listeAttributs = new JList<>(this.modeleAttributs);

		this.pnlBasAttributs = new JPanel(new GridLayout(2, 1, 4, 4));

		this.txtAttribut = new JTextField();

		this.pnlBtn = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
		this.btnAjouter = new JButton("ajouter");
		this.btnSupprimer = new JButton("Supprimer");
		this.pnlBtn.add(this.btnAjouter);
		this.pnlBtn.add(this.btnSupprimer);

		this.pnlBasAttributs.add(this.txtAttribut);
		this.pnlBasAttributs.add(this.pnlBtn);

		this.pnlAttributs.add(this.lblAttributs, BorderLayout.NORTH);
		this.pnlAttributs.add(new JScrollPane(this.listeAttributs), BorderLayout.CENTER);
		this.pnlAttributs.add(this.pnlBasAttributs, BorderLayout.SOUTH);

		JPanel pnlCentre = new JPanel(new BorderLayout(0, 8));
		pnlCentre.add(this.pnlHaut, BorderLayout.NORTH);
		pnlCentre.add(this.pnlAttributs, BorderLayout.CENTER);

		this.add(this.pnlEntete, BorderLayout.NORTH);
		this.add(pnlCentre, BorderLayout.CENTER);

		this.txtNom.addActionListener(this);
		this.txtNom.addFocusListener(this);
		this.txtNom.addKeyListener(this);
		this.btnAjouter.addActionListener(this);
		this.btnSupprimer.addActionListener(this);
	}

	public void actionPerformed(ActionEvent e)
	{
		if (e.getSource() == this.btnAjouter)
		{
			String attribut = this.txtAttribut.getText().trim();

			if (!attribut.isEmpty())
			{
				this.modeleAttributs.addElement(attribut);
				this.txtAttribut.setText("");
			}
		}

		if (e.getSource() == this.btnSupprimer)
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
	}

	public void focusGained(FocusEvent e)
	{
	}

	public void focusLost(FocusEvent e)
	{
		if (e.getSource() == this.txtNom)
		{
			mettreAJourTitrePropriete();
		}
	}

	public void keyTyped(KeyEvent e)
	{
	}

	public void keyPressed(KeyEvent e)
	{
	}

	public void keyReleased(KeyEvent e)
	{
		if (e.getSource() == this.txtNom)
		{
			mettreAJourTitrePropriete();
		}
	}

	private void mettreAJourTitrePropriete()
	{
		String nom = this.txtNom.getText().trim();

		if (nom.isEmpty())
		{
			this.lblPropriete.setText("Propriétés :");
		}
		else
		{
			this.lblPropriete.setText("Propriétés : " + nom);
		}
	}
}
