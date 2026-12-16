package AppliXmlToDiagramme.srcService;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.zip.DeflaterOutputStream;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

/** Export PDF du diagramme en Java natif. */
public class ExportPDF
{
	private static final float MARGE = 36f;
	private static final float A4_L = 595.276f;
	private static final float A4_H = 841.89f;
	private static final double DPI_SCALE = 300.0 / 72.0;

	public static boolean exporter(Component parent, Component composant,
		Dimension tailleReelle, double zoom) throws IOException
	{
		JFileChooser fc = new JFileChooser();
		fc.setFileFilter(new FileNameExtensionFilter("PDF (*.pdf)", "pdf"));
		fc.setSelectedFile(new File("diagramme.pdf"));
		if (fc.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION)
		{
			return false;
		}

		File f = fc.getSelectedFile();
		if (!f.getName().toLowerCase(Locale.ROOT).endsWith(".pdf"))
		{
			f = new File(f.getAbsolutePath() + ".pdf");
		}
		if (f.exists() && JOptionPane.showConfirmDialog(parent,
			"Remplacer le fichier existant ?", "Confirmation",
			JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION)
		{
			return false;
		}

		genererPdf(f, composant, tailleReelle, zoom);
		return true;
	}

	static void genererPdf(File fichier, Component composant,
		Dimension tailleReelle, double zoom) throws IOException
	{
		boolean paysage = tailleReelle.width > tailleReelle.height;
		float pageW = paysage ? A4_H : A4_L;
		float pageH = paysage ? A4_L : A4_H;
		float zoneW = pageW - 2 * MARGE;
		float zoneH = pageH - 2 * MARGE;

		double scale = Math.min(1.0, Math.min(
			zoneW / Math.max(1.0, tailleReelle.width),
			zoneH / Math.max(1.0, tailleReelle.height)));

		int imgW = (int) Math.ceil(zoneW * DPI_SCALE);
		int imgH = (int) Math.ceil(zoneH * DPI_SCALE);
		BufferedImage img = new BufferedImage(imgW, imgH, BufferedImage.TYPE_INT_RGB);

		Graphics2D g2 = img.createGraphics();
		g2.setColor(Color.WHITE);
		g2.fillRect(0, 0, imgW, imgH);
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.translate(
			(imgW - tailleReelle.width * scale * DPI_SCALE) / 2.0,
			(imgH - tailleReelle.height * scale * DPI_SCALE) / 2.0);
		g2.scale(scale * DPI_SCALE / zoom, scale * DPI_SCALE / zoom);
		composant.printAll(g2);
		g2.dispose();

		byte[] fluxImage = compresserRgb(img);
		byte[] fluxPage = String.format(Locale.ROOT,
			"q\n%.3f 0 0 %.3f %.3f %.3f cm\n/Im0 Do\nQ\n",
			zoneW, zoneH, MARGE, MARGE).getBytes(StandardCharsets.US_ASCII);

		ByteArrayOutputStream pdf = new ByteArrayOutputStream();
		int[] offsets = new int[6];

		pdf.write("%PDF-1.4\n".getBytes(StandardCharsets.US_ASCII));
		offsets[1] = pdf.size();
		pdf.write("1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n".getBytes(StandardCharsets.US_ASCII));

		offsets[2] = pdf.size();
		pdf.write("2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n".getBytes(StandardCharsets.US_ASCII));

		offsets[3] = pdf.size();
		pdf.write(String.format(Locale.ROOT,
			"3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 %.3f %.3f] /Resources << /XObject << /Im0 4 0 R >> >> /Contents 5 0 R >>\nendobj\n",
			pageW, pageH).getBytes(StandardCharsets.US_ASCII));

		offsets[4] = pdf.size();
		pdf.write(String.format(Locale.ROOT,
			"4 0 obj\n<< /Type /XObject /Subtype /Image /Width %d /Height %d /ColorSpace /DeviceRGB /BitsPerComponent 8 /Filter /FlateDecode /Length %d >>\nstream\n",
			img.getWidth(), img.getHeight(), fluxImage.length).getBytes(StandardCharsets.US_ASCII));
		pdf.write(fluxImage);
		pdf.write("\nendstream\nendobj\n".getBytes(StandardCharsets.US_ASCII));

		offsets[5] = pdf.size();
		pdf.write(String.format(Locale.ROOT,
			"5 0 obj\n<< /Length %d >>\nstream\n", fluxPage.length).getBytes(StandardCharsets.US_ASCII));
		pdf.write(fluxPage);
		pdf.write("endstream\nendobj\n".getBytes(StandardCharsets.US_ASCII));

		int xrefPos = pdf.size();
		pdf.write("xref\n0 6\n0000000000 65535 f \n".getBytes(StandardCharsets.US_ASCII));
		for (int i = 1; i <= 5; i++)
		{
			pdf.write(String.format(Locale.ROOT, "%010d 00000 n \n", offsets[i]).getBytes(StandardCharsets.US_ASCII));
		}
		pdf.write(String.format(Locale.ROOT,
			"trailer\n<< /Size 6 /Root 1 0 R >>\nstartxref\n%d\n%%%%EOF\n", xrefPos)
			.getBytes(StandardCharsets.US_ASCII));

		try (FileOutputStream out = new FileOutputStream(fichier))
		{
			pdf.writeTo(out);
		}
	}

	private static byte[] compresserRgb(BufferedImage img) throws IOException
	{
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		try (DeflaterOutputStream def = new DeflaterOutputStream(out))
		{
			byte[] row = new byte[img.getWidth() * 3];
			for (int y = 0; y < img.getHeight(); y++)
			{
				for (int x = 0; x < img.getWidth(); x++)
				{
					int rgb = img.getRGB(x, y);
					row[x * 3] = (byte) (rgb >> 16);
					row[x * 3 + 1] = (byte) (rgb >> 8);
					row[x * 3 + 2] = (byte) rgb;
				}
				def.write(row);
			}
		}
		return out.toByteArray();
	}
}