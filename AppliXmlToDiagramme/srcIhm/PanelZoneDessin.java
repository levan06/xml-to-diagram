import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelZoneDessin extends JPanel
{
	private JPanel zoneDessin;

	public PanelZoneDessin()
	{
		setLayout(new BorderLayout());

		JLabel titre = new JLabel("Zone de generation (UML)");
		titre.setFont(new Font("SansSerif", Font.BOLD, 13));

		JPanel entete = new JPanel(new BorderLayout());
		entete.setBackground(new Color(238, 238, 238));
		entete.add(titre, BorderLayout.WEST);

		zoneDessin = new JPanel();
		zoneDessin.setBackground(Color.WHITE);

		add(entete, BorderLayout.NORTH);
		add(zoneDessin, BorderLayout.CENTER);
	}
}
