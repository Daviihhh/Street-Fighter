package vista;

import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import modelo.Luchador;

/**
 * Pantalla del modo historia que se muestra después de elegir luchador:
 * enseña tu luchador, los 5 rivales del torneo y el jefe final.
 */
public class PanelRivales extends JPanel {

	private static final long serialVersionUID = 1L;
	
	private JLabel lblTitulo, lblRetratoJugador, lblElegido, lblExplicacion;
	private JLabel lblRival1, lblRival2, lblRival3, lblRival4, lblRival5, lblJefe;
	private JButton btnVolver, btnEmpezar;

	public PanelRivales() {
		
		setBackground(new Color(25, 25, 40));
		setLayout(null);

		lblTitulo = new JLabel("MODO HISTORIA - TUS RIVALES");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(new Color(255, 200, 0));
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 26));
		lblTitulo.setBounds(0, 15, 1000, 40);
		add(lblTitulo);

		lblRetratoJugador = new JLabel("");
		lblRetratoJugador.setBounds(60, 70, 120, 120);
		add(lblRetratoJugador);

		lblElegido = new JLabel("Has elegido a ...");
		lblElegido.setForeground(Color.WHITE);
		lblElegido.setFont(new Font("Arial", Font.BOLD, 26));
		lblElegido.setBounds(200, 90, 740, 35);
		add(lblElegido);

		lblExplicacion = new JLabel("Derrota a estos 5 rivales y después al jefe final para ganar el torneo.");
		lblExplicacion.setForeground(Color.WHITE);
		lblExplicacion.setFont(new Font("Arial", Font.PLAIN, 18));
		lblExplicacion.setBounds(200, 135, 740, 30);
		add(lblExplicacion);

		// ---------------- LOS 5 RIVALES ----------------
		// De momento muestran el nombre. Más adelante se les puede poner una imagen
		// con setIcon(...): el texto quedará debajo de la imagen.

		lblRival1 = new JLabel("RIVAL 1");
		lblRival1.setHorizontalAlignment(SwingConstants.CENTER);
		lblRival1.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblRival1.setHorizontalTextPosition(SwingConstants.CENTER);
		lblRival1.setForeground(Color.WHITE);
		lblRival1.setFont(new Font("Arial", Font.BOLD, 18));
		lblRival1.setBorder(BorderFactory.createLineBorder(new Color(255, 200, 0), 2));
		lblRival1.setBounds(60, 230, 160, 200);
		add(lblRival1);

		lblRival2 = new JLabel("RIVAL 2");
		lblRival2.setHorizontalAlignment(SwingConstants.CENTER);
		lblRival2.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblRival2.setHorizontalTextPosition(SwingConstants.CENTER);
		lblRival2.setForeground(Color.WHITE);
		lblRival2.setFont(new Font("Arial", Font.BOLD, 18));
		lblRival2.setBorder(BorderFactory.createLineBorder(new Color(255, 200, 0), 2));
		lblRival2.setBounds(240, 230, 160, 200);
		add(lblRival2);

		lblRival3 = new JLabel("RIVAL 3");
		lblRival3.setHorizontalAlignment(SwingConstants.CENTER);
		lblRival3.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblRival3.setHorizontalTextPosition(SwingConstants.CENTER);
		lblRival3.setForeground(Color.WHITE);
		lblRival3.setFont(new Font("Arial", Font.BOLD, 18));
		lblRival3.setBorder(BorderFactory.createLineBorder(new Color(255, 200, 0), 2));
		lblRival3.setBounds(420, 230, 160, 200);
		add(lblRival3);

		lblRival4 = new JLabel("RIVAL 4");
		lblRival4.setHorizontalAlignment(SwingConstants.CENTER);
		lblRival4.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblRival4.setHorizontalTextPosition(SwingConstants.CENTER);
		lblRival4.setForeground(Color.WHITE);
		lblRival4.setFont(new Font("Arial", Font.BOLD, 18));
		lblRival4.setBorder(BorderFactory.createLineBorder(new Color(255, 200, 0), 2));
		lblRival4.setBounds(600, 230, 160, 200);
		add(lblRival4);

		lblRival5 = new JLabel("RIVAL 5");
		lblRival5.setHorizontalAlignment(SwingConstants.CENTER);
		lblRival5.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblRival5.setHorizontalTextPosition(SwingConstants.CENTER);
		lblRival5.setForeground(Color.WHITE);
		lblRival5.setFont(new Font("Arial", Font.BOLD, 18));
		lblRival5.setBorder(BorderFactory.createLineBorder(new Color(255, 200, 0), 2));
		lblRival5.setBounds(780, 230, 160, 200);
		add(lblRival5);

		// ---------------- JEFE FINAL ----------------

		lblJefe = new JLabel("COMBATE 6 - JEFE FINAL: M.BISON");
		lblJefe.setHorizontalAlignment(SwingConstants.CENTER);
		lblJefe.setForeground(new Color(255, 60, 60));
		lblJefe.setFont(new Font("Arial", Font.BOLD, 24));
		lblJefe.setBounds(60, 455, 880, 40);
		add(lblJefe);

		// ---------------- BOTONES ----------------

		btnVolver = new JButton("<< VOLVER");
		btnVolver.setToolTipText("Volver a elegir luchador (Esc)");
		btnVolver.setForeground(Color.WHITE);
		btnVolver.setBackground(new Color(200, 40, 40));
		btnVolver.setFont(new Font("Arial", Font.BOLD, 18));
		btnVolver.setFocusPainted(false);
		btnVolver.setBounds(30, 560, 200, 45);
		add(btnVolver);

		btnEmpezar = new JButton("¡A LUCHAR! >>");
		btnEmpezar.setToolTipText("Empezar el primer combate (Intro)");
		btnEmpezar.setForeground(Color.WHITE);
		btnEmpezar.setBackground(new Color(200, 40, 40));
		btnEmpezar.setFont(new Font("Arial", Font.BOLD, 18));
		btnEmpezar.setFocusPainted(false);
		btnEmpezar.setBounds(780, 560, 200, 45);
		add(btnEmpezar);
		JLabel lblFondoMenu = new JLabel("");
		lblFondoMenu.setBounds(0, 0, 1000, 620);
		Imagenes.ponerImagen(lblFondoMenu, "/imagenes/fondoRivales.gif");
		add(lblFondoMenu);
	}

	
	public void mostrar(Luchador jugador, ArrayList<Luchador> rivales) {
		
		lblRetratoJugador.setIcon(Imagenes.retrato(jugador, 120, 120));
		lblElegido.setText("Has elegido a " + jugador.getNombre());

		JLabel[] etiquetas = getLabelsRivales();
		for (int i = 0; i < etiquetas.length; i++) {
			etiquetas[i].setText((i + 1) + ". " + rivales.get(i).getNombre());
		}

		Luchador jefe = rivales.get(rivales.size() - 1);
		lblJefe.setText("COMBATE 6 - JEFE FINAL: " + jefe.getNombre());
	}

	public JLabel[] getLabelsRivales() {
		JLabel[] etiquetas = { lblRival1, lblRival2, lblRival3, lblRival4, lblRival5 };
		return etiquetas;
	}

	public JButton getBtnVolver() {
		return btnVolver;
	}

	public JButton getBtnEmpezar() {
		return btnEmpezar;
	}
}
