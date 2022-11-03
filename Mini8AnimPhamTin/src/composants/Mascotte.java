package composants;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import javax.swing.JPanel;
import outils.OutilsImage;

public class Mascotte extends JPanel implements Runnable {
	private static final long serialVersionUID = 1L;
	private final int NB_IMAGES = 10;
	private final int TAILLE_IMAGE = 60;
	private static Image images[] = null;
	private boolean enCoursDAnimation = false;
	private int i = 0;

	public Mascotte() {
		setBackground(Color.pink);
		setPreferredSize(new Dimension(80,80));
		demarrer();
		lireLesImagesConsecutives();
		
	}//fin constructeur

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		
		//dessiner l'image a l'origine du panel 
		
		g2d.drawImage(images[i], 0, 0, null); //modifier
		
	} // fin paint

	@Override
	public void run() {
		while (enCoursDAnimation) {
			i++;
			if(i>NB_IMAGES-1) {
				i = 0;
			}
			repaint();
			
			try {
				Thread.sleep(50);
			} catch (InterruptedException e) {
				System.out.println("Processus interrompu!"); 
			}
			
		} // fin while
	} // fin run
	
	public void demarrer() {
		if (!enCoursDAnimation) { 
			Thread processusAnim = new Thread(this);
			processusAnim.start();
			enCoursDAnimation = true;
		}
	}
	
	//methode privee pour lire les images dans le tableau Images
	private void lireLesImagesConsecutives() {
		images = new Image[NB_IMAGES];
		for (int k = 0; k < NB_IMAGES; k++) {
			String nomFichier = "T" + (k+1) + ".gif";
			images[k] = OutilsImage.lireImageEtRedimensionner(nomFichier, TAILLE_IMAGE, TAILLE_IMAGE);
		}
	}//fin methode
}