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


public class PanelRelation extends JPanel implements ActionListener
{
	private FrameAppli frameMere;
	private ControleurPrincipal ctrl;

	private String[] optionMulti;
	private String[] optionTypeRel;

	private String typeRel;
	private String srcMulti;
	private String cibMulti;
	
	//private JPanel pnlTop;
	private JPanel pnlCentre;
	private JPanel pnlBottom;

	private JPanel pnlTypeRel;
	
	private JPanel pnlSrcClasse;
	private JPanel pnlSrcMulti;
	private JPanel pnlSrcRole;
	
	private JPanel pnlCibClasse;
	private JPanel pnlCibMulti;
	private JPanel pnlCibRole;


	private JButton btnAjouter;
	private JButton btnSupprimer;
	private JButton btnAnnuler;

	private JTextField txtFldSrcRole;
	private JTextField txtFldCibRole;

	private DefaultComboBoxModel<String> cbMdlSrcClasse;
	private DefaultComboBoxModel<String> cbMdlCibClasse;

	private JComboBox<String> cbTypeRel;
 	private JComboBox<String> cbSrcClasse;
	private JComboBox<String> cbSrcMulti;
	private JComboBox<String> cbCibClasse;
	private JComboBox<String> cbCibMulti;


	private String[] tabMulti;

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

		//this.pnlTop       = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlCentre    = new JPanel(new GridLayout( 11, 1 ));
		this.pnlBottom    = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));

		this.pnlTypeRel   = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));

		this.pnlSrcClasse = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlSrcMulti  = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlSrcRole   = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));

		this.pnlCibClasse = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlCibMulti  = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlCibRole   = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));


		

		this.btnAjouter    = new JButton("Ajouter");
		this.btnSupprimer  = new JButton("Supprimer");
		this.btnAnnuler    = new JButton("Annuler");

		this.txtFldSrcRole = new JTextField(10);
		this.txtFldCibRole = new JTextField(10);
		
		this.cbMdlSrcClasse = new DefaultComboBoxModel<>();
		this.cbMdlCibClasse = new DefaultComboBoxModel<>();

		this.cbTypeRel   = new JComboBox<>(this.optionTypeRel);
		this.cbSrcClasse = new JComboBox<>(this.cbMdlSrcClasse);
		this.cbSrcMulti  = new JComboBox<>(optionMulti);

		this.cbCibClasse = new JComboBox<>(this.cbMdlCibClasse);
		this.cbCibMulti  = new JComboBox<>(optionMulti);
		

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



		this.pnlCentre.add(new JLabel("Relation"));

		this.pnlCentre.add(this.pnlTypeRel);
		
		this.pnlCentre.add(new JLabel("Source"));
		this.pnlCentre.add(this.pnlSrcClasse);
		this.pnlCentre.add(this.pnlSrcMulti);
		this.pnlCentre.add(this.pnlSrcRole);

		this.pnlCentre.add(new JLabel("Cible"));
		this.pnlCentre.add(this.pnlCibClasse);
		this.pnlCentre.add(this.pnlCibMulti);
		this.pnlCentre.add(this.pnlCibRole);
		

		this.pnlBottom.add(this.btnAjouter);
		this.pnlBottom.add(this.btnSupprimer);
		this.pnlBottom.add(this.btnAnnuler);


		this.add(this.pnlCentre, BorderLayout.CENTER);
		this.add(this.pnlBottom, BorderLayout.SOUTH );

		/*-------------------------------*/
		/* Activation des composants     */
		/*-------------------------------*/

		this.btnAjouter  .addActionListener(this);
		this.btnSupprimer.addActionListener(this);
		this.btnAnnuler  .addActionListener(this);

		
	}

	@Override
	public void actionPerformed(ActionEvent e)
	{
		if ( e.getSource() == this.btnAjouter )
		{
			this.ajouterRelation();
			this.frameMere.dessinerUML();
		}

		if ( e.getSource() == this.btnAnnuler )
			this.frameMere.cacherRelation();

	}

	private void actualiserListClasse()
	{
		for (int cpt = 0; cpt < this.ctrl.getNombreClasses(); cpt++)
		{
			this.cbMdlSrcClasse.addElement( this.ctrl.getNomClasse(cpt) );
			this.cbMdlCibClasse.addElement( this.ctrl.getNomClasse(cpt) );
		}	
		
	}

	public void afficher()
	{
		this.actualiserListClasse();
		this.setVisible(true);
	}

	public void afficher(int indexSrc, int indexCib)
	{
		this.actualiserListClasse();

		this.cbSrcClasse.setSelectedIndex(indexSrc);
		this.cbCibClasse.setSelectedIndex(indexCib);

		this.setVisible(true);
	}

	public void cacher()
	{
		this.setVisible(false);
		this.txtFldSrcRole.setText("");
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


		this.ctrl.addRelation( srcRelation, cibRelation, typeRel );

	}
}