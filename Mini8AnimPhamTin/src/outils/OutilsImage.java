package outils;
import java.awt.Image;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JOptionPane;

/**
 * Cette classe contient des utilitaires pour le 
 * traitement des images. 
 * 
 * @author Caroline Houle
 *
 */

public class OutilsImage {

	/**
	 * Lit le fichier d'image donne en parametre et retourne
	 * un objet Image correspondant
	 * 
	 * @param nomFichier Le nom du fichier d'image
	 * @return Un objet Image pour cette image
	 */
	public static Image lireImage(String nomFichier) {
		Image img = null;
		URL urlFichier = OutilsImage.class.getClassLoader().getResource(nomFichier);
		if (urlFichier == null) {
			JOptionPane.showMessageDialog(null,	"Fichier d'image introuvable: " + nomFichier);
		} else {
			try {
				img = ImageIO.read(urlFichier);
			} 
			catch (IOException e) {
				System.out.println("Erreur de lecture du fichier d'image: " + nomFichier);
			}
		}
		return(img);
	}//fin methode
	
	/**
	 * Lit le fichier d'image donne en parametre, redimensionne
	 * l'image aux dimensions desirees et retourne
	 * un objet Image correspondant
	 * A utiliser principalement lorsque l'image resultante sera utilisee a sa taille fixe et definitive!
	 * 
	 * @param nomFichier Le nom du fichier d'image
	 * @param dimx Nouvelle largeur en pixels
	 * @param dimy Nouvelle hauteur en pixels
	 * @return Un objet Image pour cette image redimensionnee
	 */
	public static Image lireImageEtRedimensionner(String nomFichier, int dimx, int dimy) {
		Image img = null;
		Image imgRedim = null;
		
		img = lireImage(nomFichier);
		if (img != null ) {
			imgRedim = img.getScaledInstance(dimx, dimy, java.awt.Image.SCALE_SMOOTH);
		}
		return( imgRedim );
	}//fin methode
	
	/**
	 * Associe une image a un bouton en redimensionnant l'image adequatement.
	 * 
	 * @param leBouton Le bouton auquel on veut associer l'image.
	 * @param fichierImage L'image qui sera associee au bouton.
	 */
	public static void lireImageEtPlacerSurBouton( String nomFichier, JButton leBouton ) {
		Image imgRedim=null;

		//lire et redimensionner l'image de la meme grandeur que le bouton
		imgRedim = lireImageEtRedimensionner(nomFichier, leBouton.getWidth(),  leBouton.getHeight() );

		if (imgRedim != null) {
			//au cas ou le fond de l’image serait transparent
			leBouton.setOpaque(false);
			leBouton.setContentAreaFilled(false);
			leBouton.setBorderPainted(false);

			//associer l'image au bouton
			leBouton.setText("");
			leBouton.setIcon( new ImageIcon(imgRedim) );

			//on se debarrasse de l'image de base
			imgRedim.flush();
		}
	}//fin methode

}
