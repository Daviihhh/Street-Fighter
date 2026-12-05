package vista;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelMenu extends JPanel {//panel sencillo principal.

	private static final long serialVersionUID = 1L;
	
	private JButton btnModoHistoria, btnModoCombate, btnInfoMenuPersonajes, btnMenuInformacion;

	public PanelMenu() {
		
		setBackground(new Color(25, 25, 40));
		setLayout(null);

		JLabel lblTituloSubMenu = new JLabel("STREET FIGHTER");
		lblTituloSubMenu.setHorizontalAlignment(SwingConstants.CENTER);
		lblTituloSubMenu.setForeground(new Color(255, 200, 0));
		lblTituloSubMenu.setFont(new Font("Arial", Font.BOLD, 72));
		lblTituloSubMenu.setBounds(0, 60, 1000, 90);
		add(lblTituloSubMenu);

		JLabel lblSubtitulo = new JLabel("SIMULADOR DE COMBATES");
		lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubtitulo.setForeground(new Color(200, 40, 40));
		lblSubtitulo.setFont(new Font("Arial", Font.BOLD, 24));
		lblSubtitulo.setBounds(0, 150, 1000, 35);
		add(lblSubtitulo);

		btnModoHistoria = new JButton("MODO HISTORIA");
		btnModoHistoria.setToolTipText("Enfréntate a todos los luchadores hasta llegar al jefe final.");
		btnModoHistoria.setForeground(Color.WHITE);
		btnModoHistoria.setBackground(new Color(200, 40, 40));
		btnModoHistoria.setFont(new Font("Arial", Font.BOLD, 20));
		btnModoHistoria.setFocusPainted(false);
		btnModoHistoria.setBounds(360, 240, 280, 50);
		add(btnModoHistoria);

		btnModoCombate = new JButton("COMBATE");
		btnModoCombate.setToolTipText("Combate 1 contra 1 con el luchador que elijas.");
		btnModoCombate.setForeground(Color.WHITE);
		btnModoCombate.setBackground(new Color(200, 40, 40));
		btnModoCombate.setFont(new Font("Arial", Font.BOLD, 20));
		btnModoCombate.setFocusPainted(false);
		btnModoCombate.setBounds(360, 305, 280, 50);
		add(btnModoCombate);

		btnInfoMenuPersonajes = new JButton("PERSONAJES");
		btnInfoMenuPersonajes.setToolTipText("Consulta la ficha de cada luchador.");
		btnInfoMenuPersonajes.setForeground(Color.WHITE);
		btnInfoMenuPersonajes.setBackground(new Color(200, 40, 40));
		btnInfoMenuPersonajes.setFont(new Font("Arial", Font.BOLD, 20));
		btnInfoMenuPersonajes.setFocusPainted(false);
		btnInfoMenuPersonajes.setBounds(360, 370, 280, 50);
		add(btnInfoMenuPersonajes);

		btnMenuInformacion = new JButton("INFORMACIÓN");
		btnMenuInformacion.setToolTipText("Reglas del juego y controles.");
		btnMenuInformacion.setForeground(Color.WHITE);
		btnMenuInformacion.setBackground(new Color(200, 40, 40));
		btnMenuInformacion.setFont(new Font("Arial", Font.BOLD, 20));
		btnMenuInformacion.setFocusPainted(false);
		btnMenuInformacion.setBounds(360, 435, 280, 50);
		add(btnMenuInformacion);

		JLabel lblPie = new JLabel("Elige una opción para empezar");
		lblPie.setHorizontalAlignment(SwingConstants.CENTER);
		lblPie.setForeground(Color.WHITE);
		lblPie.setFont(new Font("Arial", Font.BOLD, 15));
		lblPie.setBounds(0, 540, 1000, 25);
		add(lblPie);
		
		JLabel lblFondoMenu = new JLabel("");
		lblFondoMenu.setBounds(0, 0, 1000, 620);
		Imagenes.ponerImagen(lblFondoMenu, "/imagenes/fondoInicio.gif");
		add(lblFondoMenu);
	}

	public JButton getBtnHistoria() {
		return btnModoHistoria;
	}

	public JButton getBtnCombate() {
		return btnModoCombate;
	}

	public JButton getBtnPersonajes() {
		return btnInfoMenuPersonajes;
	}

	public JButton getBtnInformacion() {
		return btnMenuInformacion;
	}
}
