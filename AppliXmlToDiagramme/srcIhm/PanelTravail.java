package AppliXmlToDiagramme.srcIhm;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;

/** Espace central affiché en attendant le chargement d'un diagramme. */
public class PanelTravail extends JPanel implements MouseListener, MouseMotionListener, MouseWheelListener
{
	private final Map<Integer, Rectangle> boitesClasses;
	private final Map<Integer, Rectangle> boutonsAttributs;
	private final Map<Integer, Rectangle> boutonsMethodes;
	private int classeSelectionnee = -1;
	private FrameAppli frameMere;
	private Point decalageSouris;

	private double zoom = 1.0;
	private double pasZoom = 0.1;
	private double zoomMin = 0.3;
	private double zoomMax = 3.0;

	public PanelTravail(FrameAppli frameMere)
	{
		super(new GridBagLayout());
		setBackground(new Color(245, 247, 250));

		this.boitesClasses = new HashMap<>();
		this.boutonsAttributs = new HashMap<>();
		this.boutonsMethodes = new HashMap<>();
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

		addMouseListener(this);
		addMouseMotionListener(this);
		addMouseWheelListener(this);
	}

	public void mousePressed(MouseEvent e)
	{
		if (this.frameMere.getCtrl().getNombreClasses() == 0)
		{
			return;
		}

		double xLogique = e.getX() / this.zoom;
		double yLogique = e.getY() / this.zoom;
		for (int i = 0; i < this.frameMere.getCtrl().getNombreClasses(); i++)
		{
			Rectangle boutonAttributs = this.boutonsAttributs.get(i);
			Rectangle boutonMethodes = this.boutonsMethodes.get(i);
			if (boutonAttributs != null && boutonAttributs.contains(xLogique, yLogique))
			{
				boolean visible = this.frameMere.getCtrl().isAttributsVisible(i);
				this.frameMere.getCtrl().setAttributsVisible(i, !visible);
				repaint();
				return;
			}
			if (boutonMethodes != null && boutonMethodes.contains(xLogique, yLogique))
			{
				boolean visible = this.frameMere.getCtrl().isMethodesVisible(i);
				this.frameMere.getCtrl().setMethodesVisible(i, !visible);
				repaint();
				return;
			}
		}
		this.classeSelectionnee = -1;

		for (int i = this.frameMere.getCtrl().getNombreClasses() - 1; i >= 0; i--)
		{
			Rectangle rect = this.boitesClasses.get(i);
			if (rect != null && rect.contains(xLogique, yLogique))
			{
				this.classeSelectionnee = i;
				this.decalageSouris = new Point((int) Math.round(xLogique - rect.x), (int) Math.round(yLogique - rect.y));
				this.frameMere.afficherProprietes();
				break;
			}
		}

		if (this.classeSelectionnee >= 0)
		{
			this.frameMere.setClasse(this.classeSelectionnee);
		}
		else
		{
			this.decalageSouris = null;
			this.frameMere.cacherProprietes();
		}
		repaint();
	}

	public void mouseReleased(MouseEvent e)
	{
		this.decalageSouris = null;
	}

	public void mouseClicked(MouseEvent e)
	{
	}
	public void mouseEntered(MouseEvent e)
	{
	}
	public void mouseExited(MouseEvent e)
	{
	}

	public void mouseDragged(MouseEvent e)
	{
		if (this.classeSelectionnee < 0 || this.decalageSouris == null)
		{
			return;
		}

		double xLogique = e.getX() / this.zoom;
		double yLogique = e.getY() / this.zoom;
		int x = (int) Math.round(xLogique - this.decalageSouris.x);
		int y = (int) Math.round(yLogique - this.decalageSouris.y);
		this.frameMere.getCtrl().deplacerClasse(this.classeSelectionnee, x, y);
		repaint();
	}

	public void mouseMoved(MouseEvent e)
	{
	}

	public void mouseWheelMoved(MouseWheelEvent e)
	{
		if (this.frameMere.getCtrl().getNombreClasses() == 0 || !e.isControlDown())
		{
			return;
		}

		if (e.getWheelRotation() < 0)
		{
			zoomer();
		}
		else
		{
			dezoomer();
		}
		e.consume();
	}

	public void zoomer()
	{
		setZoom(this.zoom + this.pasZoom);
	}

	public void dezoomer()
	{
		setZoom(this.zoom - this.pasZoom);
	}

	public void setZoom(double nouveauZoom)
	{
		if (nouveauZoom < this.zoomMin)
		{
			nouveauZoom = this.zoomMin;
		}
		else if (nouveauZoom > this.zoomMax)
		{
			nouveauZoom = this.zoomMax;
		}

		this.zoom = Math.round(nouveauZoom * 100.0) / 100.0;
		revalidate();
		repaint();
	}

	public double getZoom()
	{
		return this.zoom;
	}

	public void dessinerUML()
	{
		repaint();
	}

	public void rafraichir()
	{
		this.zoom = 1.0;
		removeAll();
		revalidate();
		repaint();
	}

	protected void paintComponent(Graphics g)
	{
		super.paintComponent(g);

		this.boitesClasses.clear();
		this.boutonsAttributs.clear();
		this.boutonsMethodes.clear();

		if (this.frameMere == null || this.frameMere.getCtrl() == null)
		{
			return;
		}

		int nombreClasses = this.frameMere.getCtrl().getNombreClasses();
		if (nombreClasses == 0)
		{
			return;
		}

		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.scale(this.zoom, this.zoom);

		FontMetrics mesures = g2.getFontMetrics(getFont().deriveFont(Font.PLAIN));
		for (int i = 0; i < nombreClasses; i++)
		{
			String nom = this.frameMere.getCtrl().getNomClasse(i);
			String stereotype = this.frameMere.getCtrl().getStereotypeClasse(i);
			java.util.List<String> attributs = this.frameMere.getCtrl().isAttributsVisible(i) ? this.frameMere.getCtrl().getAttributsClasse(i) : java.util.Collections.<String>emptyList();
			java.util.List<String> methodes = this.frameMere.getCtrl().isMethodesVisible(i) ? this.frameMere.getCtrl().getMethodesClasse(i) : java.util.Collections.<String>emptyList();
			int entete = stereotype.isEmpty() ? 30 : 48;
			int hauteur = entete + 24 + attributs.size() * 22 + methodes.size() * 22;
			int largeur = Math.max(310, mesures.stringWidth(nom) + 100);
			if (!stereotype.isEmpty()) largeur = Math.max(largeur, mesures.stringWidth("«" + stereotype + "»") + 20);
			for (String methode : methodes)
			{
				largeur = Math.max(largeur, mesures.stringWidth(methode) + 20);
			}
			Rectangle rect = new Rectangle(
				this.frameMere.getCtrl().getXClasse(i),
				this.frameMere.getCtrl().getYClasse(i),
				largeur,
				hauteur);
			this.boitesClasses.put(i, rect);
			this.boutonsMethodes.put(i, new Rectangle(rect.x + rect.width - 44, rect.y + 6, 18, 18));
			this.boutonsAttributs.put(i, new Rectangle(rect.x + rect.width - 23, rect.y + 6, 18, 18));
		}

		// Les relations sont dessinées avant les classes pour rester derrière les boîtes.
		g2.setColor(new Color(90, 105, 125));
		g2.setStroke(new BasicStroke(1.5f));

		for (int i = 0; i < this.frameMere.getCtrl().getNombreRelations(); i++)
		{
			int indexSource = this.frameMere.getCtrl().getIndexClasseSourceRelation(i);
			int indexCible = this.frameMere.getCtrl().getIndexClasseCibleRelation(i);
			Rectangle source = this.boitesClasses.get(indexSource);
			Rectangle cible = this.boitesClasses.get(indexCible);

			if (source == null || cible == null)
			{
				continue;
			}

			int x1 = source.x + source.width / 2, y1 = source.y + source.height / 2;
			int x2 = cible.x + cible.width / 2, y2 = cible.y + cible.height / 2;

			g2.drawLine(x1, y1, x2, y2);
			g2.drawString(this.frameMere.getCtrl().getTypeRelation(i), (x1 + x2) / 2, (y1 + y2) / 2 - 4);
		}

		for (int i = 0; i < nombreClasses; i++)
		{
			String nom = this.frameMere.getCtrl().getNomClasse(i);
			String stereotype = this.frameMere.getCtrl().getStereotypeClasse(i);
			Rectangle boite = this.boitesClasses.get(i);
			java.util.List<String> attributs = this.frameMere.getCtrl().isAttributsVisible(i) ? this.frameMere.getCtrl().getAttributsClasse(i) : java.util.Collections.<String>emptyList();
			java.util.List<String> methodes = this.frameMere.getCtrl().isMethodesVisible(i) ? this.frameMere.getCtrl().getMethodesClasse(i) : java.util.Collections.<String>emptyList();

			g2.setColor(Color.WHITE);
			g2.fillRect(boite.x, boite.y, boite.width, boite.height);

			if (i == this.classeSelectionnee)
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

			// Petits contrôles intégrés à chaque classe : A masque/affiche les attributs,
			// M masque/affiche les méthodes.
			Rectangle boutonM = this.boutonsMethodes.get(i);
			Rectangle boutonA = this.boutonsAttributs.get(i);
			g2.setColor(new Color(235, 239, 245));
			g2.fillRect(boutonM.x, boutonM.y, boutonM.width, boutonM.height);
			g2.fillRect(boutonA.x, boutonA.y, boutonA.width, boutonA.height);
			g2.setColor(new Color(75, 90, 110));
			g2.drawRect(boutonM.x, boutonM.y, boutonM.width, boutonM.height);
			g2.drawRect(boutonA.x, boutonA.y, boutonA.width, boutonA.height);
			g2.setFont(getFont().deriveFont(Font.BOLD, 10f));
			g2.drawString(this.frameMere.getCtrl().isMethodesVisible(i) ? "M−" : "M+", boutonM.x + 2, boutonM.y + 13);
			g2.drawString(this.frameMere.getCtrl().isAttributsVisible(i) ? "A−" : "A+", boutonA.x + 2, boutonA.y + 13);

			int y = boite.y + 22;
			if (!stereotype.isEmpty())
			{
				g2.setFont(getFont().deriveFont(Font.PLAIN, 12f));
				FontMetrics fm = g2.getFontMetrics();
				String libelle = "«" + stereotype + "»";
				g2.drawString(libelle, boite.x + (boite.width - fm.stringWidth(libelle)) / 2, y);
				y += 20;
			}

			g2.setFont(getFont().deriveFont(Font.BOLD));
			g2.drawString(nom, boite.x + 10, y);
			g2.setFont(getFont().deriveFont(Font.PLAIN));
			int separateur = boite.y + (stereotype.isEmpty() ? 30 : 48);
			g2.drawLine(boite.x, separateur, boite.x + boite.width, separateur);

			y = boite.y + (stereotype.isEmpty() ? 48 : 66);

			for (String attribut : attributs)
			{
				g2.drawString(attribut, boite.x + 10, y);
				y += 22;
			}

			g2.drawLine(boite.x, y - 15, boite.x + boite.width, y - 15);

			for (String methode : methodes)
			{
				g2.drawString(methode, boite.x + 10, y);
				y += 22;
			}
		}
		g2.dispose();
	}
}
