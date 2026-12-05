package vista;

import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import modelo.Dificultad;

public class PanelOpciones extends JPanel {

	private static final long serialVersionUID = 1L;

	private BotonJuego btnBajarVolumen, btnSubirVolumen;
	private BarraJuego barVolumen;
	private BotonJuego btnFacil, btnNormal, btnDificil;
	private JLabel lblExplicacion;
	private BotonJuego btnVolver;

	public PanelOpciones() {
		setBackground(Estilo.FONDO);
		setLayout(null);

		TextoJuego lblTitulo = new TextoJuego("OPCIONES");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(Estilo.AMARILLO);
		lblTitulo.setFont(Estilo.titulo(40));
		lblTitulo.setBounds(0, 4, 1000, 54);
		add(lblTitulo);

		JLabel lblVolumen = new JLabel("VOLUMEN");
		lblVolumen.setForeground(Estilo.AMARILLO);
		lblVolumen.setFont(Estilo.titulo(26));
		lblVolumen.setBounds(240, 90, 520, 40);
		add(lblVolumen);

		btnBajarVolumen = new BotonJuego("-");
		btnBajarVolumen.setToolTipText("Bajar el volumen");
		btnBajarVolumen.setColor(Estilo.GRIS);
		btnBajarVolumen.setFont(Estilo.titulo(28));
		btnBajarVolumen.setBounds(240, 136, 60, 50);
		add(btnBajarVolumen);

		barVolumen = new BarraJuego();
		barVolumen.setForeground(Estilo.ENERGIA);
		barVolumen.setFont(Estilo.negrita(16));
		barVolumen.setBounds(315, 146, 370, 30);
		add(barVolumen);

		btnSubirVolumen = new BotonJuego("+");
		btnSubirVolumen.setToolTipText("Subir el volumen");
		btnSubirVolumen.setColor(Estilo.GRIS);
		btnSubirVolumen.setFont(Estilo.titulo(28));
		btnSubirVolumen.setBounds(700, 136, 60, 50);
		add(btnSubirVolumen);

		JLabel lblDificultad = new JLabel("DIFICULTAD");
		lblDificultad.setForeground(Estilo.AMARILLO);
		lblDificultad.setFont(Estilo.titulo(26));
		lblDificultad.setBounds(240, 215, 520, 40);
		add(lblDificultad);

		btnFacil = new BotonJuego("FÁCIL");
		btnFacil.setColor(Estilo.VERDE);
		btnFacil.setBounds(240, 262, 160, 56);
		add(btnFacil);

		btnNormal = new BotonJuego("NORMAL");
		btnNormal.setColor(Estilo.AZUL);
		btnNormal.setBounds(420, 262, 160, 56);
		add(btnNormal);

		btnDificil = new BotonJuego("DIFÍCIL");
		btnDificil.setColor(Estilo.ROJO);
		btnDificil.setBounds(600, 262, 160, 56);
		add(btnDificil);

		lblExplicacion = new JLabel("");
		lblExplicacion.setVerticalAlignment(SwingConstants.TOP);
		lblExplicacion.setForeground(Color.WHITE);
		lblExplicacion.setFont(Estilo.texto(17));
		lblExplicacion.setBounds(240, 336, 520, 150);
		add(lblExplicacion);

		PanelOscuro panelOpciones = new PanelOscuro();
		panelOpciones.setBounds(200, 70, 600, 440);
		add(panelOpciones);

		btnVolver = new BotonJuego("<< VOLVER (Esc)");
		btnVolver.setToolTipText("Volver al menú");
		btnVolver.setColor(Estilo.GRIS);
		btnVolver.setBounds(40, 560, 240, 48);
		add(btnVolver);

		JLabel lblFondo = new JLabel("");
		lblFondo.setBounds(0, 0, 1000, 620);
		Imagenes.ponerImagen(lblFondo, "/imagenes/fondoInformacion.jpg");
		add(lblFondo);
	}

	public void mostrarVolumen(int volumen) {
		barVolumen.setValue(volumen);
		barVolumen.setString(volumen + " %");
	}

	public void marcarDificultad(Dificultad dificultad) {
		btnFacil.setSeleccionado(dificultad == Dificultad.FACIL);
		btnNormal.setSeleccionado(dificultad == Dificultad.NORMAL);
		btnDificil.setSeleccionado(dificultad == Dificultad.DIFICIL);

		if (dificultad == Dificultad.FACIL) {
			lblExplicacion.setText("<html><b>FÁCIL</b><br>· La CPU elige sus acciones al azar.<br>"
					+ "· Tus golpes no fallan por cansancio: si te falta energía, salen más flojos.<br>"
					+ "· La CPU te quita un 25 % menos de vida.</html>");
		} else if (dificultad == Dificultad.NORMAL) {
			lblExplicacion.setText("<html><b>NORMAL</b><br>· La CPU piensa su jugada la mitad de los turnos "
					+ "y la otra mitad elige al azar.<br>· Si te falta energía, tu acción falla.<br>"
					+ "· La CPU te quita un 10 % menos de vida.</html>");
		} else {
			lblExplicacion.setText("<html><b>DIFÍCIL</b><br>· La CPU piensa su jugada todos los turnos: "
					+ "descansa cuando está cansada y se defiende de los golpes fuertes.<br>"
					+ "· Si te falta energía, tu acción falla.</html>");
		}
	}

	public JButton getBtnBajarVolumen() {
		return btnBajarVolumen;
	}

	public JButton getBtnSubirVolumen() {
		return btnSubirVolumen;
	}

	public JButton getBtnFacil() {
		return btnFacil;
	}

	public JButton getBtnNormal() {
		return btnNormal;
	}

	public JButton getBtnDificil() {
		return btnDificil;
	}

	public JButton getBtnVolver() {
		return btnVolver;
	}
}
