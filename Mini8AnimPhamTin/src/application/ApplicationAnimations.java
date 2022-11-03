package application;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import composants.Horloge;
import composants.Mascotte;
import composants.Pastilles;
import composants.ZoneAnimation;

/**
 * Application pour tester divers composants anim�s non reli�s entre eux
 * @author Caroline Houle
 *
 */

public class ApplicationAnimations extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Pastilles cercleDePast;
	private Mascotte mascotteGauche;
	private Mascotte mascotteCentre;
	private Mascotte mascotteDroite;

	/**
	 * Demarrer l'application
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ApplicationAnimations frame = new ApplicationAnimations();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Constructeur
	 * Creer l'interface et mettre en place les ecouteurs
	 */
	public ApplicationAnimations() {
		setTitle("Tin Pham");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 893, 350);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		
		JLabel lblTitre1 = new JLabel("Pastille anim\u00E9e");
		lblTitre1.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitre1.setForeground(Color.BLACK);
		lblTitre1.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblTitre1.setBounds(10, 11, 267, 22);
		contentPane.add(lblTitre1);
		
		Horloge horloge = new Horloge();
		horloge.setBounds(470, 81, 107, 30);
		contentPane.add(horloge);
		
		JButton btnDemarrerHorloge = new JButton("D\u00E9marrer l'horloge");
		btnDemarrerHorloge.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				horloge.demarrer();
			}
		});
		btnDemarrerHorloge.setBounds(316, 81, 144, 30);
		contentPane.add(btnDemarrerHorloge);
		
		mascotteGauche = new Mascotte();
		mascotteGauche.setBounds(325, 213, 69, 71);
		contentPane.add(mascotteGauche);
		
		System.out.println("Les mascottes sont d�marr�es");
		
		JLabel lblTitre3 = new JLabel("Animation cyclique");
		lblTitre3.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitre3.setForeground(Color.BLACK);
		lblTitre3.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblTitre3.setBounds(291, 180, 267, 22);
		contentPane.add(lblTitre3);
		
		JLabel lblTitre2 = new JLabel("Horloge");
		lblTitre2.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitre2.setForeground(Color.BLACK);
		lblTitre2.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblTitre2.setBounds(291, 44, 267, 22);
		contentPane.add(lblTitre2);
		
		cercleDePast = new Pastilles();
		cercleDePast.setBounds(9, 44, 267, 249);
		contentPane.add(cercleDePast);
		
		mascotteDroite = new Mascotte();
		mascotteDroite.setBounds(489, 213, 69, 71);
		contentPane.add(mascotteDroite);
		
		mascotteCentre = new Mascotte();
		mascotteCentre.setBounds(404, 213, 69, 71);
		contentPane.add(mascotteCentre);
		
		ZoneAnimation zoneAnimation = new ZoneAnimation();
		zoneAnimation.setBounds(601, 44, 268, 258);
		contentPane.add(zoneAnimation);
	}
}
