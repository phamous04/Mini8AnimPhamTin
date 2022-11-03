package composants;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.GregorianCalendar;

import javax.swing.JPanel;

public class Horloge extends JPanel implements Runnable {
	private static final long serialVersionUID = 1L;
	private String heureActuelle;
	private final DateTimeFormatter heureMinSec = DateTimeFormatter.ofPattern("HH:mm:ss");
	private boolean enCoursDAnimation = false;

	public Horloge() {
		setPreferredSize(new Dimension(125,30));
		setBackground(Color.blue);
		heureActuelle = heureMinSec.format(LocalTime.now());
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		
		g2d.setColor(Color.yellow);
		g2d.setFont(new Font("helvetica", Font.BOLD, 20));
		g2d.drawString(heureActuelle, 10, 20);
	}


	@Override
	public void run() {
		while (enCoursDAnimation) { 
			heureActuelle = heureMinSec.format(LocalTime.now());
			repaint();
		}//fin while	
	} //fin run
	
	/**
	 * Demarrage de l'animation
	 */
	public void demarrer() {
		if (!enCoursDAnimation) { 
			Thread processusAnim = new Thread(this);
			processusAnim.start();
			enCoursDAnimation = true;
		}
	}




}//fin classe
