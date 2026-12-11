package AppliXmlToDiagramme.srcIhm;

import AppliXmlToDiagramme.srcControleur.ControleurPrincipal;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

/** Panneau latéral qui résume les classes, leurs membres et les relations. */
public class PanelStructure extends JPanel
{
	private FrameAppli frameMere;

	private JLabel      lblTitre;
	private JPanel      pnlEntete;
	private JTabbedPane tabPaneOnglets;
	private JTextArea   txtAreaZoneXml;
	private JTree       treeArbreXml;

	/**
	 * @param frameMere La fenêtre principale de l'application, qui sera notifiée des actions du panneau.
	 */
	public PanelStructure(FrameAppli frameMere)
	{
		this.frameMere = frameMere;
		

		/*----------------------------*/
		/* Création des composants    */
		/*----------------------------*/


		this.lblTitre       = new JLabel("Structure du diagramme");
		this.pnlEntete      = new JPanel(new BorderLayout());
		this.treeArbreXml   = new JTree(new DefaultTreeModel(null));
		this.txtAreaZoneXml = new JTextArea();
		this.tabPaneOnglets = new JTabbedPane();
		

		this.setLayout(new BorderLayout());
		this.setPreferredSize(new Dimension(350, 0));
		this.lblTitre.setFont(new Font("SansSerif", Font.BOLD, 13));
		this.txtAreaZoneXml.setFont(new Font("Monospaced", Font.PLAIN, 13));
		this.txtAreaZoneXml.setEditable(false);
		this.tabPaneOnglets.setFont(new Font("SansSerif", Font.PLAIN, 12));
		this.pnlEntete     .setBackground(new Color(238, 238, 238));
		this.treeArbreXml  .setBackground(Color.WHITE);
		this.txtAreaZoneXml.setBackground(Color.WHITE);


		/*-------------------------------*/
		/* positionnement des composants */
		/*-------------------------------*/


		this.pnlEntete.add(this.lblTitre, BorderLayout.WEST);
		this.tabPaneOnglets.addTab("Arbre", new JScrollPane(this.treeArbreXml));
		this.add(this.pnlEntete, BorderLayout.NORTH);
		this.add(this.tabPaneOnglets, BorderLayout.CENTER);





	}

	public void effacerArborescence()
	{
		this.treeArbreXml.setModel(new DefaultTreeModel(null));
	}

	public void afficherDiagramme()
	{
		// Reconstruit l'arbre depuis le contrôleur pour refléter le diagramme chargé.
		ControleurPrincipal   ctrl = this.frameMere.getCtrl();
		DefaultMutableTreeNode racine       = new DefaultMutableTreeNode("Diagramme");
		DefaultMutableTreeNode noeudClasses = new DefaultMutableTreeNode("Classes");

		for (int i = 0; i < ctrl.getNombreClasses(); i++)
		{
			DefaultMutableTreeNode noeudClasse    = new DefaultMutableTreeNode(ctrl.getNomClasse(i));
			DefaultMutableTreeNode noeudAttributs = new DefaultMutableTreeNode("Attributs");
			DefaultMutableTreeNode noeudMethodes  = new DefaultMutableTreeNode("Méthodes");

			for (String attribut : ctrl.getAttributsClasse(i))
			{
				noeudAttributs.add(new DefaultMutableTreeNode(attribut));
			}
			for (String methode : ctrl.getMethodesClasse(i))
			{
				noeudMethodes.add(new DefaultMutableTreeNode(methode));
			}

			noeudClasse.add(noeudAttributs);
			noeudClasse.add(noeudMethodes);
			noeudClasses.add(noeudClasse);
		}
		racine.add(noeudClasses);

		DefaultMutableTreeNode noeudRelations = new DefaultMutableTreeNode("Relations");
		for (int i = 0; i < ctrl.getNombreRelations(); i++)
		{
			String source = ctrl.getNomClasse(ctrl.getIndexClasseSourceRelation(i));
			String cible = ctrl.getNomClasse(ctrl.getIndexClasseCibleRelation(i));
			String type = ctrl.getTypeRelation(i);
			noeudRelations.add(new DefaultMutableTreeNode(source + " -> " + cible + " : " + type));
		}
		racine.add(noeudRelations);

		this.treeArbreXml.setModel(new DefaultTreeModel(racine));
	}
}
