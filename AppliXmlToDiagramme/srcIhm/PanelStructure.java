package AppliXmlToDiagramme.srcIhm;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTree;

public class PanelStructure extends JPanel
{
    private FrameAppli frameMere;

    private JLabel      lblTitre;
    private JPanel      pnlEntete;
    private JTabbedPane tabPaneOnglets;
    private JTextArea   txtAreaZoneXml;
    private JTree       treeArbreXml;

    public PanelStructure(FrameAppli frameMere)
    {
		this.frameMere = frameMere;

        setLayout(new BorderLayout());

        this.lblTitre = new JLabel("Structure (XML)");
        this.lblTitre.setFont(new Font("SansSerif", Font.BOLD, 13));

        pnlEntete = new JPanel(new BorderLayout());
        pnlEntete.setBackground(new Color(238, 238, 238));
        pnlEntete.add(lblTitre, BorderLayout.WEST);

        txtAreaZoneXml = new JTextArea();
        txtAreaZoneXml.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtAreaZoneXml.setBackground(Color.WHITE);
        txtAreaZoneXml.setEditable(false);

        treeArbreXml = new JTree();
        treeArbreXml.setBackground(Color.WHITE);

        tabPaneOnglets = new JTabbedPane();
        tabPaneOnglets.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tabPaneOnglets.addTab("[Arbre XML]", new JScrollPane(treeArbreXml));

        add(pnlEntete, BorderLayout.NORTH);
        add(tabPaneOnglets, BorderLayout.CENTER);
    }

    public JTabbedPane getOnglets()
    {
        return tabPaneOnglets;
    }

    public JTextArea getZoneXml()
    {
        return txtAreaZoneXml;
    }

    public JTree getArbreXml()
    {
        return treeArbreXml;
    }
}