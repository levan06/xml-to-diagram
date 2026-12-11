package AppliXmlToDiagramme.srcIhm;

import AppliXmlToDiagramme.srcControleur.ControleurPrincipal;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.*;


public class PanelRelation extends JPanel
{
	private FrameAppli frameMere;
	private ControleurPrincipal ctrl;
	
	private JPanel pnlTop;
	private JPanel pnlCentre;
	private JPanel pnlBottom;

	private JPanel pnlTypeRel;
	
	private JPanel pnlSrcClasse;
	private JPanel pnlSrcMulti;

	private JPanel pnlCibClasse;
	private JPanel pnlCibMulti;


	private JTextField txtFldSrcRole;
	private JTextField txtFldCibRole;

	private DefaultComboBoxModel<String> cbBoxMdlClasse;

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

		


		String[] optionMulti = { "0", "1", "*" };
		this.tabMulti = new String[2];
		


		/*-------------------------------*/
		/* Création des composants       */
		/*-------------------------------*/

		this.pnlTop       = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlCentre    = new JPanel(new GridLayout( 13, 1 ));
		this.pnlBottom    = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));

		this.pnlTypeRel   = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));

		this.pnlSrcClasse = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlSrcMulti  = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));

		this.pnlCibClasse = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		this.pnlCibMulti  = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));


		
		this.txtFldSrcRole = new JTextField();
		this.txtFldCibRole = new JTextField();
		
		this.cbBoxMdlClasse = new DefaultComboBoxModel<>();

		this.cbSrcClasse = new JComboBox<>(this.cbBoxMdlClasse);
		this.cbSrcMulti  = new JComboBox<>(optionMulti);

		this.cbCibClasse = new JComboBox<>(this.cbBoxMdlClasse);
		this.cbCibMulti  = new JComboBox<>(optionMulti);
		

		/*-------------------------------*/
		/* positionnement des composants */
		/*-------------------------------*/



		/*-------------------------------*/
		/* Activation des composants     */
		/*-------------------------------*/




	}

	private void actualiserListClasse()
	{
		for (int cpt = 0; cpt < this.ctrl.getNombreClasses(); cpt++)
			this.cbBoxMdlClasse.addElement( this.ctrl.getNomClasse(cpt) );
		
	}
}