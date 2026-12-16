package AppliXmlToDiagramme.srcService;

import AppliXmlToDiagramme.srcMetier.ClasseUML;
import AppliXmlToDiagramme.srcMetier.Diagramme;
import AppliXmlToDiagramme.srcMetier.Membre;
import AppliXmlToDiagramme.srcMetier.Relation;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/** Calcule et applique automatiquement les coordonnées des classes du diagramme. */
public class ServiceDisposition
{
	private static final int MARGE = 60;
	private static final int ESP_X = 90;        // Espacement horizontal entre deux classes d'une même couche
	private static final int ESP_Y = 90;        // Espacement vertical entre deux couches successives
	private static final int ESP_COMP = 140;    // Espacement entre deux composantes connexes distinctes
	private static final int MAX_LIGNE = 1600;  // Largeur max avant de passer à la ligne suivante
	private static final int HAUTEUR_MIN = 90;

	/** Positionne toutes les classes du diagramme par niveaux en limitant les croisements. */
	public void disposer(Diagramme diagramme)
	{
		List<ClasseUML> classes = diagramme.getClasses();
		if (classes.isEmpty()) return;

		// Construit les listes de voisins à partir des relations entre classes distinctes
		List<List<Integer>> voisins = construireVoisins(classes, diagramme.getRelations());
		boolean[] visitees = new boolean[classes.size()];
		int curX = MARGE, curY = MARGE, hauteurLigne = 0;

		// Chaque classe non visitée démarre une composante connexe indépendante
		for (int i = 0; i < classes.size(); i++)
		{
			if (visitees[i]) continue;

			// Choisit la classe la plus reliée comme point de départ du parcours en largeur
			int racine = i;
			for (int j = i + 1; j < classes.size(); j++)
			{
				if (!visitees[j] && voisins.get(j).size() > voisins.get(racine).size()) racine = j;
			}

			// Découpe la composante en couches puis réordonne pour réduire les croisements
			List<List<Integer>> couches = creerCouches(racine, voisins, visitees);
			ordonnerCouches(couches, voisins);

			// Calcule l'encombrement global du composant (largeur max des couches + hauteurs cumulées)
			int compW = 0, compH = Math.max(0, couches.size() - 1) * ESP_Y;
			for (List<Integer> c : couches)
			{
				compW = Math.max(compW, largeurCouche(c, classes));
				compH += hauteurCouche(c, classes);
			}

			// Retour à la ligne si placer ce composant à droite dépasse la largeur limite
			if (curX > MARGE && curX + compW > MAX_LIGNE)
			{
				curX = MARGE;
				curY += hauteurLigne + ESP_COMP;
				hauteurLigne = 0;
			}

			placerCouches(couches, classes, curX, curY, compW);
			curX += compW + ESP_COMP;
			hauteurLigne = Math.max(hauteurLigne, compH);
		}
	}

	/** Construit un graphe d'adjacence non orienté sans doublons ni boucles sur soi-même. */
	private List<List<Integer>> construireVoisins(List<ClasseUML> classes, List<Relation> relations)
	{
		List<List<Integer>> voisins = new ArrayList<>();
		for (int i = 0; i < classes.size(); i++) voisins.add(new ArrayList<>());
		for (Relation r : relations)
		{
			int s = classes.indexOf(r.getSource().getClasse());
			int c = classes.indexOf(r.getCible().getClasse());
			if (s >= 0 && c >= 0 && s != c)
			{
				if (!voisins.get(s).contains(c)) voisins.get(s).add(c);
				if (!voisins.get(c).contains(s)) voisins.get(c).add(s);
			}
		}
		return voisins;
	}

	/** Organise les classes atteignables depuis la racine en couches successives. */
	private List<List<Integer>> creerCouches(int racine, List<List<Integer>> voisins, boolean[] visitees)
	{
		List<List<Integer>> couches = new ArrayList<>();
		Map<Integer, Integer> niveaux = new HashMap<>();
		Queue<Integer> file = new ArrayDeque<>();
		visitees[racine] = true;
		niveaux.put(racine, 0);
		file.add(racine);

		while (!file.isEmpty())
		{
			int courant = file.remove();
			int niv = niveaux.get(courant);
			while (couches.size() <= niv) couches.add(new ArrayList<>());
			couches.get(niv).add(courant);

			for (int v : voisins.get(courant))
			{
				if (!visitees[v])
				{
					visitees[v] = true;
					niveaux.put(v, niv + 1);
					file.add(v);
				}
			}
		}
		return couches;
	}

	/** Effectue 3 allers-retours entre couches adjacentes pour rapprocher les classes liées. */
	private void ordonnerCouches(List<List<Integer>> couches, List<List<Integer>> voisins)
	{
		for (int passe = 0; passe < 3; passe++)
		{
			for (int i = 1; i < couches.size(); i++)
			{
				trierSelon(couches.get(i), couches.get(i - 1), voisins);
			}
			for (int i = couches.size() - 2; i >= 0; i--)
			{
				trierSelon(couches.get(i), couches.get(i + 1), voisins);
			}
		}
	}

	/** Trie une couche selon le barycentre (moyenne des indices) de ses voisins dans la couche de référence. */
	private void trierSelon(List<Integer> couche, List<Integer> ref, List<List<Integer>> voisins)
	{
		Map<Integer, Integer> posRef = new HashMap<>();
		for (int i = 0; i < ref.size(); i++) posRef.put(ref.get(i), i);
		Map<Integer, Integer> posInit = new HashMap<>();
		for (int i = 0; i < couche.size(); i++) posInit.put(couche.get(i), i);

		couche.sort(Comparator.comparingDouble(id ->
		{
			int somme = 0, nb = 0;
			for (int v : voisins.get(id))
			{
				Integer p = posRef.get(v);
				if (p != null) { somme += p; nb++; }
			}
			// Conserve l'indice initial si la classe n'a aucun voisin dans la couche de référence
			return nb == 0 ? posInit.get(id) : (double) somme / nb;
		}));
	}

	/** Centre horizontalement chaque couche dans le composant et affecte les coordonnées (x, y). */
	private void placerCouches(List<List<Integer>> couches, List<ClasseUML> classes, int x0, int y0, int totalW)
	{
		int y = y0;
		for (List<Integer> c : couches)
		{
			int wCouche = largeurCouche(c, classes), hCouche = hauteurCouche(c, classes);
			int x = x0 + (totalW - wCouche) / 2;
			for (int id : c)
			{
				ClasseUML cl = classes.get(id);
				int w = largeurClasse(cl), h = hauteurClasse(cl);
				// Centre verticalement chaque boîte dans la hauteur de sa couche
				cl.setPosition(x, y + (hCouche - h) / 2);
				x += w + ESP_X;
			}
			y += hCouche + ESP_Y;
		}
	}

	/** Calcule la largeur totale d'une couche (somme des boîtes + espacements horizontaux). */
	private int largeurCouche(List<Integer> couche, List<ClasseUML> classes)
	{
		int w = Math.max(0, couche.size() - 1) * ESP_X;
		for (int id : couche) w += largeurClasse(classes.get(id));
		return w;
	}

	/** Retourne la hauteur de la classe la plus haute de la couche. */
	private int hauteurCouche(List<Integer> couche, List<ClasseUML> classes)
	{
		int h = 0;
		for (int id : couche) h = Math.max(h, hauteurClasse(classes.get(id)));
		return h;
	}

	/** Estime la largeur d'une boîte de classe selon son nom, son stéréotype et ses membres visibles. */
	private int largeurClasse(ClasseUML cl)
	{
		int l = Math.max(310, cl.getNom().length() * 10 + 100);
		if (cl.getStereotype() != null)
		{
			l = Math.max(l, ("«" + cl.getStereotype().getLibelle() + "»").length() * 10 + 20);
		}
		if (cl.isAttributsVisible())
		{
			for (String attribut : formaterMembresPourDiagramme(cl.getAttributs()))
			{
				l = Math.max(l, attribut.length() * 10 + 20);
			}
		}
		if (cl.isMethodesVisible())
		{
			for (String methode : formaterMembresPourDiagramme(cl.getMethodes()))
			{
				l = Math.max(l, methode.length() * 10 + 20);
			}
		}
		return l;
	}

	/** Estime la hauteur d'une boîte de classe en fonction de l'en-tête et du nombre de membres visibles. */
	private int hauteurClasse(ClasseUML cl)
	{
		int nbA = cl.isAttributsVisible() ? cl.getAttributs().size() : 0;
		int nbM = cl.isMethodesVisible() ? cl.getMethodes().size() : 0;
		int entete = cl.getStereotype() == null ? 30 : 48;
		return Math.max(HAUTEUR_MIN, entete + 24 + (nbA + nbM) * 22);
	}

	/** Formate les libellés des membres visibles, stéréotypes compris. */
	public static List<String> formaterMembresPourDiagramme(List<? extends Membre> membres)
	{
		List<String> lignes = new ArrayList<>();
		for (Membre membre : membres)
		{
			if (!membre.isAffiche()) continue;
			StringBuilder ligne = new StringBuilder(membre.toString());
			if (!membre.getStereotypes().isEmpty())
			{
				ligne.append(" «");
				for (int i = 0; i < membre.getStereotypes().size(); i++)
				{
					if (i > 0) ligne.append(", ");
					ligne.append(membre.getStereotypes().get(i));
				}
				ligne.append('»');
			}
			lignes.add(ligne.toString());
		}
		return lignes;
	}
}