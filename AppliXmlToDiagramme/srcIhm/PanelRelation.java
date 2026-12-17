package AppliXmlToDiagramme.srcIhm;

import AppliXmlToDiagramme.srcControleur.ControleurPrincipal;
import AppliXmlToDiagramme.srcDTO.ExtremiteDTO;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;


public class PanelRelation extends JPanel implements ActionListener, ListSelectionListener
{
	private FrameAppli frameMere;
	private ControleurPrincipal ctrl;

	private String[] optionMulti;
	private String[] optionTypeRel;

	private JPanel pnlTop;
	private JPanel pnlCentre;
	private JPanel pnlBottom;

	private JPanel pnlFormulaire;

	private JPanel pnlTypeRel;
	
	private JPanel pnlSrcClasse;
	private JPanel pnlSrcMulti;
	private JPanel pnlSrcRole;
	
	private JPanel pnlCibClasse;
	private JPanel pnlCibMulti;
	private JPanel pnlCibRole;

	private JPanel pnlLstRelation;


	private JButton btnAjouter;
	private JButton btnEnregistrer;
	private JButton btnSupprimer;
	private JButton btnAnnuler;

	private JTextField txtFldSrcRole;
	private JTextField txtFldCibRole;

	private DefaultComboBoxModel<String> cbMdlSrcClasse;
	private DefaultComboBoxModel<String> cbMdlCibClasse;

	private DefaultListModel<String> lstMdlRelation;

	private JList<String> jLstRelation;

	private JComboBox<String> cbTypeRel;
 	private JComboBox<String> cbSrcClasse;
	private JComboBox<String> cbSrcMulti;
	private JComboBox<String> cbCibClasse;
	private JComboBox<String> cbCibMulti;


	public PanelRelation( FrameAppli frameMere )
	{
		this.frameMere = frameMere;
		this.ctrl = this.frameMere.getCtrl();

		this.setLayout(new BorderLayout());
		this.setBackground(new Color(242, 242, 240));

		
		String classe = "Classe : ";
		String multi  = "Multiplicité : ";
		String role   = "Role : ";

		this.optionMulti   = new String[] { "0", "0..1", "*", "1", "1..*" };
		this.optionTypeRel = new String[] { "Association", "Héritage", "Implémentation"};
		


		/*-------------------------------*/
		/* Création des composants       */
		/*-------------------------------*/

		this.pnlTop         = new JPanel(new GridLayout( 2, 1 ));
		this.pnlCentre      = new JPanel(new BorderLayout());
		this.pnlBottom      = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));

		this.pnlFormulaire  = new JPanel(new GridLayout( 8, 1));

		this.pnlTypeRel     = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));

		this.pnlSrcClasse   = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlSrcMulti    = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlSrcRole     = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));

		this.pnlCibClasse   = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlCibMulti    = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlCibRole     = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));

		this.pnlLstRelation = new JPanel(new BorderLayout( 2, 1 ));

		

		this.btnAjouter     = new JButton("Ajouter"    );
		this.btnEnregistrer = new JButton("Enregistrer");
		this.btnSupprimer   = new JButton("Supprimer"  );
		this.btnAnnuler     = new JButton("Annuler"    );

		this.txtFldSrcRole = new JTextField(10);
		this.txtFldCibRole = new JTextField(10);
		
		this.cbMdlSrcClasse = new DefaultComboBoxModel<>();
		this.cbMdlCibClasse = new DefaultComboBoxModel<>();

		this.cbTypeRel   = new JComboBox<>(this.optionTypeRel);
		this.cbSrcClasse = new JComboBox<>(this.cbMdlSrcClasse);
		this.cbSrcMulti  = new JComboBox<>(optionMulti);

		this.cbCibClasse = new JComboBox<>(this.cbMdlCibClasse);
		this.cbCibMulti  = new JComboBox<>(optionMulti);

		this.lstMdlRelation = new DefaultListModel<>();

		this.jLstRelation = new JList<>(this.lstMdlRelation);
		

		/*-------------------------------*/
		/* positionnement des composants */
		/*-------------------------------*/

		this.pnlTypeRel.add(new JLabel("Type de relation : "));
		this.pnlTypeRel.add(this.cbTypeRel);

		this.pnlSrcClasse.add(new JLabel(classe));
		this.pnlSrcClasse.add(this.cbSrcClasse);

		this.pnlSrcMulti.add(new JLabel(multi));
		this.pnlSrcMulti.add(this.cbSrcMulti);

		this.pnlSrcRole.add(new JLabel(role));
		this.pnlSrcRole.add(this.txtFldSrcRole);

		this.pnlCibClasse.add(new JLabel(classe));
		this.pnlCibClasse.add(this.cbCibClasse);

		this.pnlCibMulti.add(new JLabel(multi));
		this.pnlCibMulti.add(this.cbCibMulti);
		
		this.pnlCibRole.add(new JLabel(role));
		this.pnlCibRole.add(this.txtFldCibRole);

		this.pnlLstRelation.add(new JLabel("Liste Relation :"), BorderLayout.NORTH);
		this.pnlLstRelation.add(new JScrollPane(this.jLstRelation), BorderLayout.CENTER);



		this.pnlTop.add(new JLabel("Relation"));

		this.pnlTop.add(this.pnlTypeRel);
		
		this.pnlFormulaire.add(new JLabel("Source"));
		this.pnlFormulaire.add(this.pnlSrcClasse);
		this.pnlFormulaire.add(this.pnlSrcMulti);
		this.pnlFormulaire.add(this.pnlSrcRole);

		this.pnlFormulaire.add(new JLabel("Cible"));
		this.pnlFormulaire.add(this.pnlCibClasse);
		this.pnlFormulaire.add(this.pnlCibMulti);
		this.pnlFormulaire.add(this.pnlCibRole);


		this.pnlCentre.add(this.pnlFormulaire, BorderLayout.NORTH);

		this.pnlCentre.add(this.pnlLstRelation, BorderLayout.CENTER);
		

		this.pnlBottom.add(this.btnAjouter);
		this.pnlBottom.add(this.btnEnregistrer);
		this.pnlBottom.add(this.btnSupprimer);
		this.pnlBottom.add(this.btnAnnuler);


		this.add(this.pnlTop   , BorderLayout.NORTH );
		this.add(this.pnlCentre, BorderLayout.CENTER);
		this.add(this.pnlBottom, BorderLayout.SOUTH );

		/*-------------------------------*/
		/* Activation des composants     */
		/*-------------------------------*/

		this.btnAjouter    .addActionListener(this);
		this.btnEnregistrer.addActionListener(this);
		this.btnSupprimer  .addActionListener(this);
		this.btnAnnuler    .addActionListener(this);

		this.jLstRelation  .addListSelectionListener(this);

		
	}

	@Override
	public void actionPerformed(ActionEvent e)
	{
		
		
		if ( e.getSource() == this.btnAjouter )
		{
			this.ajouterRelation();

			this.frameMere.dessinerUML();
			this.acutaliserListRelation();
		}

		if ( e.getSource() == this.btnEnregistrer && this.jLstRelation.getSelectedIndex() >= 0 )
		{
			this.modifierRelation();

			this.frameMere.dessinerUML();
			this.acutaliserListRelation();
		}

		if ( e.getSource() == this.btnSupprimer && this.jLstRelation.getSelectedIndex() >= 0 )
		{
			this.supprimerRelation();
			
			this.frameMere.dessinerUML();
			this.acutaliserListRelation();
		}
		

		if ( e.getSource() == this.btnAnnuler )
			this.frameMere.cacherRelation();

	}

	@Override
	public void valueChanged(ListSelectionEvent e)
	{
		int indexRel, typeRel, indexClasseSrc, indexClasseCib;
		String multiSrc, multiCib, roleSrc, roleCib;

		if (e.getValueIsAdjusting())
		{
			indexRel = this.jLstRelation.getSelectedIndex();

			typeRel = this.ctrl.getIndexTypeRelation(indexRel);

			indexClasseSrc = this.ctrl.getIndexClasseSourceRelation(indexRel);
			indexClasseCib = this.ctrl.getIndexClasseCibleRelation (indexRel);

			multiSrc = this.ctrl.getMultipliciteSourceRelation(indexRel);
			multiCib = this.ctrl.getMultipliciteCibleRelation (indexRel);

			roleSrc = this.ctrl.getRoleSourceRelation(indexRel);
			roleCib = this.ctrl.getRoleCibleRelation (indexRel);


			this.cbTypeRel.setSelectedIndex(typeRel);

			this.cbSrcClasse.setSelectedIndex(indexClasseSrc);
			this.cbCibClasse.setSelectedIndex(indexClasseCib);

			for ( String multi : this.optionMulti )
			{
				if ( multi.equals(multiSrc) ) this.cbSrcMulti.setSelectedItem(multi);
				if ( multi.equals(multiCib) ) this.cbCibMulti.setSelectedItem(multi);
			}

			this.txtFldSrcRole.setText(roleSrc);
			this.txtFldCibRole.setText(roleCib);
		}
	}

	private void actualiserListClasse()
	{
		this.cbMdlSrcClasse.removeAllElements();
		this.cbMdlCibClasse.removeAllElements();
		
		for (int cpt = 0; cpt < this.ctrl.getNombreClasses(); cpt++)
		{
			this.cbMdlSrcClasse.addElement( this.ctrl.getNomClasse(cpt) );
			this.cbMdlCibClasse.addElement( this.ctrl.getNomClasse(cpt) );
		}	
		
	}

	private void acutaliserListRelation()
	{
		this.lstMdlRelation.clear();

		for (int cpt = 0; cpt < this.ctrl.getNombreRelations(); cpt++)
		{
			this.lstMdlRelation.addElement( this.ctrl.getNomRelation(cpt) );
		}
	}

	public void afficher()
	{
		this.actualiserListClasse  ();
		this.acutaliserListRelation();

		this.setVisible(true);
	}

	public void afficher(int indexSrc, int indexCib)
	{
		this.actualiserListClasse  ();
		this.acutaliserListRelation();

		this.cbSrcClasse.setSelectedIndex(indexSrc);
		this.cbCibClasse.setSelectedIndex(indexCib);

		this.setVisible(true);
	}

	public void cacher()
	{
		this.setVisible(false);

		this.jLstRelation.clearSelection();
		
		//this.cbSrcClasse.setSelectedIndex(0);
		this.cbSrcMulti .setSelectedIndex(0);
		this.txtFldSrcRole.setText("");
		
		//this.cbCibClasse.setSelectedIndex(0);
		this.cbCibMulti .setSelectedIndex(0);
		this.txtFldCibRole.setText("");
	}

	private void ajouterRelation()
	{
		ExtremiteDTO srcRelation, cibRelation;
		int    typeRel;
		int    srcClasse, cibClasse;
		String srcMulti,  cibMulti,
		       srcRole,   cibRole;
		
		boolean srcNav, cibNav;
		

		typeRel = this.cbTypeRel.getSelectedIndex();
		
		srcClasse = this.cbSrcClasse.getSelectedIndex();
		srcMulti  = (String)this.cbSrcMulti .getSelectedItem();
		srcRole   = this.txtFldSrcRole.getText();
		srcNav    = typeRel == 0;


		cibClasse = this.cbCibClasse.getSelectedIndex();
		cibMulti  = (String)this.cbCibMulti .getSelectedItem();
		cibRole   = this.txtFldCibRole.getText();
		cibNav    = true;

		srcRelation = new ExtremiteDTO( srcClasse, srcMulti, srcRole, srcNav);
		cibRelation = new ExtremiteDTO( cibClasse, cibMulti, cibRole, cibNav);
		
		

		this.ctrl.ajouterRelation( srcRelation, cibRelation, typeRel );

	}

	private void modifierRelation()
	{
		int indexRel, indexClasseSrc, indexClasseCib;
		ExtremiteDTO dtoSource, dtoCible;
		int typeRel;
		String multiSrc, multiCib, roleSrc, roleCib;

		
		indexRel = this.jLstRelation.getSelectedIndex();
		
		indexClasseSrc = this.ctrl.getIndexClasseSourceRelation(indexRel);
		indexClasseCib = this.ctrl.getIndexClasseCibleRelation (indexRel);

		typeRel = this.cbTypeRel.getSelectedIndex();

		multiSrc = (String)this.cbSrcMulti.getSelectedItem();
		multiCib = (String)this.cbCibMulti.getSelectedItem();

		roleSrc = this.txtFldSrcRole.getText();
		roleCib = this.txtFldCibRole.getText();

		dtoSource = new ExtremiteDTO( indexClasseSrc, multiSrc, roleSrc, false);
		dtoCible  = new ExtremiteDTO( indexClasseCib, multiCib, roleCib, false);


		this.ctrl.modifierRelation(indexRel, dtoSource, dtoCible, typeRel);
	}

	private void supprimerRelation()
	{
		int indexRel = this.jLstRelation.getAnchorSelectionIndex();

		this.ctrl.supprimerRelation(indexRel);
	}
}