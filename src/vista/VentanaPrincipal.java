package vista;

import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class VentanaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	public static final String SELECCION = "seleccion";
	public static final String COMBATE = "combate";

	private JPanel contentPane;
	private PanelSeleccion panelSeleccion;
	private PanelCombate panelCombate;

	public VentanaPrincipal() {
		setTitle("Street Fighter - Simulador");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(false);
		setBounds(100, 100, 1016, 659);

		contentPane = new JPanel();
		contentPane.setLayout(new CardLayout(0, 0));
		setContentPane(contentPane);

		panelSeleccion = new PanelSeleccion();
		contentPane.add(panelSeleccion, "seleccion");

		panelCombate = new PanelCombate();
		contentPane.add(panelCombate, "combate");
	}

	public void mostrar(String pantalla) {
		CardLayout cartas = (CardLayout) contentPane.getLayout();
		cartas.show(contentPane, pantalla);
	}

	public PanelSeleccion getPanelSeleccion() {
		return panelSeleccion;
	}

	public PanelCombate getPanelCombate() {
		return panelCombate;
	}
}
