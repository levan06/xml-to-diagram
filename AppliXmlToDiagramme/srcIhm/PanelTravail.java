package AppliXmlToDiagramme.srcIhm;

import AppliXmlToDiagramme.srcMetier.ClasseUML;
import AppliXmlToDiagramme.srcMetier.Diagramme;
import AppliXmlToDiagramme.srcMetier.Relation;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.*;


/** Espace central affiché en attendant le chargement d'un diagramme. */
public class PanelTravail extends JPanel
{
	private Diagramme diagramme;
	private final Map<ClasseUML, Rectangle> boitesClasses;
	private ClasseUML classeSelectionnee;
	private FrameAppli frameMere;
	private Point decalageSouris;

	public PanelTravail(FrameAppli frameMere)
	{
		super(new GridBagLayout());
		setBackground(new Color(245, 247, 250));

		this.boitesClasses = new HashMap<>();
		this.frameMere     = frameMere;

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

		addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				if (diagramme == null) return;

				Point clic = e.getPoint();
				classeSelectionnee = null;

				// Parcourir à l'envers (de la dernière classe dessinée à la première) pour prioriser celle au premier plan
				List<ClasseUML> classes = diagramme.getClasses();
				for (int i = classes.size() - 1; i >= 0; i--) {
					ClasseUML c = classes.get(i);
					Rectangle rect = boitesClasses.get(c);
					if (rect != null && rect.contains(clic)) {
						classeSelectionnee = c;
						decalageSouris = new Point(clic.x - rect.x, clic.y - rect.y);
						System.out.println("Clic sur la classe : " + c.getNom()
								+ " en (" + clic.x + ", " + clic.y + ")");
						break;
					}
				}

				if (classeSelectionnee != null) { frameMere.setClasse(classeSelectionnee); }

				if (classeSelectionnee == null) decalageSouris = null;
				repaint();
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				decalageSouris = null;
			}
		});

		addMouseMotionListener(new MouseAdapter() {
			@Override
			public void mouseDragged(MouseEvent e) {
				if (classeSelectionnee == null || decalageSouris == null) return;

				int x = e.getX() - decalageSouris.x;
				int y = e.getY() - decalageSouris.y;
				classeSelectionnee.setPosition(x, y);
				repaint();
			}
		});
	}

	public void dessinerUML()
	{
		repaint();
	}

	public void setDiagramme(Diagramme diagramme) {
		this.diagramme = diagramme;
		removeAll();
		revalidate();
		repaint();
	}


	@Override
    protected void paintComponent(Graphics g)
	{
        // Always call super.paintComponent(g) first to clear the background
        super.paintComponent(g);

		boitesClasses.clear();
		
		if (diagramme == null) return;

		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		Map<String, Rectangle> boites = new HashMap<>();
		for (ClasseUML classe : diagramme.getClasses())
		{
			int hauteur = 54 + classe.getAttributs().size() * 22 + classe.getMethodes().size() * 22;
			Rectangle rect = new Rectangle(classe.getX(), classe.getY(), 190, hauteur);
			boites.put(classe.getNom(), rect);
			boitesClasses.put(classe, rect);
		}

		// Les relations sont dessinées avant les classes pour rester derrière les boîtes.
		g2.setColor(new Color(90, 105, 125));
		g2.setStroke(new BasicStroke(1.5f));

		for (Relation relation : diagramme.getRelations())
		{
			Rectangle source = boites.get(relation.getSource());
			Rectangle cible = boites.get(relation.getCible());

			if (source == null || cible == null) continue;

			int x1 = source.x + source.width / 2, y1 = source.y + source.height / 2;
			int x2 = cible.x + cible.width / 2, y2 = cible.y + cible.height / 2;

			g2.drawLine(x1, y1, x2, y2);
			g2.drawString(relation.getType().toString(), (x1 + x2) / 2, (y1 + y2) / 2 - 4);
		}

		for (ClasseUML classe : diagramme.getClasses())
		{
			Rectangle boite = boites.get(classe.getNom());

			g2.setColor(Color.WHITE);
			g2.fillRect(boite.x, boite.y, boite.width, boite.height);

			if (classe == classeSelectionnee)
			{
				g2.setColor(new Color(220, 90, 40));
				g2.setStroke(new BasicStroke(2.5f));
			}
			else
			{
				g2.setColor(new Color(75, 110, 160));
				g2.setStroke(new BasicStroke(1.5f));
			}
			g2.drawRect(boite.x, boite.y, boite.width, boite.height);
			g2.setStroke(new BasicStroke(1.5f));
			
			int y = boite.y + 22;

			g2.setFont(getFont().deriveFont(Font.BOLD));
			g2.drawString(classe.getNom(), boite.x + 10, y);
			g2.setFont(getFont().deriveFont(Font.PLAIN));
			g2.drawLine(boite.x, boite.y + 30, boite.x + boite.width, boite.y + 30);

			y = boite.y + 48;

			for (AppliXmlToDiagramme.srcMetier.Attribut a : classe.getAttributs())
			{
				g2.drawString(a.getVisibilite() + " " + a.getNom() + " : " + a.getType(), boite.x + 10, y); y += 22;
			}

			g2.drawLine(boite.x, y - 15, boite.x + boite.width, y - 15);

			for (AppliXmlToDiagramme.srcMetier.Methode m : classe.getMethodes()) {
				g2.drawString(m.getVisibilite() + " " + m.getNom() + "() : " + m.getRetour(), boite.x + 10, y); y += 22;
			}
		}
		g2.dispose();
		
    }

}
