import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class TestZoneDessin
{
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() ->
        {
            JFrame frame = new JFrame("Test Zone de Dessin");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 400);
            frame.setLocationRelativeTo(null);

            frame.add(new PanelZoneDessin());
            frame.setVisible(true);
        });
    }
}
