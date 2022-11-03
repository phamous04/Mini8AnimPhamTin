package composants;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.time.LocalTime;

import javax.swing.JPanel;

public class Pastilles extends JPanel implements Runnable{
	private static final long serialVersionUID = -1L;
	
	//constantes
	private final int RAYON_PASTILLE = 16;  //rayon de la pastille (en pixels)
	private final int RAYON_GROS_CERCLE = 80;   //rayon du grand cercle sur lequel tourne la pastille
	private final int NOMBRE_PASTILLES = 18;   //nombre depositions differentes pour l'animation
	private AffineTransform mat = new AffineTransform();
	
	public Pastilles() {
		setBackground(Color.cyan);
		demarrer();
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;	
		
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		double coinx = getWidth()/2.0 + RAYON_GROS_CERCLE;  
		double coiny = getHeight()/2.0;
		Ellipse2D.Double pastille = new Ellipse2D.Double(coinx, coiny, RAYON_PASTILLE*2, RAYON_PASTILLE*2);
		
		
		for (int k=0; k<NOMBRE_PASTILLES; k++) {
			g2d.rotate(2*Math.PI/NOMBRE_PASTILLES , getWidth()/2.0, getHeight()/2.0); //modifier!
			g2d.setColor( Color.blue ); 
			g2d.draw(pastille);		
			
		}//fin for
		g2d.setColor(Color.yellow);
		g2d.fill(mat.createTransformedShape(pastille));
	}//fin paintComponent

	@Override
	public void run() {
		while(true) {
			mat.rotate(2*Math.PI/NOMBRE_PASTILLES , getWidth()/2.0 , getHeight()/2.0);
			repaint();
			
			try {
				Thread.sleep(1000);
				
			} catch (InterruptedException e) {
				System.out.println("Processus interrompu!"); 
			}
		}	
	}
	
	public void demarrer() {
		Thread processusAnim = new Thread(this);
		processusAnim.start();
	}

}//fin classe

