package AppliXmlToDiagramme;

import AppliXmlToDiagramme.srcControleur.ControleurPrincipal;
import AppliXmlToDiagramme.srcIhm.FrameAppli;
import java.util.Locale;
import javax.swing.JComponent;
import javax.swing.UIManager;

/* 
SAE 3.01 | Développement d'une application
* @author  : Achafik Abdellah | Racadot Alexis | Salmon William | Simon Théo
* Groupe   : 8
*/

/** Point d'entrée : prépare le contrôleur puis affiche la fenêtre principale. */
public class Application
{
	/**
	 * @param argv les arguments de la ligne de commande (non utilisés).
	 */
	public static void main(String[] argv)
	{
		ControleurPrincipal ctrl;
		FrameAppli frame;

		Locale.setDefault(Locale.FRANCE);
		JComponent.setDefaultLocale(Locale.FRANCE);
		configurerFileChooserFrancais();

		ctrl = new ControleurPrincipal();

		frame = new FrameAppli(ctrl);
	}

	private static void configurerFileChooserFrancais()
	{
		UIManager.put("FileChooser.openButtonText", "Ouvrir");
		UIManager.put("FileChooser.saveButtonText", "Enregistrer");
		UIManager.put("FileChooser.cancelButtonText", "Annuler");
		UIManager.put("FileChooser.openDialogTitleText", "Ouvrir");
		UIManager.put("FileChooser.saveDialogTitleText", "Enregistrer");
		UIManager.put("FileChooser.lookInLabelText", "Regarder dans :");
		UIManager.put("FileChooser.saveInLabelText", "Enregistrer dans :");
		UIManager.put("FileChooser.fileNameLabelText", "Nom du fichier :");
		UIManager.put("FileChooser.filesOfTypeLabelText", "Type de fichiers :");
		UIManager.put("FileChooser.upFolderToolTipText", "Monter d'un niveau");
		UIManager.put("FileChooser.homeFolderToolTipText", "Accueil");
		UIManager.put("FileChooser.newFolderToolTipText", "Créer un nouveau dossier");
		UIManager.put("FileChooser.listViewButtonToolTipText", "Liste");
		UIManager.put("FileChooser.detailsViewButtonToolTipText", "Détails");
		UIManager.put("FileChooser.acceptAllFileFilterText", "Tous les fichiers");
	}
}
