package vista;

import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelMenu extends JPanel {//panel sencillo principal.

	private static final long serialVersionUID = 1L;

	private JButton btnModoHistoria, btnModoCombate, btnInfoMenuPersonajes, btnMenuInformacion;
	private BotonJuego btnOpciones;

	public PanelMenu() {

		setBackground(Estilo.FONDO);
		setLayout(null);

		TextoJuego lblTituloSubMenu = new TextoJuego("STREET FIGHTER");
		lblTituloSubMenu.setHorizontalAlignment(SwingConstants.CENTER);
		lblTituloSubMenu.setForeground(Estilo.AMARILLO);
		lblTituloSubMenu.setFont(Estilo.titulo(96));
		lblTituloSubMenu.setBounds(0, 30, 1000, 130);
		add(lblTituloSubMenu);

		TextoJuego lblSubtitulo = new TextoJuego("SIMULADOR DE COMBATES");
		lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubtitulo.setForeground(Estilo.ROJO);
		lblSubtitulo.setFont(Estilo.titulo(30));
		lblSubtitulo.setBounds(0, 155, 1000, 45);
		add(lblSubtitulo);

		btnModoHistoria = new BotonJuego("MODO HISTORIA");
		btnModoHistoria.setToolTipText("Enfréntate a todos los luchadores hasta llegar al jefe final.");
		btnModoHistoria.setFont(Estilo.titulo(24));
		btnModoHistoria.setBounds(350, 222, 300, 52);
		add(btnModoHistoria);

		btnModoCombate = new BotonJuego("COMBATE");
		btnModoCombate.setToolTipText("Combate 1 contra 1 con el luchador que elijas.");
		btnModoCombate.setFont(Estilo.titulo(24));
		btnModoCombate.setBounds(350, 282, 300, 52);
		add(btnModoCombate);

		btnInfoMenuPersonajes = new BotonJuego("PERSONAJES");
		btnInfoMenuPersonajes.setToolTipText("Consulta la ficha de cada luchador.");
		btnInfoMenuPersonajes.setFont(Estilo.titulo(24));
		btnInfoMenuPersonajes.setBounds(350, 342, 300, 52);
		add(btnInfoMenuPersonajes);

		btnMenuInformacion = new BotonJuego("INFORMACIÓN");
		btnMenuInformacion.setToolTipText("Reglas del juego y controles.");
		btnMenuInformacion.setFont(Estilo.titulo(24));
		btnMenuInformacion.setBounds(350, 402, 300, 52);
		add(btnMenuInformacion);

		btnOpciones = new BotonJuego("OPCIONES");
		btnOpciones.setToolTipText("Volumen y dificultad.");
		btnOpciones.setColor(Estilo.GRIS);
		btnOpciones.setFont(Estilo.titulo(24));
		btnOpciones.setBounds(350, 462, 300, 52);
		add(btnOpciones);

		PanelOscuro panelBotones = new PanelOscuro();
		panelBotones.setBounds(320, 202, 360, 332);
		add(panelBotones);

		TextoJuego lblPie = new TextoJuego("Elige una opción para empezar");
		lblPie.setHorizontalAlignment(SwingConstants.CENTER);
		lblPie.setForeground(Color.WHITE);
		lblPie.setFont(Estilo.negrita(18));
		lblPie.setBounds(0, 545, 1000, 30);
		add(lblPie);

		JLabel lblFondoMenu = new JLabel("");
		lblFondoMenu.setBounds(0, 0, 1000, 620);
		Imagenes.ponerImagen(lblFondoMenu, "/imagenes/fondoInicio.gif");
		add(lblFondoMenu);
	}

	@Override
	public boolean isOptimizedDrawingEnabled() {
		return false;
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

	public JButton getBtnOpciones() {
		return btnOpciones;
	}
}

