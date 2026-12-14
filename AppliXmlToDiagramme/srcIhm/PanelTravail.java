package AppliXmlToDiagramme.srcIhm;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

/** Espace central affiché en attendant le chargement d'un diagramme. */
/** Zone centrale qui affiche le diagramme et gère sélection, déplacement et zoom. */
public class PanelTravail extends JPanel implements MouseListener, MouseMotionListener, MouseWheelListener
{
	private final Map<Integer, Rectangle> boitesClasses;
	private final Map<Integer, Rectangle> boutonsAttributs;
	private final Map<Integer, Rectangle> boutonsMethodes;
	private JPanel pnlcarte;
	private JLabel lblTitre;
	private JLabel lblAide;
	private int classeSelectionnee = -1;
	private FrameAppli frameMere;
	private Point decalageSouris;

	private boolean glisserVue = false;
	private Point pointEcranDebut;
	private int scrollXDebut;
	private int scrollYDebut;

	private double zoom = 1.0;
	private double pasZoom = 0.1;
	private double zoomMin = 0.3;
	private double zoomMax = 3.0;

	/**
	 * @param frameMere La fenêtre principale de l'application, qui sera notifiée des actions du panneau.
	 */
	public PanelTravail(FrameAppli frameMere)
	{
		super(new GridBagLayout());
		setBackground(new Color(245, 247, 250));

		this.boitesClasses = new HashMap<>();
		this.boutonsAttributs = new HashMap<>();
		this.boutonsMethodes = new HashMap<>();
		this.frameMere     = frameMere;

		this.pnlcarte = new JPanel();
		this.pnlcarte.setLayout(new BoxLayout(this.pnlcarte, BoxLayout.Y_AXIS));
		this.pnlcarte.setBackground(Color.WHITE);
		this.pnlcarte.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(220, 226, 234)),
			BorderFactory.createEmptyBorder(28, 36, 28, 36)));

		this.lblTitre = new JLabel("Votre diagramme UML");
		this.lblTitre.setFont(new Font("SansSerif", Font.BOLD, 22));
		this.lblTitre.setForeground(new Color(37, 52, 72));

		this.lblAide = new JLabel("Ouvrez un fichier XML pour commencer.");
		this.lblAide.setForeground(new Color(105, 117, 132));
		this.lblAide.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

		this.pnlcarte.add(this.lblTitre);
		this.pnlcarte.add(this.lblAide);
		add(this.pnlcarte);

		addMouseListener(this);
		addMouseMotionListener(this);
		addMouseWheelListener(this);
	}

	public void mousePressed(MouseEvent e)
	{
		// Les petits boutons M/A sont détectés avant les boîtes de classe.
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
				revalidate();
				repaint();
				return;
			}
			if (boutonMethodes != null && boutonMethodes.contains(xLogique, yLogique))
			{
				boolean visible = this.frameMere.getCtrl().isMethodesVisible(i);
				this.frameMere.getCtrl().setMethodesVisible(i, !visible);
				revalidate();
				repaint();
				return;
			}
		}

		this.classeSelectionnee = -1;
		this.glisserVue = false;

		for (int i = this.frameMere.getCtrl().getNombreClasses() - 1; i >= 0; i--)
		{
			Rectangle rect = this.boitesClasses.get(i);
			if (rect != null && rect.contains(xLogique, yLogique))
			{
				this.classeSelectionnee = i;
				this.decalageSouris = new Point(
					(int) Math.round(xLogique - rect.x),
					(int) Math.round(yLogique - rect.y));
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

			JScrollPane sp = this.frameMere.getScrollPane();
			if (sp != null)
			{
				this.glisserVue = true;
				this.pointEcranDebut = e.getLocationOnScreen();
				this.scrollXDebut = sp.getHorizontalScrollBar().getValue();
				this.scrollYDebut = sp.getVerticalScrollBar().getValue();
				this.setCursor(Cursor.getPredefinedCursor(Cursor.MOVE_CURSOR));
			}
		}
		repaint();
	}

	public void mouseReleased(MouseEvent e)
	{
		this.decalageSouris = null;
		this.glisserVue = false;
		this.pointEcranDebut = null;
		this.setCursor(Cursor.getDefaultCursor());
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
		if (this.classeSelectionnee >= 0 && this.decalageSouris != null)
			{
				double xLogique = e.getX() / this.zoom;
				double yLogique = e.getY() / this.zoom;
				int x = (int) Math.round(xLogique - this.decalageSouris.x);
				int y = (int) Math.round(yLogique - this.decalageSouris.y);
				this.frameMere.getCtrl().deplacerClasse(this.classeSelectionnee, x, y);
				revalidate();
				repaint();
				return;
			}

		if (this.glisserVue && this.pointEcranDebut != null)
		{
			JScrollPane sp = this.frameMere.getScrollPane();
			if (sp != null)
			{
				Point pointCourant = e.getLocationOnScreen();
				int deltaX = pointCourant.x - this.pointEcranDebut.x;
				int deltaY = pointCourant.y - this.pointEcranDebut.y;

				JScrollBar hBar = sp.getHorizontalScrollBar();
				JScrollBar vBar = sp.getVerticalScrollBar();
				hBar.setValue(this.scrollXDebut - deltaX);
				vBar.setValue(this.scrollYDebut - deltaY);
			}
		}
	}

	public void mouseMoved(MouseEvent e)
	{
	}

	public void mouseWheelMoved(MouseWheelEvent e)
	{
		// Le zoom par molette est activé avec Ctrl pour ne pas gêner le défilement normal.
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

	/**
	 * Définit le facteur de zoom et ajuste la taille préférée du panneau.
	 * @param nouveauZoom le nouveau facteur de zoom à appliquer.
	 */
	public void setZoom(double nouveauZoom)
	{
		// Garde un facteur de zoom compris entre les bornes prévues pour l'interface.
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

	public Dimension getPreferredSize()
	{
		// La surface s'agrandit selon les positions des classes pour permettre le défilement.
		Dimension preferredSize = super.getPreferredSize();
		if (this.frameMere == null || this.frameMere.getCtrl() == null
			|| this.frameMere.getCtrl().getNombreClasses() == 0)
		{
			return preferredSize;
		}

		FontMetrics mesures = getFontMetrics(getFont().deriveFont(Font.PLAIN));
		int largeur = 0;
		int hauteur = 0;
		for (int i = 0; i < this.frameMere.getCtrl().getNombreClasses(); i++)
		{
			largeur = Math.max(largeur, this.frameMere.getCtrl().getXClasse(i) + largeurClasse(i, mesures));
			hauteur = Math.max(hauteur, this.frameMere.getCtrl().getYClasse(i) + hauteurClasse(i));
		}

		int marge = 40;
		return new Dimension(
			(int) Math.ceil((largeur + marge) * this.zoom),
			(int) Math.ceil((hauteur + marge) * this.zoom));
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

	/**
	 * Calcule la largeur d'une classe selon son contenu.
	 * @param index l'index de la classe dans le modèle.
	 * @param mesures les mesures de police à utiliser.
	 * @return la largeur de la classe.
	 */
	private int largeurClasse(int index, FontMetrics mesures)
	{
		// La largeur suit le contenu visible, avec une largeur minimale pour rester lisible.
		String nom = this.frameMere.getCtrl().getNomClasse(index);
		String stereotype = this.frameMere.getCtrl().getStereotypeClasse(index);
		int largeur = Math.max(310, mesures.stringWidth(nom) + 100);
		if (!stereotype.isEmpty())
		{
			largeur = Math.max(largeur, mesures.stringWidth("«" + stereotype + "»") + 20);
		}
		for (String attribut : this.frameMere.getCtrl().isAttributsVisible(index)
			? this.frameMere.getCtrl().getAttributsClasse(index) : java.util.Collections.<String>emptyList())
		{
			largeur = Math.max(largeur, mesures.stringWidth(attribut) + 20);
		}
		for (String methode : this.frameMere.getCtrl().isMethodesVisible(index)
			? this.frameMere.getCtrl().getMethodesClasse(index) : java.util.Collections.<String>emptyList())
		{
			largeur = Math.max(largeur, mesures.stringWidth(methode) + 20);
		}
		return largeur;
	}

	/**
	 * Calcule la hauteur d'une classe selon son contenu.
	 * @param index l'index de la classe dans le modèle.
	 * @return la hauteur de la classe.
	 */
	private int hauteurClasse(int index)
	{
		String stereotype = this.frameMere.getCtrl().getStereotypeClasse(index);
		int nombreAttributs = this.frameMere.getCtrl().isAttributsVisible(index)
			? this.frameMere.getCtrl().getAttributsClasse(index).size() : 0;
		int nombreMethodes = this.frameMere.getCtrl().isMethodesVisible(index)
			? this.frameMere.getCtrl().getMethodesClasse(index).size() : 0;
		return (stereotype.isEmpty() ? 30 : 48) + 24 + nombreAttributs * 22 + nombreMethodes * 22;
	}

	protected void paintComponent(Graphics g)
	{
		// Les relations sont peintes d'abord ; les classes passent ensuite au premier plan.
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
			Rectangle rect = new Rectangle(
				this.frameMere.getCtrl().getXClasse(i),
				this.frameMere.getCtrl().getYClasse(i),
				largeurClasse(i, mesures),
				hauteurClasse(i));
			this.boitesClasses.put(i, rect);
			this.boutonsMethodes.put(i, new Rectangle(rect.x + rect.width - 44, rect.y + 6, 18, 18));
			this.boutonsAttributs.put(i, new Rectangle(rect.x + rect.width - 23, rect.y + 6, 18, 18));
		}

		// Les relations sont dessinées avant les classes pour rester derrière les boîtes.
		g2.setColor(new Color(90, 105, 125));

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

			String type = this.frameMere.getCtrl().getTypeRelation(i);
			String multipliciteSource = this.frameMere.getCtrl().getMultipliciteSourceRelation(i);
			String multipliciteCible = this.frameMere.getCtrl().getMultipliciteCibleRelation(i);
			String roleSource = this.frameMere.getCtrl().getRoleSourceRelation(i);
			String roleCible = this.frameMere.getCtrl().getRoleCibleRelation(i);
			if (indexSource == indexCible)
			{
				dessinerAutoRelation(g2, source, type, multipliciteSource, multipliciteCible,
					roleSource, roleCible);
			}
			else
			{
				dessinerRelation(g2, source, cible, type, multipliciteSource, multipliciteCible,
					roleSource, roleCible);
			}
		}

		boolean selectionValide = this.classeSelectionnee >= 0 && this.classeSelectionnee < nombreClasses;
		for (int ordre = 0; ordre < nombreClasses; ordre++)
		{
			int i = ordre;
			if (selectionValide)
			{
				if (ordre == nombreClasses - 1)
					i = this.classeSelectionnee;

				else if (ordre >= this.classeSelectionnee)
					i = ordre + 1;
			}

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

			for (int indexAttribut = 0; indexAttribut < attributs.size(); indexAttribut++)
			{
				String attribut = attributs.get(indexAttribut);
				int xAttribut = boite.x + 10;
				g2.drawString(attribut, boite.x + 10, y);
				if (this.frameMere.getCtrl().isAttributStatiqueClasse(i, indexAttribut))
				{
					int largeurAttribut = g2.getFontMetrics().stringWidth(attribut);
					g2.drawLine(xAttribut, y + 3, xAttribut + largeurAttribut, y + 3);
				}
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

	/**
	 * Dessine une relation UML entre deux classes.
	 * @param g2 le contexte graphique pour dessiner.
	 * @param source la boîte de la classe source.
	 * @param cible la boîte de la classe cible.
	 * @param type le type de relation (HERITAGE, IMPLEMENTATION, etc.).
	 * @param multipliciteSource la multiplicité côté source.
	 * @param multipliciteCible la multiplicité côté cible.
	 */
	private void dessinerAutoRelation(Graphics2D g2, Rectangle boite, String type,
		String multipliciteSource, String multipliciteCible, String roleSource, String roleCible)
	{
		boolean fleche = "HERITAGE".equals(type) || "IMPLEMENTATION".equals(type);
		boolean pointille = "IMPLEMENTATION".equals(type);
		g2.setStroke(pointille
			? new BasicStroke(1.5f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10.0f, new float[] {6.0f, 4.0f}, 0.0f)
			: new BasicStroke(1.5f));

		double x = boite.getMaxX();
		double ySource = boite.y + boite.height * 0.3;
		double yCible = boite.y + boite.height * 0.7;
		double xExterieur = x + 36.0;
		double baseFleche = fleche ? 12.0 : 0.0;
		Path2D.Double boucle = new Path2D.Double();
		boucle.moveTo(x, ySource);
		boucle.lineTo(xExterieur, ySource);
		boucle.lineTo(xExterieur, yCible);
		boucle.lineTo(x + baseFleche, yCible);
		g2.draw(boucle);

		if (fleche)
		{
			Path2D.Double triangle = new Path2D.Double();
			triangle.moveTo(x, yCible);
			triangle.lineTo(x + baseFleche, yCible - 7.0);
			triangle.lineTo(x + baseFleche, yCible + 7.0);
			triangle.closePath();
			g2.setColor(Color.WHITE);
			g2.fill(triangle);
			g2.setColor(new Color(90, 105, 125));
			g2.draw(triangle);
		}
		else
		{
			dessinerMultipliciteAutoRelation(g2, multipliciteSource, x + 4.0, ySource - 4.0);
			dessinerMultipliciteAutoRelation(g2, multipliciteCible, x + 4.0,
				yCible + g2.getFontMetrics().getAscent() + 4.0);
			dessinerMultipliciteAutoRelation(g2, roleSource, x + 4.0,
				ySource + g2.getFontMetrics().getAscent() + 3.0);
			dessinerMultipliciteAutoRelation(g2, roleCible, x + 4.0, yCible - 5.0);
		}
	}

	private void dessinerMultipliciteAutoRelation(Graphics2D g2, String multiplicite, double x, double y)
	{
		if (multiplicite == null || multiplicite.isEmpty())
		{
			return;
		}

		Color ancienneCouleur = g2.getColor();
		g2.setColor(new Color(55, 65, 80));
		g2.drawString(multiplicite, (int) Math.round(x), (int) Math.round(y));
		g2.setColor(ancienneCouleur);
	}

	private void dessinerRelation(Graphics2D g2, Rectangle source, Rectangle cible, String type,
		                          String multipliciteSource, String multipliciteCible,
		                          String roleSource, String roleCible)
	{
		// Le type UML détermine la présence d'une flèche et le style plein ou pointillé.
		double dx = cible.getCenterX() - source.getCenterX();
		double dy = cible.getCenterY() - source.getCenterY();
		if (dx == 0.0 && dy == 0.0)
		{
			return;
		}

		Point2D.Double debut = intersectionBoite(source, dx, dy);
		Point2D.Double pointe = intersectionBoite(cible, -dx, -dy);
		boolean fleche = "HERITAGE".equals(type) || "IMPLEMENTATION".equals(type);
		boolean pointille = "IMPLEMENTATION".equals(type);
		g2.setStroke(pointille
			? new BasicStroke(1.5f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10.0f, new float[] {6.0f, 4.0f}, 0.0f)
			: new BasicStroke(1.5f));

		if (!fleche)
		{
			g2.drawLine((int) Math.round(debut.x), (int) Math.round(debut.y),
				(int) Math.round(pointe.x), (int) Math.round(pointe.y));
			dessinerMultiplicite(g2, multipliciteSource, debut, dx, dy, false);
			dessinerMultiplicite(g2, multipliciteCible, pointe, dx, dy, true);
			dessinerRole(g2, roleSource, debut, dx, dy, false);
			dessinerRole(g2, roleCible, pointe, dx, dy, true);
			return;
		}

		double longueur = Math.hypot(dx, dy);
		double ux = dx / longueur;
		double uy = dy / longueur;
		double longueurFleche = 12.0;
		double demiLargeur = 7.0;
		double baseX = pointe.x - ux * longueurFleche;
		double baseY = pointe.y - uy * longueurFleche;
		double perpendiculaireX = -uy * demiLargeur;
		double perpendiculaireY = ux * demiLargeur;
		double gaucheX = baseX + perpendiculaireX;
		double gaucheY = baseY + perpendiculaireY;
		double droiteX = baseX - perpendiculaireX;
		double droiteY = baseY - perpendiculaireY;

		g2.drawLine((int) Math.round(debut.x), (int) Math.round(debut.y),
			(int) Math.round(baseX), (int) Math.round(baseY));

		Path2D.Double triangle = new Path2D.Double();
		triangle.moveTo(pointe.x, pointe.y);
		triangle.lineTo(gaucheX, gaucheY);
		triangle.lineTo(droiteX, droiteY);
		triangle.closePath();
		g2.setColor(Color.WHITE);
		g2.fill(triangle);
		g2.setColor(new Color(90, 105, 125));
		g2.draw(triangle);
	}

	/**
	 * Dessine la multiplicité d'une relation UML.
	 * @param g2 le contexte graphique pour dessiner.
	 * @param multiplicite la chaîne de caractères représentant la multiplicité.
	 * @param extremite le point d'extrémité de la relation.
	 * @param dx la composante horizontale de la direction.
	 * @param dy la composante verticale de la direction.
	 * @param cible un indicateur pour déterminer le côté cible.
	 */
	private void dessinerRole(Graphics2D g2, String role, Point2D.Double extremite,
		double dx, double dy, boolean cible)
	{
		if (role == null || role.isEmpty())
		{
			return;
		}

		double longueur = Math.hypot(dx, dy);
		if (longueur == 0.0)
		{
			return;
		}

		Color ancienneCouleur = g2.getColor();
		double direction = cible ? -1.0 : 1.0;
		double decalage = Math.max(18.0, g2.getFontMetrics().stringWidth(role) / 2.0 + 5.0);
		double x = extremite.x + direction * dx / longueur * decalage + dy / longueur * 16.0;
		double y = extremite.y + direction * dy / longueur * decalage - dx / longueur * 16.0;
		FontMetrics mesures = g2.getFontMetrics();
		int largeur = mesures.stringWidth(role);
		int baseline = (int) Math.round(y + (mesures.getAscent() - mesures.getDescent()) / 2.0);
		int xTexte = (int) Math.round(x - largeur / 2.0);

		g2.setColor(new Color(55, 65, 80));
		g2.drawString(role, xTexte, baseline);
		g2.setColor(ancienneCouleur);
	}

	private void dessinerMultiplicite(Graphics2D g2, String multiplicite, Point2D.Double extremite,
									  double dx, double dy, boolean cible)
	{
		if (multiplicite == null || multiplicite.isEmpty())
		{
			return;
		}

		double longueur = Math.hypot(dx, dy);
		if (longueur == 0.0)
		{
			return;
		}

		Color ancienneCouleur = g2.getColor();
		double direction = cible ? -1.0 : 1.0;
		double decalage = Math.max(18.0, g2.getFontMetrics().stringWidth(multiplicite) / 2.0 + 5.0);
		double decalageCote = 16.0;
		double x = extremite.x + direction * dx / longueur * decalage - dy / longueur * decalageCote;
		double y = extremite.y + direction * dy / longueur * decalage + dx / longueur * decalageCote;
		FontMetrics mesures = g2.getFontMetrics();
		int largeur = mesures.stringWidth(multiplicite);
		int baseline = (int) Math.round(y + (mesures.getAscent() - mesures.getDescent()) / 2.0);
		int xTexte = (int) Math.round(x - largeur / 2.0) + 4;

		g2.setColor(new Color(55, 65, 80));
		g2.drawString(multiplicite, xTexte, baseline);
		g2.setColor(ancienneCouleur);
	}

	/**
	 * Calcule le point d'intersection d'une ligne avec les bords d'une boîte.
	 * @param boite la boîte de référence.
	 * @param directionX la composante horizontale de la direction.
	 * @param directionY la composante verticale de la direction.
	 * @return le point d'intersection.
	 */
	private Point2D.Double intersectionBoite(Rectangle boite, double directionX, double directionY)
	{
		double facteurX = directionX == 0.0 ? Double.POSITIVE_INFINITY
			: (boite.width / 2.0) / Math.abs(directionX);
		double facteurY = directionY == 0.0 ? Double.POSITIVE_INFINITY
			: (boite.height / 2.0) / Math.abs(directionY);
		double facteur = Math.min(facteurX, facteurY);
		return new Point2D.Double(
			boite.getCenterX() + directionX * facteur,
			boite.getCenterY() + directionY * facteur);
	}
}
