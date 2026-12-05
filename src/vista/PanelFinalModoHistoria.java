package vista;

import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

import modelo.Luchador;

/**
 * Pantalla final del modo historia ("cinemática"): muestra al ganador,
 * el final de su historia y el personaje que se ha desbloqueado.
 */
public class PanelFinalModoHistoria extends JPanel {

	private static final long serialVersionUID = 1L;
	private JLabel lblSubtitulo, lblRetrato, lblDesbloqueado;
	private TextoJuego lblTitulo, lblNombre;
	private JTextArea txtHistoria;
	private BotonJuego btnMenu, btnOtraVez;

	public PanelFinalModoHistoria() {
		
		setBackground(Estilo.FONDO);
		setLayout(null);

		lblTitulo = new TextoJuego("¡CAMPEÓN DEL TORNEO!");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(Estilo.AMARILLO);
		lblTitulo.setFont(Estilo.titulo(56));
		lblTitulo.setBounds(0, 8, 1000, 76);
		add(lblTitulo);

		lblRetrato = new JLabel("");
		lblRetrato.setBounds(60, 105, 220, 220);
		add(lblRetrato);

		lblNombre = new TextoJuego("NOMBRE");
		lblNombre.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombre.setForeground(Color.WHITE);
		lblNombre.setFont(Estilo.titulo(34));
		lblNombre.setBounds(40, 326, 260, 46);
		add(lblNombre);

		lblDesbloqueado = new JLabel("");
		lblDesbloqueado.setHorizontalAlignment(SwingConstants.CENTER);
		lblDesbloqueado.setForeground(Estilo.VIDA);
		lblDesbloqueado.setFont(Estilo.titulo(20));
		lblDesbloqueado.setBounds(40, 375, 260, 60);
		add(lblDesbloqueado);

		lblSubtitulo = new JLabel("FINAL DE LA HISTORIA");
		lblSubtitulo.setForeground(Estilo.AMARILLO);
		lblSubtitulo.setFont(Estilo.titulo(24));
		lblSubtitulo.setBounds(350, 104, 580, 32);
		add(lblSubtitulo);

		JScrollPane scrollHistoria = new JScrollPane();
		scrollHistoria.setBounds(340, 140, 600, 285);
		scrollHistoria.setOpaque(false);
		scrollHistoria.getViewport().setOpaque(false);
		scrollHistoria.setBorder(null);
		add(scrollHistoria);

		txtHistoria = new JTextArea();
		txtHistoria.setEditable(false);
		txtHistoria.setLineWrap(true);
		txtHistoria.setWrapStyleWord(true);
		txtHistoria.setForeground(Color.WHITE);
		txtHistoria.setOpaque(false);
		txtHistoria.setFont(Estilo.texto(19));
		txtHistoria.setMargin(new java.awt.Insets(5, 10, 5, 10));
		scrollHistoria.setViewportView(txtHistoria);

		PanelOscuro panelHistoria = new PanelOscuro();
		panelHistoria.setBorde(Estilo.AMARILLO);
		panelHistoria.setBounds(325, 95, 630, 345);
		add(panelHistoria);

		PanelOscuro panelGanador = new PanelOscuro();
		panelGanador.setBounds(40, 95, 260, 345);
		add(panelGanador);

		btnMenu = new BotonJuego("<< MENÚ");
		btnMenu.setToolTipText("Salir del modo historia y volver al menú (Esc)");
		btnMenu.setColor(Estilo.GRIS);
		btnMenu.setBounds(30, 560, 200, 48);
		add(btnMenu);

		btnOtraVez = new BotonJuego("JUGAR OTRA VEZ >>");
		btnOtraVez.setToolTipText("Volver a elegir luchador conservando los desbloqueados (Intro)");
		btnOtraVez.setBounds(730, 560, 250, 48);
		add(btnOtraVez);

		JLabel lblFondo = new JLabel("");
		lblFondo.setBounds(0, 0, 1000, 620);
		Imagenes.ponerImagen(lblFondo, "/imagenes/fondoBossFinal.jpg");
		add(lblFondo);
	}

	//---Rellena la pantalla con el ganador y el personaje desbloqueado.--
	public void mostrar(Luchador ganador, Luchador desbloqueado) {
		lblRetrato.setIcon(Imagenes.retrato(ganador, 220, 220));
		lblNombre.setText(ganador.getNombre());
		txtHistoria.setText(ganador.getFinalHistoria());
		txtHistoria.setCaretPosition(0);

		if (desbloqueado != null) {
			lblDesbloqueado.setText("<html><center>¡NUEVO PERSONAJE!<br>" + desbloqueado.getNombre()
					+ " desbloqueado</center></html>");
		} else {
			lblDesbloqueado.setText("");
		}
	}

	public JButton getBtnMenu() {
		return btnMenu;
	}

	public JButton getBtnOtraVez() {
		return btnOtraVez;
	}
}

