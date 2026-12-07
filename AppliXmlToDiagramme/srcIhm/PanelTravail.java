package AppliXmlToDiagramme.srcIhm;

import javax.swing.*;
import java.awt.*;

/** Espace central affiché en attendant le chargement d'un diagramme. */
public class PanelTravail extends JPanel
{
	public PanelTravail()
	{
		super(new GridBagLayout());
		setBackground(new Color(245, 247, 250));

		JPanel carte = new JPanel();
		carte.setLayout(new BoxLayout(carte, BoxLayout.Y_AXIS));
		carte.setBackground(Color.WHITE);
		carte.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(220, 226, 234)),
			BorderFactory.createEmptyBorder(28, 36, 28, 36)));

		JLabel titre = new JLabel("Votre diagramme UML");
		titre.setFont(new Font("SansSerif", Font.BOLD, 22));
		titre.setForeground(new Color(37, 52, 72));

		JLabel aide = new JLabel("Ouvrez un fichier XML pour commencer.");
		aide.setForeground(new Color(105, 117, 132));
		aide.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

		carte.add(titre);
		carte.add(aide);
		add(carte);
	}
}
