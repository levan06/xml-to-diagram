import javax.swing.*;

public FrameAppli
{
	
	public FrameAppli ( Controleur ctrl )
	{
		this.setTitle   ( "XmlToDiagramme");
		this.setSize    ( 640,660 );
		this.setLocation(  50, 50 );

		// Création et ajout du Panel
		this.add ( new PanelDessin( ctrl ) );


		// Gestion de la fermeture de la fenêtre
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		this.setVisible(true);

	}

}
