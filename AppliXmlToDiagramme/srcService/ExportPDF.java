package AppliXmlToDiagramme.srcService;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Locale;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.image.LosslessFactory;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

/** Export PDF du diagramme. */
public class ExportPDF
{
	private static final float MARGE = 36.0f;
	private static final double PIXELS_PAR_POINT = 300.0 / 72.0;

	public static boolean exporter(Component parent, Component composant,
		Dimension tailleReelle, double zoom) throws IOException
	{
		JFileChooser selecteur = new JFileChooser();
		selecteur.setDialogTitle("Enregistrer le diagramme en PDF");
		selecteur.setFileFilter(new FileNameExtensionFilter("Fichiers PDF (*.pdf)", "pdf"));
		selecteur.setSelectedFile(new File("diagramme.pdf"));
		if (selecteur.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION)
		{
			return false;
		}

		File fichier = selecteur.getSelectedFile();
		if (!fichier.getName().toLowerCase(Locale.ROOT).endsWith(".pdf"))
		{
			fichier = new File(fichier.getAbsolutePath() + ".pdf");
		}

		if (fichier.exists()
			&& JOptionPane.showConfirmDialog(parent,
				"Le fichier existe déjà. Voulez-vous le remplacer ?",
				"Confirmer l'écrasement",
				JOptionPane.YES_NO_OPTION,
				JOptionPane.WARNING_MESSAGE) != JOptionPane.YES_OPTION)
		{
			return false;
		}

		genererPdf(fichier, composant, tailleReelle, zoom);
		return true;
	}

	static void genererPdf(File fichier, Component composant,
		Dimension tailleReelle, double zoom) throws IOException
	{
		boolean paysage = tailleReelle.width > tailleReelle.height;
		PDRectangle formatA4 = PDRectangle.A4;
		PDRectangle formatPage = paysage
			? new PDRectangle(formatA4.getHeight(), formatA4.getWidth())
			: formatA4;
		float largeurZone = formatPage.getWidth() - 2 * MARGE;
		float hauteurZone = formatPage.getHeight() - 2 * MARGE;
		double echelle = Math.min(
			largeurZone / Math.max(1.0, tailleReelle.width),
			hauteurZone / Math.max(1.0, tailleReelle.height));
		echelle = Math.min(echelle, 1.0);

		int largeurImage = (int) Math.ceil(largeurZone * PIXELS_PAR_POINT);
		int hauteurImage = (int) Math.ceil(hauteurZone * PIXELS_PAR_POINT);
		BufferedImage image = new BufferedImage(largeurImage, hauteurImage, BufferedImage.TYPE_INT_RGB);
		Graphics2D g2 = image.createGraphics();
		try
		{
			g2.setColor(Color.WHITE);
			g2.fillRect(0, 0, largeurImage, hauteurImage);
			g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
			g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
			g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
			g2.translate(
				(largeurImage - tailleReelle.width * echelle * PIXELS_PAR_POINT) / 2.0,
				(hauteurImage - tailleReelle.height * echelle * PIXELS_PAR_POINT) / 2.0);
			g2.scale(echelle * PIXELS_PAR_POINT / zoom, echelle * PIXELS_PAR_POINT / zoom);
			composant.printAll(g2);
		}
		finally
		{
			g2.dispose();
		}

		try (PDDocument document = new PDDocument())
		{
			PDPage page = new PDPage(formatPage);
			document.addPage(page);
			PDImageXObject imagePDF = LosslessFactory.createFromImage(document, image);
			try (PDPageContentStream contenu = new PDPageContentStream(document, page))
			{
				contenu.drawImage(imagePDF, MARGE, MARGE, largeurZone, hauteurZone);
			}
			document.save(fichier);
		}
	}
}
