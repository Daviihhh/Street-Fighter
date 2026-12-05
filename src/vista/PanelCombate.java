package vista;

import java.awt.Color;
import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.Timer;

import modelo.Accion;
import modelo.Dificultad;
import modelo.Luchador;

public class PanelCombate extends JPanel {

	private static final long serialVersionUID = 1L;
	private TextoJuego lblTitulo;
	private TextoJuego lblNombreJugador;
	private EtiquetaSprite lblRetratoJugador;
	private TextoJuego lblDefensaJugador;
	private TextoJuego lblGolpeJugador;
	private BarraJuego barVidaJugador;
	private BarraJuego barEnergiaJugador;
	private TextoJuego lblNombreCpu;
	private EtiquetaSprite lblRetratoCpu;
	private TextoJuego lblDefensaCpu;
	private TextoJuego lblGolpeCpu;
	private BarraJuego barVidaCpu;
	private BarraJuego barEnergiaCpu;
	private TextoJuego lblAccionCpu;
	private BotonJuego btnAtacar;
	private BotonJuego btnDefender;
	private BotonJuego btnDescansar;
	private TextoJuego lblCosteAtacar;
	private TextoJuego lblCosteDefender;
	private TextoJuego lblCosteDescansar;
	private JLabel lblRegistro;
	private TextoJuego lblConsejo;
	private BotonJuego btnAbandonar;
	private TextoJuego lblResultado;
	private JLabel lblDetalle;
	private PanelOscuro panelResumen;
	private JTextArea txtResumen;
	private BotonJuego btnNuevoCombate;
	private BotonJuego btnMenu;
	private JLabel lblFondo;

	private Luchador jugadorActual;
	private Luchador cpuActual;
	private Accion accionJugador;
	private Accion accionCpu;
	private int vidaJugador;
	private int vidaCpu;
	private int energiaJugador;
	private int energiaCpu;
	private Dificultad dificultad = Dificultad.DIFICIL;
	private Timer temporizador;
	private Random random = new Random();

	public PanelCombate() {
		setBackground(Estilo.FONDO);
		setLayout(null);

		lblTitulo = new TextoJuego("COMBATE");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(Estilo.AMARILLO);
		lblTitulo.setFont(Estilo.titulo(22));
		lblTitulo.setBounds(300, 8, 400, 32);
		add(lblTitulo);

		lblNombreJugador = new TextoJuego("JUGADOR");
		lblNombreJugador.setFont(Estilo.titulo(28));
		lblNombreJugador.setBounds(36, 34, 380, 38);
		add(lblNombreJugador);

		barVidaJugador = new BarraJuego();
		barVidaJugador.setBounds(40, 74, 400, 26);
		add(barVidaJugador);

		barEnergiaJugador = new BarraJuego();
		barEnergiaJugador.setFont(Estilo.negrita(12));
		barEnergiaJugador.setBounds(40, 104, 400, 18);
		add(barEnergiaJugador);

		lblNombreCpu = new TextoJuego("CPU");
		lblNombreCpu.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNombreCpu.setFont(Estilo.titulo(28));
		lblNombreCpu.setBounds(546, 34, 380, 38);
		add(lblNombreCpu);

		barVidaCpu = new BarraJuego();
		barVidaCpu.setBounds(560, 74, 400, 26);
		add(barVidaCpu);

		barEnergiaCpu = new BarraJuego();
		barEnergiaCpu.setFont(Estilo.negrita(12));
		barEnergiaCpu.setBounds(560, 104, 400, 18);
		add(barEnergiaCpu);

		TextoJuego lblVs = new TextoJuego("VS");
		lblVs.setHorizontalAlignment(SwingConstants.CENTER);
		lblVs.setForeground(Estilo.ROJO);
		lblVs.setFont(Estilo.titulo(52));
		lblVs.setBounds(440, 44, 120, 76);
		add(lblVs);

		PanelOscuro panelMarcador = new PanelOscuro();
		panelMarcador.setBounds(20, 6, 960, 124);
		add(panelMarcador);

		lblAccionCpu = new TextoJuego("ELIGE TU ACCIÓN");
		lblAccionCpu.setHorizontalAlignment(SwingConstants.CENTER);
		lblAccionCpu.setForeground(Estilo.AMARILLO);
		lblAccionCpu.setFont(Estilo.titulo(26));
		lblAccionCpu.setBounds(250, 136, 500, 40);
		add(lblAccionCpu);

		lblDefensaJugador = new TextoJuego("DEFENSA");
		lblDefensaJugador.setHorizontalAlignment(SwingConstants.CENTER);
		lblDefensaJugador.setForeground(Estilo.ENERGIA);
		lblDefensaJugador.setFont(Estilo.titulo(30));
		lblDefensaJugador.setVisible(false);
		lblDefensaJugador.setBounds(40, 176, 400, 44);
		add(lblDefensaJugador);

		lblDefensaCpu = new TextoJuego("DEFENSA");
		lblDefensaCpu.setHorizontalAlignment(SwingConstants.CENTER);
		lblDefensaCpu.setForeground(Estilo.ENERGIA);
		lblDefensaCpu.setFont(Estilo.titulo(30));
		lblDefensaCpu.setVisible(false);
		lblDefensaCpu.setBounds(560, 176, 400, 44);
		add(lblDefensaCpu);

		lblGolpeJugador = new TextoJuego("");
		lblGolpeJugador.setHorizontalAlignment(SwingConstants.CENTER);
		lblGolpeJugador.setFont(Estilo.titulo(44));
		lblGolpeJugador.setBounds(40, 216, 400, 60);
		add(lblGolpeJugador);

		lblGolpeCpu = new TextoJuego("");
		lblGolpeCpu.setHorizontalAlignment(SwingConstants.CENTER);
		lblGolpeCpu.setFont(Estilo.titulo(44));
		lblGolpeCpu.setBounds(560, 216, 400, 60);
		add(lblGolpeCpu);

		lblResultado = new TextoJuego("¡VICTORIA!");
		lblResultado.setHorizontalAlignment(SwingConstants.CENTER);
		lblResultado.setForeground(Estilo.VIDA);
		lblResultado.setFont(Estilo.titulo(64));
		lblResultado.setVisible(false);
		lblResultado.setBounds(250, 160, 500, 84);
		add(lblResultado);

		lblDetalle = new JLabel("");
		lblDetalle.setHorizontalAlignment(SwingConstants.CENTER);
		lblDetalle.setForeground(Estilo.AMARILLO);
		lblDetalle.setFont(Estilo.negrita(15));
		lblDetalle.setVisible(false);
		lblDetalle.setBounds(310, 254, 380, 44);
		add(lblDetalle);

		txtResumen = new JTextArea();
		txtResumen.setText("Turnos jugados: 0\nDaño realizado: 0\nDaño recibido: 0\nDaño bloqueado: 0\nAtaques: 0   Defensas: 0   Descansos: 0\nAcciones fallidas por cansancio: 0");
		txtResumen.setEditable(false);
		txtResumen.setOpaque(false);
		txtResumen.setForeground(Color.WHITE);
		txtResumen.setFont(Estilo.texto(14));
		txtResumen.setBounds(320, 302, 360, 126);
		add(txtResumen);

		panelResumen = new PanelOscuro();
		panelResumen.setBorde(Estilo.AMARILLO);
		panelResumen.setVisible(false);
		panelResumen.setBounds(300, 246, 400, 190);
		add(panelResumen);

		btnNuevoCombate = new BotonJuego("OTRA VEZ");
		btnNuevoCombate.setToolTipText("Continuar (Intro)");
		btnNuevoCombate.setVisible(false);
		btnNuevoCombate.setBounds(300, 444, 195, 46);
		add(btnNuevoCombate);

		btnMenu = new BotonJuego("MENÚ");
		btnMenu.setToolTipText("Volver al menú principal");
		btnMenu.setColor(Estilo.GRIS);
		btnMenu.setVisible(false);
		btnMenu.setBounds(505, 444, 195, 46);
		add(btnMenu);

		lblRetratoJugador = new EtiquetaSprite();
		lblRetratoJugador.setHorizontalAlignment(SwingConstants.CENTER);
		lblRetratoJugador.setVerticalAlignment(SwingConstants.BOTTOM);
		lblRetratoJugador.setBounds(40, 150, 400, 260);
		add(lblRetratoJugador);

		lblRetratoCpu = new EtiquetaSprite();
		lblRetratoCpu.setEspejo(true);
		lblRetratoCpu.setHorizontalAlignment(SwingConstants.CENTER);
		lblRetratoCpu.setVerticalAlignment(SwingConstants.BOTTOM);
		lblRetratoCpu.setBounds(560, 150, 400, 260);
		add(lblRetratoCpu);

		btnAtacar = new BotonJuego("ATACAR (A)");
		btnAtacar.setToolTipText("Golpea según tu Potencia. Gasta energía.");
		btnAtacar.setBounds(170, 418, 210, 50);
		add(btnAtacar);

		btnDefender = new BotonJuego("DEFENDER (D)");
		btnDefender.setToolTipText("Bloquea según tu Velocidad. Gasta la mitad.");
		btnDefender.setColor(Estilo.AZUL);
		btnDefender.setBounds(395, 418, 210, 50);
		add(btnDefender);

		btnDescansar = new BotonJuego("DESCANSAR (S)");
		btnDescansar.setToolTipText("Recupera energía, pero quedas indefenso.");
		btnDescansar.setColor(Estilo.VERDE);
		btnDescansar.setBounds(620, 418, 210, 50);
		add(btnDescansar);

		lblCosteAtacar = new TextoJuego("");
		lblCosteAtacar.setHorizontalAlignment(SwingConstants.CENTER);
		lblCosteAtacar.setFont(Estilo.negrita(14));
		lblCosteAtacar.setBounds(170, 468, 210, 22);
		add(lblCosteAtacar);

		lblCosteDefender = new TextoJuego("");
		lblCosteDefender.setHorizontalAlignment(SwingConstants.CENTER);
		lblCosteDefender.setFont(Estilo.negrita(14));
		lblCosteDefender.setBounds(395, 468, 210, 22);
		add(lblCosteDefender);

		lblCosteDescansar = new TextoJuego("");
		lblCosteDescansar.setHorizontalAlignment(SwingConstants.CENTER);
		lblCosteDescansar.setFont(Estilo.negrita(14));
		lblCosteDescansar.setBounds(620, 468, 210, 22);
		add(lblCosteDescansar);

		lblRegistro = new JLabel("");
		lblRegistro.setHorizontalAlignment(SwingConstants.CENTER);
		lblRegistro.setForeground(Color.WHITE);
		lblRegistro.setFont(Estilo.texto(14));
		lblRegistro.setBounds(55, 498, 890, 56);
		add(lblRegistro);

		PanelOscuro panelRegistro = new PanelOscuro();
		panelRegistro.setBounds(40, 494, 920, 64);
		add(panelRegistro);

		btnAbandonar = new BotonJuego("<< ABANDONAR (Esc)");
		btnAbandonar.setToolTipText("Salir del combate");
		btnAbandonar.setColor(Estilo.GRIS);
		btnAbandonar.setFont(Estilo.titulo(18));
		btnAbandonar.setBounds(40, 566, 220, 44);
		add(btnAbandonar);

		lblConsejo = new TextoJuego("");
		lblConsejo.setHorizontalAlignment(SwingConstants.RIGHT);
		lblConsejo.setForeground(Estilo.AMARILLO);
		lblConsejo.setFont(Estilo.negrita(15));
		lblConsejo.setBounds(270, 570, 690, 36);
		add(lblConsejo);

		lblFondo = new JLabel("");
		lblFondo.setBounds(0, 0, 1000, 620);
		add(lblFondo);
	}

	@Override
	public boolean isOptimizedDrawingEnabled() {
		return false;
	}

	public void prepararCombate(Luchador jugador, Luchador cpu, String titulo, boolean esJefe) {
		lblTitulo.setText(titulo);
		if (esJefe) {
			lblTitulo.setForeground(new Color(255, 60, 60));
			setBackground(new Color(70, 15, 20)); // fondo rojo oscuro para el jefe final
			Imagenes.ponerImagen(lblFondo, "/imagenes/fondoBossFinal.jpg");
			Sonido.reproducir("/sonido/jefeFinalBison.wav");
		} else {
			lblTitulo.setForeground(Estilo.AMARILLO);
			setBackground(Estilo.FONDO);
			int numero = (int) (Math.random() * 6) + 1;
			Imagenes.ponerImagen(lblFondo, "/imagenes/fondo" + numero + ".jpg");
			Sonido.reproducir("/sonido/combate.wav");
		}
		lblNombreJugador.setText(jugador.getNombre() + " (TÚ)");
		lblNombreJugador.setForeground(Color.WHITE);
		lblNombreCpu.setText(cpu.getNombre() + " (CPU)");
		lblNombreCpu.setForeground(Color.WHITE);
		jugadorActual = jugador;
		cpuActual = cpu;
		accionJugador = null;
		accionCpu = null;
		pararTemporizador();
		ponerPose(lblRetratoJugador, jugador, "idle");
		ponerPose(lblRetratoCpu, cpu, "idle");
		lblDefensaJugador.setVisible(false);
		lblDefensaCpu.setVisible(false);
		lblGolpeJugador.setText("");
		lblGolpeCpu.setText("");
		lblAccionCpu.setText("ELIGE TU ACCIÓN");
		lblRegistro.setText("¡Comienza el combate! " + jugador.getNombre() + " contra " + cpu.getNombre());
		setBotonesActivos(true);
		mostrarZonaResultado(false);
		actualizar(jugador, cpu);
	}

	public void actualizar(Luchador jugador, Luchador cpu) {
		if (accionJugador != null) {
			mostrarCambio(lblGolpeJugador, accionJugador, vidaJugador - jugador.getVida(), jugador.getCansancio() - energiaJugador);
			mostrarCambio(lblGolpeCpu, accionCpu, vidaCpu - cpu.getVida(), cpu.getCansancio() - energiaCpu);
		}
		vidaJugador = jugador.getVida();
		vidaCpu = cpu.getVida();
		energiaJugador = jugador.getCansancio();
		energiaCpu = cpu.getCansancio();

		ponerVida(barVidaJugador, jugador.getVida());
		ponerEnergia(barEnergiaJugador, jugador.getCansancio());
		ponerVida(barVidaCpu, cpu.getVida());
		ponerEnergia(barEnergiaCpu, cpu.getCansancio());
		ponerCostes(jugador);
		ponerConsejo(jugador, cpu);
	}

	private void ponerVida(BarraJuego barra, int vida) {
		if (vida < 0) {
			vida = 0;
		}
		barra.setValue(vida);
		barra.setString("VIDA " + vida + " / 100");
		if (vida > 50) {
			barra.setForeground(Estilo.VIDA);
		} else if (vida > 25) {
			barra.setForeground(new Color(240, 170, 0));
		} else {
			barra.setForeground(Estilo.ROJO);
		}
	}

	private void ponerEnergia(BarraJuego barra, int energia) {
		barra.setValue(energia);
		barra.setString("ENERGÍA " + energia + " / 100");
		if (energia > 30) {
			barra.setForeground(Estilo.ENERGIA);
		} else {
			barra.setForeground(new Color(150, 90, 200));
		}
	}

	private void ponerCostes(Luchador jugador) {
		int potencia = jugador.getPotencia();
		int defensa = (jugador.getVelocidad() + 1) / 2;
		int fisico = jugador.getFisico();

		ponerCoste(lblCosteAtacar, (potencia + 1) / 2 + "-" + potencia, jugador.getCansancio() < potencia);
		ponerCoste(lblCosteDefender, (defensa + 1) / 2 + "-" + defensa, jugador.getCansancio() < defensa);
		lblCosteDescansar.setText("Recupera " + (fisico + 1) / 2 + "-" + fisico + " de energía");
	}

	private void ponerCoste(TextoJuego etiqueta, String rango, boolean puedeFallar) {
		if (puedeFallar && dificultad == Dificultad.FACIL) {
			etiqueta.setText("Poca energía: golpe flojo");
			etiqueta.setForeground(Estilo.AVISO);
		} else if (puedeFallar) {
			etiqueta.setText("¡Puede fallar! Gasta " + rango);
			etiqueta.setForeground(Estilo.AVISO);
		} else {
			etiqueta.setText("Gasta " + rango + " de energía");
			etiqueta.setForeground(Color.WHITE);
		}
	}

	private void ponerConsejo(Luchador jugador, Luchador cpu) {
		if (dificultad == Dificultad.FACIL) {
			lblConsejo.setText("Modo fácil: la CPU elige al azar y te pega un 25 % menos.");
		} else if (cpu.getCansancio() < cpu.getPotencia()) {
			lblConsejo.setText("La CPU está cansada y suele descansar: ¡buen momento para atacar!");
		} else if (jugador.getCansancio() < jugador.getPotencia()) {
			lblConsejo.setText("Tienes poca energía: descansa o defiéndete.");
		} else {
			lblConsejo.setText("La CPU tiene energía y seguramente ataque: defenderte es buena idea.");
		}
	}

	private void mostrarCambio(TextoJuego etiqueta, Accion accion, int danio, int energia) {
		String texto = "";
		etiqueta.setForeground(Estilo.ENERGIA);
		if (accion != Accion.DESCANSAR && energia == 0) {
			texto = "¡FALLO! ";
			etiqueta.setForeground(Estilo.AVISO);
		}
		if (accion == Accion.DESCANSAR && energia > 0) {
			texto = "+" + energia + " ENERGÍA ";
		}
		if (danio > 0) {
			texto = texto + "-" + danio;
			etiqueta.setForeground(Estilo.ROJO);
		}
		etiqueta.setText(texto.trim());
	}

	public void setDificultad(Dificultad dificultad) {
		this.dificultad = dificultad;
	}

	public void mostrarAccionCpu(Luchador cpu, Accion accion) {
		lblAccionCpu.setText((cpu.getNombre() + " " + accion.getTexto()).toUpperCase());
	}

	public void animarTurno(Accion accionJugador, Accion accionCpu) {
		pararTemporizador();
		this.accionJugador = accionJugador;
		this.accionCpu = accionCpu;
		ponerPose(lblRetratoJugador, jugadorActual, poseDe(jugadorActual, accionJugador));
		ponerPose(lblRetratoCpu, cpuActual, poseDe(cpuActual, accionCpu));
		lblDefensaJugador.setVisible(accionJugador == Accion.DEFENDER);
		lblDefensaCpu.setVisible(accionCpu == Accion.DEFENDER);

		temporizador = new Timer(1300, e -> volverAIdle());
		temporizador.setRepeats(false);
		temporizador.start();
	}

	private void volverAIdle() {
		ponerPose(lblRetratoJugador, jugadorActual, "idle");
		ponerPose(lblRetratoCpu, cpuActual, "idle");
		lblDefensaJugador.setVisible(false);
		lblDefensaCpu.setVisible(false);
		lblGolpeJugador.setText("");
		lblGolpeCpu.setText("");
	}

	private void pararTemporizador() {
		if (temporizador != null) {
			temporizador.stop();
		}
	}

	private String poseDe(Luchador luchador, Accion accion) {
		if (accion == Accion.ATACAR) {
			if (Imagenes.animacion(luchador, "ataque2", 400, 260) != null && random.nextBoolean()) {
				return "ataque2";
			}
			return "ataque";
		}
		if (accion == Accion.DEFENDER) {
			return "defensa";
		}
		return "idle";
	}

	private void ponerPose(EtiquetaSprite etiqueta, Luchador luchador, String pose) {
		ImageIcon gif = Imagenes.animacion(luchador, pose, 400, 260);
		if (gif == null) {
			gif = Imagenes.animacion(luchador, "idle", 400, 260);
		}
		if (gif == null) {
			gif = Imagenes.retrato(luchador, 190, 190);
		}
		etiqueta.setIcon(gif);
	}

	public void anadirRegistro(String texto) {
		String limpio = texto.trim().replace("---", "").replace("\n", "   ·   ");
		lblRegistro.setText("<html><center>" + limpio + "</center></html>");
	}

	public void mostrarKO(Luchador jugador, Luchador cpu) {
		pararTemporizador();
		lblDefensaJugador.setVisible(false);
		lblDefensaCpu.setVisible(false);
		ponerPose(lblRetratoJugador, jugador, "idle");
		ponerPose(lblRetratoCpu, cpu, "idle");
		if (jugador.estaMuerto()) {
			ponerDerrota(lblRetratoJugador, jugador);
			lblNombreJugador.setForeground(Color.GRAY);
		}
		if (cpu.estaMuerto()) {
			ponerDerrota(lblRetratoCpu, cpu);
			lblNombreCpu.setForeground(Color.GRAY);
		}
		lblAccionCpu.setText("K.O.");
		lblConsejo.setText("");
	}

	private void ponerDerrota(EtiquetaSprite etiqueta, Luchador luchador) {
		ImageIcon gif = Imagenes.animacion(luchador, "derrota", 400, 260);
		if (gif == null) {
			gif = Imagenes.retratoKO(luchador, 190, 190);
		}
		etiqueta.setIcon(gif);
	}

	public void mostrarResultado(boolean victoria, String detalle, String resumen, String textoSeguir) {
		if (victoria) {
			lblResultado.setText("¡VICTORIA!");
			lblResultado.setForeground(Estilo.VIDA);
		} else {
			lblResultado.setText("DERROTA");
			lblResultado.setForeground(Estilo.ROJO);
		}
		lblDetalle.setText("<html><center>" + detalle.replace("\n", "<br>") + "</center></html>");
		txtResumen.setText(resumen);
		btnNuevoCombate.setText(textoSeguir);
		mostrarZonaResultado(true);
	}

	private void mostrarZonaResultado(boolean visible) {
		lblAccionCpu.setVisible(!visible);
		btnAtacar.setVisible(!visible);
		btnDefender.setVisible(!visible);
		btnDescansar.setVisible(!visible);
		lblCosteAtacar.setVisible(!visible);
		lblCosteDefender.setVisible(!visible);
		lblCosteDescansar.setVisible(!visible);
		btnAbandonar.setEnabled(!visible);

		lblResultado.setVisible(visible);
		lblDetalle.setVisible(visible);
		panelResumen.setVisible(visible);
		txtResumen.setVisible(visible);
		btnNuevoCombate.setVisible(visible);
		btnMenu.setVisible(visible);
	}

	public void setBotonesActivos(boolean activos) {
		btnAtacar.setEnabled(activos);
		btnDefender.setEnabled(activos);
		btnDescansar.setEnabled(activos);
	}

	public JButton getBtnAtacar() {
		return btnAtacar;
	}

	public JButton getBtnDefender() {
		return btnDefender;
	}

	public JButton getBtnDescansar() {
		return btnDescansar;
	}

	public JButton getBtnAbandonar() {
		return btnAbandonar;
	}

	public JButton getBtnNuevoCombate() {
		return btnNuevoCombate;
	}

	public JButton getBtnMenu() {
		return btnMenu;
	}
}

