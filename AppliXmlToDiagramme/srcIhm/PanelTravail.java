package AppliXmlToDiagramme.srcIhm;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;
import java.io.IOException;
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

	private static final Color COULEUR_LIEN = new Color(90, 105, 125);
	private static final Color COULEUR_ETIQUETTE = new Color(55, 65, 80);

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
		this.add(this.pnlcarte);

		this.addMouseListener(this);
		this.addMouseMotionListener(this);
		this.addMouseWheelListener(this);
	}

	@Override
	public void mousePressed(MouseEvent e)
	{
		double xLogique, yLogique;
		Rectangle boutonAttributs, boutonMethodes;
		boolean visible;
		int selectionPrecedente;
		
		// Les petits boutons M/A sont détectés avant les boîtes de classe.
		if (this.frameMere.getCtrl().getNombreClasses() == 0)
		{
			return;
		}

		xLogique = e.getX() / this.zoom;
		yLogique = e.getY() / this.zoom;

		for (int i = 0; i < this.frameMere.getCtrl().getNombreClasses(); i++)
		{
			boutonAttributs = this.boutonsAttributs.get(i);
			boutonMethodes  = this.boutonsMethodes .get(i);

			if (boutonAttributs != null && boutonAttributs.contains(xLogique, yLogique))
			{
				visible = this.frameMere.getCtrl().isAttributsVisible(i);
				
				this.frameMere.getCtrl().setAttributsVisible(i, !visible);
				
				revalidate();
				repaint();
				return;
			}

			if (boutonMethodes != null && boutonMethodes.contains(xLogique, yLogique))
			{
				visible = this.frameMere.getCtrl().isMethodesVisible(i);

				this.frameMere.getCtrl().setMethodesVisible(i, !visible);
				
				revalidate();
				repaint();
				return;
			}
		}

		selectionPrecedente = this.classeSelectionnee;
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
				
				break;
			}
		}

		if ( e.isShiftDown() && selectionPrecedente >= 0 && this.classeSelectionnee >= 0 )
		{
			this.frameMere.afficherRelation( selectionPrecedente, this.classeSelectionnee );
		}
		else if (this.classeSelectionnee >= 0)
		{
			this.frameMere.afficherProprietes();
			this.frameMere.setClasse(this.classeSelectionnee);
		}
		else
		{
			this.decalageSouris = null;
			this.frameMere.cacherProprietes();
			this.frameMere.cacherRelation();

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

	public boolean exporterDiagramme() throws IOException
	{
		if (this.frameMere == null || this.frameMere.getCtrl() == null
			|| this.frameMere.getCtrl().getNombreClasses() == 0)
		{
			return false;
		}

		Dimension tailleReelle = getPreferredSize();
		tailleReelle = new Dimension(
			(int) Math.ceil(tailleReelle.width / this.zoom),
			(int) Math.ceil(tailleReelle.height / this.zoom));
		return this.frameMere.getCtrl().exporter(this.frameMere, this, tailleReelle, this.zoom);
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

		int marge = 90;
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
			? this.frameMere.getCtrl().getAttributsDiagramme(index) : java.util.Collections.<String>emptyList())
		{
			largeur = Math.max(largeur, mesures.stringWidth(attribut) + 20);
		}
		for (String methode : this.frameMere.getCtrl().isMethodesVisible(index)
			? this.frameMere.getCtrl().getMethodesDiagramme(index) : java.util.Collections.<String>emptyList())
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
			? this.frameMere.getCtrl().getAttributsDiagramme(index).size() : 0;
		int nombreMethodes = this.frameMere.getCtrl().isMethodesVisible(index)
			? this.frameMere.getCtrl().getMethodesDiagramme(index).size() : 0;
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
		g2.setColor(COULEUR_LIEN);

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
				String coteLibre = choisirCoteAutoRelation(getCotesOccupes(indexSource, source, i));
				dessinerAutoRelation(g2, source, coteLibre, type, multipliciteSource, multipliciteCible,
					roleSource, roleCible);
			}
			else
			{
				int[] totalParPaire = new int[1];
				int rang = getRangRelationEntreClasses(indexSource, indexCible, i, totalParPaire);
				double decalage = calculerDecalageParallele(rang, totalParPaire[0]);
				dessinerRelation(g2, source, cible, type, multipliciteSource, multipliciteCible,
					roleSource, roleCible, decalage);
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
			java.util.List<String> attributs = this.frameMere.getCtrl().isAttributsVisible(i)
				? this.frameMere.getCtrl().getAttributsDiagramme(i) : java.util.Collections.<String>emptyList();
			java.util.List<String> methodes = this.frameMere.getCtrl().isMethodesVisible(i)
				? this.frameMere.getCtrl().getMethodesDiagramme(i) : java.util.Collections.<String>emptyList();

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
					String attributSansStereotype = this.frameMere.getCtrl()
						.getAttributsClasse(i).get(indexAttribut);
					int largeurAttribut = g2.getFontMetrics().stringWidth(attributSansStereotype);
					g2.drawLine(xAttribut, y + 3, xAttribut + largeurAttribut, y + 3);
				}
				y += 22;
			}

			g2.drawLine(boite.x, y - 15, boite.x + boite.width, y - 15);

			for (int indexMethode = 0; indexMethode < methodes.size(); indexMethode++)
			{
				String methode = methodes.get(indexMethode);
				int xMethode = boite.x + 10;
				g2.drawString(methode, xMethode, y);
				if (this.frameMere.getCtrl().isMethodeStatiqueClasse(i, indexMethode))
				{
					int largeurMethode = g2.getFontMetrics().stringWidth(methode);
					g2.drawLine(xMethode, y + 3, xMethode + largeurMethode, y + 3);
				}
				y += 22;
			}
		}
		g2.dispose();
	}

	private int getRangRelationEntreClasses(int indexA, int indexB, int indexRelationCourante, int[] totalParPaire)
	{
		int rang = 0;
		int total = 0;
		int minAB = Math.min(indexA, indexB);
		int maxAB = Math.max(indexA, indexB);

		for (int r = 0; r < this.frameMere.getCtrl().getNombreRelations(); r++)
		{
			int s = this.frameMere.getCtrl().getIndexClasseSourceRelation(r);
			int c = this.frameMere.getCtrl().getIndexClasseCibleRelation(r);
			if (s == c)
			{
				continue;
			}
			if (Math.min(s, c) == minAB && Math.max(s, c) == maxAB)
			{
				if (r < indexRelationCourante)
				{
					rang++;
				}
				total++;
			}
		}

		totalParPaire[0] = total;
		return rang;
	}

	private double calculerDecalageParallele(int rang, int total)
	{
		if (total <= 1)
		{
			return 0.0;
		}
		double espacement = 36.0;
		double centre = (total - 1) / 2.0;
		return (rang - centre) * espacement;
	}

	private boolean[] getCotesOccupes(int indexClasse, Rectangle boite, int indexRelationCourante)
	{
		boolean[] occupes = new boolean[4]; // {droite, haut, bas, gauche}
		if (this.frameMere == null || this.frameMere.getCtrl() == null)
		{
			return occupes;
		}

		double cx = boite.getCenterX();
		double cy = boite.getCenterY();

		for (int r = 0; r < this.frameMere.getCtrl().getNombreRelations(); r++)
		{
			if (r == indexRelationCourante)
			{
				continue;
			}

			int src = this.frameMere.getCtrl().getIndexClasseSourceRelation(r);
			int dst = this.frameMere.getCtrl().getIndexClasseCibleRelation(r);
			if (src != indexClasse && dst != indexClasse)
			{
				continue;
			}

			if (src == dst)
			{
				occupes[0] = true; // DROITE
				continue;
			}

			int autreIndex = (src == indexClasse) ? dst : src;
			Rectangle autreBoite = this.boitesClasses.get(autreIndex);
			if (autreBoite == null)
			{
				continue;
			}

			Point2D.Double pt = intersectionBoite(boite, autreBoite.getCenterX() - cx, autreBoite.getCenterY() - cy);
			occupes[indexCoteLePlusProche(boite, pt)] = true;
		}

		return occupes;
	}

	private int indexCoteLePlusProche(Rectangle boite, Point2D.Double pt)
	{
		double distDroite = Math.abs(boite.getMaxX() - pt.x);
		double distHaut = Math.abs(pt.y - boite.getMinY());
		double distBas = Math.abs(boite.getMaxY() - pt.y);
		double distGauche = Math.abs(pt.x - boite.getMinX());

		double min = Math.min(Math.min(distDroite, distHaut), Math.min(distBas, distGauche));
		if (min == distDroite) return 0;
		if (min == distHaut) return 1;
		if (min == distBas) return 2;
		return 3;
	}

	private String choisirCoteAutoRelation(boolean[] occupes)
	{
		String[] ordre = {"DROITE", "HAUT", "BAS", "GAUCHE" };
		for (int i = 0; i < ordre.length; i++)
		{
			if (!occupes[i])
			{
				return ordre[i];
			}
		}
		return ordre[0];
	}

	private Stroke creerStrokeRelation(String type)
	{
		if ("IMPLEMENTATION".equals(type))
		{
			return new BasicStroke(
				1.5f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER,
				10.0f, new float[] { 6.0f, 4.0f }, 0.0f);
		}
		return new BasicStroke(1.5f);
	}

	private boolean aFlecheCreuse(String type)
	{
		return "HERITAGE".equals(type) || "IMPLEMENTATION".equals(type);
	}

	private void dessinerAutoRelation(Graphics2D g2, Rectangle boite, String cote, String type,
		String multipliciteSource, String multipliciteCible, String roleSource, String roleCible)
	{
		boolean fleche = aFlecheCreuse(type);
		Stroke ancienStroke = g2.getStroke();
		g2.setStroke(creerStrokeRelation(type));
		g2.setColor(COULEUR_LIEN);

		double retrait = fleche ? 12.0 : 0.0;
		double depassement = 46.0;
		Path2D.Double boucle = new Path2D.Double();
		FontMetrics fm = g2.getFontMetrics();
		int ascent = fm.getAscent();

		switch (cote)
		{
			case "GAUCHE" -> {
				double x = boite.getMinX();
				double y1 = boite.y + boite.height * 0.24;
				double y2 = boite.y + boite.height * 0.76;
				double xExt = x - depassement;

				boucle.moveTo(x, y1);
				boucle.lineTo(xExt, y1);
				boucle.lineTo(xExt, y2);
				boucle.lineTo(x - retrait, y2);
				g2.draw(boucle);

				if (fleche)
				{
					dessinerFlecheCreuse(g2, x, y2, 1.0, 0.0);
				}
				else
				{
					double xMult = x - fm.stringWidth(multipliciteSource != null ? multipliciteSource : "") - 6.0;
					double xRoleSrc = x - fm.stringWidth(roleSource != null ? roleSource : "") - 6.0;
					double xRoleDst = x - fm.stringWidth(roleCible != null ? roleCible : "") - 6.0;
					double xMultDst = x - fm.stringWidth(multipliciteCible != null ? multipliciteCible : "") - 6.0;

					dessinerTexteSimple(g2, multipliciteSource, xMult, y1 - 5.0);
					dessinerTexteSimple(g2, roleSource, xRoleSrc, y1 + ascent + 4.0);
					dessinerTexteSimple(g2, roleCible, xRoleDst, y2 - 5.0);
					dessinerTexteSimple(g2, multipliciteCible, xMultDst, y2 + ascent + 4.0);
				}
			}
			case "HAUT" -> {
				double y = boite.getMinY();
				double x1 = boite.x + boite.width * 0.25;
				double x2 = boite.x + boite.width * 0.75;
				double yExt = y - depassement;

				boucle.moveTo(x1, y);
				boucle.lineTo(x1, yExt);
				boucle.lineTo(x2, yExt);
				boucle.lineTo(x2, y - retrait);
				g2.draw(boucle);

				if (fleche)
				{
					dessinerFlecheCreuse(g2, x2, y, 0.0, 1.0);
				}
				else
				{
					dessinerTexteSimple(g2, multipliciteSource, x1 - fm.stringWidth(multipliciteSource != null ? multipliciteSource : "") - 6.0, y - 6.0);
					dessinerTexteSimple(g2, roleSource, x1 + 6.0, y - 6.0);
					dessinerTexteSimple(g2, roleCible, x2 - fm.stringWidth(roleCible != null ? roleCible : "") - 6.0, y - 6.0);
					dessinerTexteSimple(g2, multipliciteCible, x2 + 6.0, y - 6.0);
				}
			}
			case "BAS" -> {
				double y = boite.getMaxY();
				double x1 = boite.x + boite.width * 0.25;
				double x2 = boite.x + boite.width * 0.75;
				double yExt = y + depassement;

				boucle.moveTo(x1, y);
				boucle.lineTo(x1, yExt);
				boucle.lineTo(x2, yExt);
				boucle.lineTo(x2, y + retrait);
				g2.draw(boucle);

				if (fleche)
				{
					dessinerFlecheCreuse(g2, x2, y, 0.0, -1.0);
				}
				else
				{
					dessinerTexteSimple(g2, multipliciteSource, x1 - fm.stringWidth(multipliciteSource != null ? multipliciteSource : "") - 6.0, y + ascent + 5.0);
					dessinerTexteSimple(g2, roleSource, x1 + 6.0, y + ascent + 5.0);
					dessinerTexteSimple(g2, roleCible, x2 - fm.stringWidth(roleCible != null ? roleCible : "") - 6.0, y + ascent + 5.0);
					dessinerTexteSimple(g2, multipliciteCible, x2 + 6.0, y + ascent + 5.0);
				}
			}
			case "DROITE" -> { // DROITE
				double x = boite.getMaxX();
				double y1 = boite.y + boite.height * 0.24;
				double y2 = boite.y + boite.height * 0.76;
				double xExt = x + depassement;

				boucle.moveTo(x, y1);
				boucle.lineTo(xExt, y1);
				boucle.lineTo(xExt, y2);
				boucle.lineTo(x + retrait, y2);
				g2.draw(boucle);

				if (fleche)
				{
					dessinerFlecheCreuse(g2, x, y2, -1.0, 0.0);
				}
				else
				{
					// Branche haute (source) : multiplicité au-dessus, rôle en dessous
					dessinerTexteSimple(g2, multipliciteSource, x + 6.0, y1 - 5.0);
					dessinerTexteSimple(g2, roleSource, x + 6.0, y1 + ascent + 4.0);

					// Branche basse (cible) : rôle au-dessus, multiplicité en dessous
					dessinerTexteSimple(g2, roleCible, x + 6.0, y2 - 5.0);
					dessinerTexteSimple(g2, multipliciteCible, x + 6.0, y2 + ascent + 4.0);
				}
			}
		}

		g2.setStroke(ancienStroke);
	}

	private void dessinerRelation(Graphics2D g2, Rectangle source, Rectangle cible, String type,
		String multipliciteSource, String multipliciteCible, String roleSource, String roleCible,
		double decalageParallele)
	{
		double dx = cible.getCenterX() - source.getCenterX();
		double dy = cible.getCenterY() - source.getCenterY();
		double longueur = Math.hypot(dx, dy);
		if (longueur == 0.0)
		{
			return;
		}

		double ux = dx / longueur;
		double uy = dy / longueur;

		// On calcule la normale selon un sens fixe (de la plus petite boîte vers la plus grande)
		// pour que A->B et B->A restent parallèles et ne se croisent pas en X.
		boolean inverserNormale = source.getCenterX() > cible.getCenterX()
			|| (source.getCenterX() == cible.getCenterX() && source.getCenterY() > cible.getCenterY());
		double refUx = inverserNormale ? -ux : ux;
		double refUy = inverserNormale ? -uy : uy;
		double nx = -refUy;
		double ny = refUx;

		Point2D.Double debutBase = intersectionBoite(source, ux, uy);
		Point2D.Double pointeBase = intersectionBoite(cible, -ux, -uy);

		Point2D.Double debut = new Point2D.Double(
			debutBase.x + nx * decalageParallele,
			debutBase.y + ny * decalageParallele);
		Point2D.Double pointe = new Point2D.Double(
			pointeBase.x + nx * decalageParallele,
			pointeBase.y + ny * decalageParallele);

		double sdx = pointe.x - debut.x;
		double sdy = pointe.y - debut.y;
		double slongueur = Math.hypot(sdx, sdy);
		double dirX = slongueur > 0.0 ? sdx / slongueur : ux;
		double dirY = slongueur > 0.0 ? sdy / slongueur : uy;

		boolean fleche = aFlecheCreuse(type);
		Stroke ancienStroke = g2.getStroke();
		g2.setStroke(creerStrokeRelation(type));
		g2.setColor(COULEUR_LIEN);

		double finLigneX = fleche ? pointe.x - dirX * 12.0 : pointe.x;
		double finLigneY = fleche ? pointe.y - dirY * 12.0 : pointe.y;
		g2.drawLine((int) Math.round(debut.x), (int) Math.round(debut.y),
			(int) Math.round(finLigneX), (int) Math.round(finLigneY));

		if (fleche)
		{
			dessinerFlecheCreuse(g2, pointe.x, pointe.y, dirX, dirY);
		}
		else
		{
			dessinerEtiquetteExtremite(g2, multipliciteSource, debut, dirX, dirY, false, -16.0, 4);
			dessinerEtiquetteExtremite(g2, multipliciteCible, pointe, dirX, dirY, true, -16.0, 4);
			dessinerEtiquetteExtremite(g2, roleSource, debut, dirX, dirY, false, 16.0, 0);
			dessinerEtiquetteExtremite(g2, roleCible, pointe, dirX, dirY, true, 16.0, 0);
		}

		g2.setStroke(ancienStroke);
	}

	private void dessinerFlecheCreuse(Graphics2D g2, double pointeX, double pointeY, double ux, double uy)
	{
		double longueurFleche = 12.0;
		double demiLargeur = 7.0;
		double baseX = pointeX - ux * longueurFleche;
		double baseY = pointeY - uy * longueurFleche;
		double px = -uy * demiLargeur;
		double py = ux * demiLargeur;

		Path2D.Double triangle = new Path2D.Double();
		triangle.moveTo(pointeX, pointeY);
		triangle.lineTo(baseX + px, baseY + py);
		triangle.lineTo(baseX - px, baseY - py);
		triangle.closePath();

		Color ancienneCouleur = g2.getColor();
		g2.setColor(Color.WHITE);
		g2.fill(triangle);
		g2.setColor(COULEUR_LIEN);
		g2.draw(triangle);
		g2.setColor(ancienneCouleur);
	}

	private void dessinerEtiquetteExtremite(Graphics2D g2, String texte, Point2D.Double extremite,
		double ux, double uy, boolean cible, double decalageLateral, int ajustementX)
	{
		if (texte == null || texte.isEmpty())
		{
			return;
		}

		FontMetrics mesures = g2.getFontMetrics();
		double direction = cible ? -1.0 : 1.0;
		double decalageAxial = Math.max(18.0, mesures.stringWidth(texte) / 2.0 + 5.0);

		double cx = extremite.x + direction * ux * decalageAxial + uy * decalageLateral;
		double cy = extremite.y + direction * uy * decalageAxial - ux * decalageLateral;

		int xTexte = (int) Math.round(cx - mesures.stringWidth(texte) / 2.0) + ajustementX;
		int yTexte = (int) Math.round(cy + (mesures.getAscent() - mesures.getDescent()) / 2.0);

		dessinerTexteSimple(g2, texte, xTexte, yTexte);
	}

	private void dessinerTexteSimple(Graphics2D g2, String texte, double x, double y)
	{
		if (texte == null || texte.isEmpty())
		{
			return;
		}
		Color ancienneCouleur = g2.getColor();
		g2.setColor(COULEUR_ETIQUETTE);
		g2.drawString(texte, (int) Math.round(x), (int) Math.round(y));
		g2.setColor(ancienneCouleur);
	}

	private Point2D.Double intersectionBoite(Rectangle boite, double directionX, double directionY)
	{
		double facteurX = directionX == 0.0 ? Double.POSITIVE_INFINITY : (boite.width / 2.0) / Math.abs(directionX);
		double facteurY = directionY == 0.0 ? Double.POSITIVE_INFINITY : (boite.height / 2.0) / Math.abs(directionY);
		double facteur = Math.min(facteurX, facteurY);

		return new Point2D.Double(boite.getCenterX() + directionX * facteur, boite.getCenterY() + directionY * facteur);
	}
}
