package vista;

import java.awt.CardLayout;
import java.awt.Font;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;

public class VentanaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	public static final String MENU = "menu";
	public static final String SELECCION = "seleccion";
	public static final String PERSONAJES = "personajes";
	public static final String INFORMACION = "informacion";
	public static final String COMBATE = "combate";
	public static final String RIVALES = "rivales";
	public static final String FINAL = "final";
	public static final String OPCIONES = "opciones";

	private JPanel contentPane;
	
	private PanelMenu panelMenu;
	private PanelSeleccion panelSeleccion;
	private PanelPersonajes panelPersonajes;
	private PanelInformacion panelInformacion;
	private PanelCombate panelCombate;
	private PanelRivales panelRivales;
	private PanelFinalModoHistoria panelFinal;
	private PanelOpciones panelOpciones;
	private BotonJuego btnSonido;

	public VentanaPrincipal() {
		
		setTitle("Street Fighter - Simulador v1.0.0");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(false);
		setBounds(100, 100, 1016, 659);

		contentPane = new JPanel();
		contentPane.setLayout(new CardLayout(0, 0));
		setContentPane(contentPane);

		panelMenu = new PanelMenu();
		contentPane.add(panelMenu, MENU);

		panelSeleccion = new PanelSeleccion();
		contentPane.add(panelSeleccion, SELECCION);

		panelPersonajes = new PanelPersonajes();
		contentPane.add(panelPersonajes, PERSONAJES);

		panelInformacion = new PanelInformacion();
		contentPane.add(panelInformacion, INFORMACION);

		panelCombate = new PanelCombate();
		contentPane.add(panelCombate, COMBATE);

		panelRivales = new PanelRivales();
		contentPane.add(panelRivales, RIVALES);

		panelFinal = new PanelFinalModoHistoria();
		contentPane.add(panelFinal, FINAL);

		panelOpciones = new PanelOpciones();
		contentPane.add(panelOpciones, OPCIONES);

		btnSonido = new BotonJuego("🔊");
		btnSonido.setToolTipText("Activar o silenciar el sonido");
		btnSonido.setColor(Estilo.GRIS);
		btnSonido.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
		btnSonido.setMargin(new Insets(0, 0, 0, 0));
		btnSonido.setFocusable(false);
		btnSonido.setBounds(944, 8, 46, 40);
		getLayeredPane().add(btnSonido, JLayeredPane.PALETTE_LAYER);
	}

	public void mostrar(String pantalla) {
		CardLayout cartas = (CardLayout) contentPane.getLayout();
		cartas.show(contentPane, pantalla);
		if (pantalla.equals(MENU)) {
			Sonido.reproducir("/sonido/pantallaTitulo.wav");
		}
		if (pantalla.equals(SELECCION)) {
			Sonido.reproducir("/sonido/seleccionPj.wav");
		}
	}

	public PanelMenu getPanelMenu() {
		return panelMenu;
	}

	public PanelSeleccion getPanelSeleccion() {
		return panelSeleccion;
	}

	public PanelPersonajes getPanelPersonajes() {
		return panelPersonajes;
	}

	public PanelInformacion getPanelInformacion() {
		return panelInformacion;
	}

	public PanelCombate getPanelCombate() {
		return panelCombate;
	}

	public PanelRivales getPanelRivales() {
		return panelRivales;
	}

	public PanelFinalModoHistoria getPanelFinal() {
		return panelFinal;
	}

	public PanelOpciones getPanelOpciones() {
		return panelOpciones;
	}

	public JButton getBtnSonido() {
		return btnSonido;
	}
}


