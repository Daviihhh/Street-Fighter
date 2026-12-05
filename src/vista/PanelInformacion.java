package vista;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

public class PanelInformacion extends JPanel {

	private static final long serialVersionUID = 1L;
	private static final int ANCHO_TARJETA = 895;

	private JPanel panelContenido;
	private int siguienteY = 0; // dónde se coloca la siguiente tarjeta
	private BotonJuego btnVolver;

	public PanelInformacion() {
		setBackground(Estilo.FONDO);
		setLayout(null);

		TextoJuego lblTitulo = new TextoJuego("INFORMACIÓN Y AYUDA");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(Estilo.AMARILLO);
		lblTitulo.setFont(Estilo.titulo(40));
		lblTitulo.setBounds(0, 4, 1000, 54);
		add(lblTitulo);

		// Las tarjetas van una debajo de otra dentro de una zona con scroll
		panelContenido = new JPanel();
		panelContenido.setOpaque(false);
		panelContenido.setLayout(null);

		JScrollPane scrollContenido = new JScrollPane(panelContenido);
		scrollContenido.setBorder(null);
		scrollContenido.setOpaque(false);
		scrollContenido.getViewport().setOpaque(false);
		scrollContenido.getVerticalScrollBar().setUnitIncrement(20);
		scrollContenido.setBounds(40, 70, 920, 475);
		add(scrollContenido);

		crearTarjeta("MODO HISTORIA",
				"<p>Elige un luchador y gana el torneo. Al principio solo puedes elegir a los cinco primeros: "
				+ "<b>Ryu, Ken, Guile, Chun-Li y Honda</b>.</p><br>"
				+ "<p>· Te enfrentarás uno a uno a <b>cinco rivales aleatorios</b>. "
				+ "El <b>sexto combate</b> es contra el jefe final, <b>M.Bison</b>.</p>"
				+ "<p>· Antes de cada combate tu luchador vuelve a tener 100 de vida y 100 de energía.</p>"
				+ "<p>· Cada rival que derrotas queda <b>desbloqueado</b> para elegirlo en esta partida.</p>"
				+ "<p>· Si pierdes un combate, vuelves atrás: puedes elegir otro luchador (de los iniciales o de "
				+ "los desbloqueados), pero la cuenta de rivales <b>empieza de cero</b>.</p>"
				+ "<p>· Si derrotas a M.Bison verás <b>el final de la historia</b> de tu luchador.</p>"
				+ "<p>· Al salir del modo historia, los personajes desbloqueados se vuelven a bloquear.</p>");

		crearTarjeta(" MODO ENFRENTAMIENTO",
				"<p>Combate de entrenamiento 1 contra 1. Primero eliges <b>tu luchador</b> y después "
				+ "<b>el rival</b> de la CPU, de entre todos los personajes. Al terminar la pelea vuelves al menú principal.</p>");

		crearTarjeta("PERSONAJES",
				"<p>Consulta la ficha de los <b>15 luchadores </b> y sus atributos:</p><br>"
				+ "<p>· <b>Potencia</b>: la fuerza de tus ataques.</p>"
				+ "<p>· <b>Velocidad</b>: lo bien que bloqueas los golpes.</p>"
				+ "<p>· <b>Físico</b>: cuánta energía recuperas al descansar.</p>");

		crearTarjeta("REGLAS DE LOS COMBATES",
				"<p>Los dos luchadores empiezan con <b>100 de vida</b> y <b>100 de energía</b>. "
				+ "En cada turno tú eliges una acción y la CPU elige la suya a la vez.</p>"
				+ "<p>Cada acción saca un valor al azar entre el <b>50% y el 100%</b> de su atributo.</p><br>"
				+ "<p>· <b>ATACAR</b>: golpeas según tu Potencia. Gastas tanta energía como fuerza tenga el golpe.</p>"
				+ "<p>· <b>DEFENDER</b>: bloqueas según tu Velocidad y gastas la mitad, redondeando hacia arriba "
				+ "(si defiendes con 25, gastas 13).</p>"
				+ "<p>· <b>DESCANSAR</b>: recuperas energía según tu Físico, pero quedas indefenso.</p><br>"
				+ "<p>Si no tienes energía suficiente para atacar o defender, <b>el movimiento falla</b> "
				+ "y pierdes el turno.</p>"
				+ "<p>El combate acaba cuando un luchador llega a <b>0 de vida</b> (su retrato aparece tachado con "
				+ "K.O.) o cuando abandonas. Si los dos caen en el mismo turno, gana <b>el que pegó más fuerte</b>.</p>");

		crearTarjeta("¿QUÉ PASA EN CADA TURNO?",
				"<table cellpadding='5' border='0'>"
				+ "<tr><td></td><td><b>CPU ATACA</b></td><td><b>CPU DEFIENDE</b></td><td><b>CPU DESCANSA</b></td></tr>"
				+ "<tr><td><b>TÚ ATACAS</b></td><td>Os golpeáis los dos</td>"
				+ "<td>Recibe tu ataque menos su defensa</td><td>Recibe tu golpe entero</td></tr>"
				+ "<tr><td><b>TÚ DEFIENDES</b></td><td>Recibes su ataque menos tu defensa</td>"
				+ "<td>No pasa nada</td><td>No pasa nada</td></tr>"
				+ "<tr><td><b>TÚ DESCANSAS</b></td><td>Recibes su golpe entero</td>"
				+ "<td>No pasa nada</td><td>No pasa nada</td></tr>"
				+ "</table>"
				+ "<p>Si la defensa es igual o mayor que el ataque, el golpe queda parado por completo.</p>");

		crearTarjeta("ESTRATEGIA",
				"<p>· Vigila tu energía: si se pone <b>morada</b> (menos de 30) tus ataques pueden fallar.</p>"
				+ "<p>· La barra de vida pasa de <b>verde</b> a <b>naranja</b> y a <b>rojo</b>: "
				+ "en rojo, mejor defender que descansar.</p>"
				+ "<p>· Descansa cuando vayas sobrado de vida, no cuando estés a punto de caer.</p>"
				+ "<p>· Defender gasta la mitad que atacar: úsalo contra rivales con mucha Potencia.</p>"
				+ "<p>· Los luchadores con mucha Potencia pegan fuerte, pero se cansan antes.</p>"
				+ "<p>· En el modo historia guarda fuerzas para el sexto combate: <b>M.Bison</b> "
				+ "tiene buenos atributos en todo.</p>");

		crearTarjeta("DIFICULTAD",
				"<p>Se elige en <b>OPCIONES</b>, desde el menú principal.</p><br>"
				+ "<p>· <b>FÁCIL</b>: la CPU elige al azar, tus golpes no fallan por cansancio (si te falta energía salen más flojos) "
				+ "y la CPU te quita un 25% menos de vida.</p>"
				+ "<p>· <b>NORMAL</b>: la CPU piensa su jugada la mitad de los turnos y te quita un 10% menos de vida.</p>"
				+ "<p>· <b>DIFÍCIL</b>: la CPU piensa su jugada todos los turnos.</p>");

		crearTarjeta("CONTROLES",
				"<table cellpadding='4'>"
				+ "<tr><td><b>A</b></td><td>Atacar</td></tr>"
				+ "<tr><td><b>D</b></td><td>Defender</td></tr>"
				+ "<tr><td><b>S</b></td><td>Descansar</td></tr>"
				+ "<tr><td><b>ENTER</b></td><td>Empezar el combate desde la selección</td></tr>"
				+ "<tr><td><b>ESC</b></td><td>Volver al menú / abandonar el combate</td></tr>"
				+ "<tr><td><b>RATÓN</b></td><td>Pulsar botones y elegir en las listas</td></tr>"
				+ "</table>");

		panelContenido.setPreferredSize(new Dimension(ANCHO_TARJETA, siguienteY));

		btnVolver = new BotonJuego("<< VOLVER (Esc)");
		btnVolver.setToolTipText("Volver al menú");
		btnVolver.setColor(Estilo.GRIS);
		btnVolver.setBounds(40, 560, 240, 48);
		add(btnVolver);
		JLabel lblFondoMenu = new JLabel("");
		lblFondoMenu.setBounds(0, 0, 1000, 620);
		Imagenes.ponerImagen(lblFondoMenu, "/imagenes/fondoInformacion.jpg");
		add(lblFondoMenu);
	}

	// Crea una tarjeta con título amarillo, línea roja y el texto debajo.
	// El texto va en HTML para poder poner negritas, listas y tablas.
	// La altura de la tarjeta se ajusta sola al texto que lleva.
	private void crearTarjeta(String titulo, String textoHtml) {
		// Las palabras en negrita salen en amarillo
		String texto = textoHtml.replace("<b>", "<b style='color:#FFC800'>");

		JLabel lblTexto = new JLabel("<html><body style='width:660px; color:white'>" + texto + "</body></html>");
		lblTexto.setFont(Estilo.texto(15));
		lblTexto.setVerticalAlignment(SwingConstants.TOP);
		int altoTexto = lblTexto.getPreferredSize().height;
		lblTexto.setBounds(15, 52, ANCHO_TARJETA - 30, altoTexto);

		PanelOscuro tarjeta = new PanelOscuro();
		tarjeta.setBackground(new Color(10, 10, 20, 215));
		tarjeta.setBorde(Estilo.ROJO);
		tarjeta.setBounds(0, siguienteY, ANCHO_TARJETA, 52 + altoTexto + 15);
		panelContenido.add(tarjeta);

		JLabel lblTitulo = new JLabel(titulo);
		lblTitulo.setForeground(Estilo.AMARILLO);
		lblTitulo.setFont(Estilo.titulo(24));
		lblTitulo.setBounds(15, 10, ANCHO_TARJETA - 30, 28);
		tarjeta.add(lblTitulo);

		JPanel linea = new JPanel();
		linea.setBackground(Estilo.ROJO);
		linea.setBounds(15, 40, ANCHO_TARJETA - 30, 3);
		tarjeta.add(linea);

		tarjeta.add(lblTexto);

		siguienteY = siguienteY + tarjeta.getHeight() + 15;
	}

	public JButton getBtnVolver() {
		return btnVolver;
	}
}

