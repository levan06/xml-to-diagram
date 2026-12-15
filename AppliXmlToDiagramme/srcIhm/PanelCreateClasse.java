package AppliXmlToDiagramme.srcIhm;

import AppliXmlToDiagramme.srcControleur.ControleurPrincipal;
import java.awt.GridLayout;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;


public class PanelCreateClasse extends JPanel
{
    private final JTextField choixNom;
    private final JTextField choixStereotype;

    public PanelCreateClasse(ControleurPrincipal ctrl)
    {
        super(new GridLayout(2, 2, 8, 8));
        this.choixNom = new JTextField(10);
        this.choixStereotype = new JTextField(10);

        this.add(new JLabel("Nom de la Classe :"));
        this.add(this.choixNom);
        this.add(new JLabel("Stréréotype de la Classe :"));
        this.add(this.choixStereotype);
    }

    public String getNomClasse()
    {
        return this.choixNom.getText();
    }

    public String getStereotypeClasse()
    {
        return this.choixStereotype.getText();
    }
}