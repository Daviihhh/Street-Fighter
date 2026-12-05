package vista;

import java.awt.Color;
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
	
	private JLabel lblRetratoJugador;
	private TextoJuego lblTitulo, lblElegido, lblExplicacion;
	private JLabel lblRival1, lblRival2, lblRival3, lblRival4, lblRival5;
	private TextoJuego lblJefe;
	private BotonJuego btnVolver, btnEmpezar;

	public PanelRivales() {
		
		setBackground(Estilo.FONDO);
		setLayout(null);

		lblTitulo = new TextoJuego("MODO HISTORIA - TUS RIVALES");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(Estilo.AMARILLO);
		lblTitulo.setFont(Estilo.titulo(38));
		lblTitulo.setBounds(0, 4, 1000, 54);
		add(lblTitulo);

		lblRetratoJugador = new JLabel("");
		lblRetratoJugador.setBounds(60, 72, 120, 120);
		add(lblRetratoJugador);

		lblElegido = new TextoJuego("Has elegido a ...");
		lblElegido.setForeground(Color.WHITE);
		lblElegido.setFont(Estilo.titulo(34));
		lblElegido.setBounds(196, 82, 740, 48);
		add(lblElegido);

		lblExplicacion = new TextoJuego("Derrota a estos 5 rivales y después al jefe final para ganar el torneo.");
		lblExplicacion.setForeground(Color.WHITE);
		lblExplicacion.setFont(Estilo.negrita(18));
		lblExplicacion.setBounds(196, 132, 740, 32);
		add(lblExplicacion);

		PanelOscuro panelElegido = new PanelOscuro();
		panelElegido.setBounds(40, 62, 920, 140);
		add(panelElegido);

		// ---------------- LOS 5 RIVALES ----------------

		lblRival1 = new JLabel("RIVAL 1");
		lblRival1.setHorizontalAlignment(SwingConstants.CENTER);
		lblRival1.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblRival1.setHorizontalTextPosition(SwingConstants.CENTER);
		lblRival1.setForeground(Color.WHITE);
		lblRival1.setFont(Estilo.titulo(20));
		lblRival1.setBorder(BorderFactory.createLineBorder(Estilo.AMARILLO, 2));
		lblRival1.setIconTextGap(8);
		lblRival1.setBounds(60, 230, 160, 200);
		add(lblRival1);

		lblRival2 = new JLabel("RIVAL 2");
		lblRival2.setHorizontalAlignment(SwingConstants.CENTER);
		lblRival2.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblRival2.setHorizontalTextPosition(SwingConstants.CENTER);
		lblRival2.setForeground(Color.WHITE);
		lblRival2.setFont(Estilo.titulo(20));
		lblRival2.setBorder(BorderFactory.createLineBorder(Estilo.AMARILLO, 2));
		lblRival2.setIconTextGap(8);
		lblRival2.setBounds(240, 230, 160, 200);
		add(lblRival2);

		lblRival3 = new JLabel("RIVAL 3");
		lblRival3.setHorizontalAlignment(SwingConstants.CENTER);
		lblRival3.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblRival3.setHorizontalTextPosition(SwingConstants.CENTER);
		lblRival3.setForeground(Color.WHITE);
		lblRival3.setFont(Estilo.titulo(20));
		lblRival3.setBorder(BorderFactory.createLineBorder(Estilo.AMARILLO, 2));
		lblRival3.setIconTextGap(8);
		lblRival3.setBounds(420, 230, 160, 200);
		add(lblRival3);

		lblRival4 = new JLabel("RIVAL 4");
		lblRival4.setHorizontalAlignment(SwingConstants.CENTER);
		lblRival4.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblRival4.setHorizontalTextPosition(SwingConstants.CENTER);
		lblRival4.setForeground(Color.WHITE);
		lblRival4.setFont(Estilo.titulo(20));
		lblRival4.setBorder(BorderFactory.createLineBorder(Estilo.AMARILLO, 2));
		lblRival4.setIconTextGap(8);
		lblRival4.setBounds(600, 230, 160, 200);
		add(lblRival4);

		lblRival5 = new JLabel("RIVAL 5");
		lblRival5.setHorizontalAlignment(SwingConstants.CENTER);
		lblRival5.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblRival5.setHorizontalTextPosition(SwingConstants.CENTER);
		lblRival5.setForeground(Color.WHITE);
		lblRival5.setFont(Estilo.titulo(20));
		lblRival5.setBorder(BorderFactory.createLineBorder(Estilo.AMARILLO, 2));
		lblRival5.setIconTextGap(8);
		lblRival5.setBounds(780, 230, 160, 200);
		add(lblRival5);

		PanelOscuro panelRivales = new PanelOscuro();
		panelRivales.setBounds(40, 215, 920, 235);
		add(panelRivales);

		// ---------------- JEFE FINAL ----------------

		lblJefe = new TextoJuego("COMBATE 6 - JEFE FINAL: M.BISON");
		lblJefe.setHorizontalAlignment(SwingConstants.CENTER);
		lblJefe.setForeground(new Color(255, 60, 60));
		lblJefe.setFont(Estilo.titulo(34));
		lblJefe.setBounds(60, 470, 880, 54);
		add(lblJefe);

		// ---------------- BOTONES ----------------

		btnVolver = new BotonJuego("<< VOLVER");
		btnVolver.setToolTipText("Volver a elegir luchador (Esc)");
		btnVolver.setColor(Estilo.GRIS);
		btnVolver.setBounds(30, 560, 200, 48);
		add(btnVolver);

		btnEmpezar = new BotonJuego("¡A LUCHAR! >>");
		btnEmpezar.setToolTipText("Empezar el primer combate (Intro)");
		btnEmpezar.setBounds(780, 560, 200, 48);
		add(btnEmpezar);
		JLabel lblFondoMenu = new JLabel("");
		lblFondoMenu.setBounds(0, 0, 1000, 620);
		Imagenes.ponerImagen(lblFondoMenu, "/imagenes/fondoRivales.gif");
		add(lblFondoMenu);
	}

	
	@Override
	public boolean isOptimizedDrawingEnabled() {
		return false;
	}

	public void mostrar(Luchador jugador, ArrayList<Luchador> rivales) {
		
		lblRetratoJugador.setIcon(Imagenes.retrato(jugador, 120, 120));
		lblElegido.setText("Has elegido a " + jugador.getNombre());

		JLabel[] etiquetas = getLabelsRivales();
		for (int i = 0; i < etiquetas.length; i++) {
			etiquetas[i].setText((i + 1) + ". " + rivales.get(i).getNombre());
			etiquetas[i].setIcon(Imagenes.retrato(rivales.get(i), 130, 130));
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

