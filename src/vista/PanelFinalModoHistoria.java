package vista;

import java.awt.Color;
import java.awt.Font;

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
	private JLabel lblTitulo, lblSubtitulo, lblRetrato, lblNombre, lblDesbloqueado;
	private JTextArea txtHistoria;
	private JButton btnMenu, btnOtraVez;

	public PanelFinalModoHistoria() {
		
		setBackground(new Color(25, 25, 40));
		setLayout(null);

		lblTitulo = new JLabel("¡CAMPEÓN DEL TORNEO!");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(new Color(255, 200, 0));
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 36));
		lblTitulo.setBounds(0, 20, 1000, 50);
		add(lblTitulo);

		lblRetrato = new JLabel("");
		lblRetrato.setBounds(60, 100, 220, 220);
		add(lblRetrato);

		lblNombre = new JLabel("NOMBRE");
		lblNombre.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombre.setForeground(Color.WHITE);
		lblNombre.setFont(new Font("Arial", Font.BOLD, 26));
		lblNombre.setBounds(40, 330, 260, 35);
		add(lblNombre);

		lblDesbloqueado = new JLabel("");
		lblDesbloqueado.setHorizontalAlignment(SwingConstants.CENTER);
		lblDesbloqueado.setForeground(new Color(40, 190, 70));
		lblDesbloqueado.setFont(new Font("Arial", Font.BOLD, 16));
		lblDesbloqueado.setBounds(40, 375, 260, 60);
		add(lblDesbloqueado);

		lblSubtitulo = new JLabel("FINAL DE LA HISTORIA");
		lblSubtitulo.setForeground(new Color(255, 200, 0));
		lblSubtitulo.setFont(new Font("Arial", Font.BOLD, 18));
		lblSubtitulo.setBounds(330, 100, 600, 25);
		add(lblSubtitulo);

		JScrollPane scrollHistoria = new JScrollPane();
		scrollHistoria.setBounds(330, 130, 610, 300);
		scrollHistoria.getViewport().setBackground(new Color(40, 40, 60));
		scrollHistoria.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(255, 200, 0), 2));
		add(scrollHistoria);

		txtHistoria = new JTextArea();
		txtHistoria.setEditable(false);
		txtHistoria.setLineWrap(true);
		txtHistoria.setWrapStyleWord(true);
		txtHistoria.setForeground(Color.WHITE);
		txtHistoria.setBackground(new Color(40, 40, 60));
		txtHistoria.setFont(new Font("Arial", Font.PLAIN, 20));
		txtHistoria.setMargin(new java.awt.Insets(15, 15, 15, 15));
		scrollHistoria.setViewportView(txtHistoria);

		btnMenu = new JButton("<< MENÚ");
		btnMenu.setToolTipText("Salir del modo historia y volver al menú (Esc)");
		btnMenu.setForeground(Color.WHITE);
		btnMenu.setBackground(new Color(200, 40, 40));
		btnMenu.setFont(new Font("Arial", Font.BOLD, 18));
		btnMenu.setFocusPainted(false);
		btnMenu.setBounds(30, 560, 200, 45);
		add(btnMenu);

		btnOtraVez = new JButton("JUGAR OTRA VEZ >>");
		btnOtraVez.setToolTipText("Volver a elegir luchador conservando los desbloqueados (Intro)");
		btnOtraVez.setForeground(Color.WHITE);
		btnOtraVez.setBackground(new Color(200, 40, 40));
		btnOtraVez.setFont(new Font("Arial", Font.BOLD, 18));
		btnOtraVez.setFocusPainted(false);
		btnOtraVez.setBounds(730, 560, 250, 45);
		add(btnOtraVez);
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
