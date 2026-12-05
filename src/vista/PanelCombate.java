package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.Insets;
import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.Timer;

import modelo.Accion;
import modelo.Luchador;

public class PanelCombate extends JPanel {

	private static final long serialVersionUID = 1L;
	private JLabel lblTitulo;
	private JLabel lblNombreJugador;
	private EtiquetaSprite lblRetratoJugador;
	private JLabel lblDefensaJugador;
	private JProgressBar barVidaJugador;
	private JProgressBar barEnergiaJugador;
	private JLabel lblNombreCpu;
	private EtiquetaSprite lblRetratoCpu;
	private JLabel lblDefensaCpu;
	private JProgressBar barVidaCpu;
	private JProgressBar barEnergiaCpu;
	private JLabel lblAccionCpu;
	private JButton btnAtacar;
	private JButton btnDefender;
	private JButton btnDescansar;
	private JTextArea txtRegistro;
	private JButton btnAbandonar;
	private JLabel lblResultado;
	private JTextArea txtResumen;
	private JButton btnNuevoCombate;
	private JButton btnMenu;
	private JLabel lblFondo;

	private Luchador jugadorActual;
	private Luchador cpuActual;
	private Timer temporizador;
	private Random random = new Random();

	public PanelCombate() {
		setBackground(new Color(25, 25, 40));
		setLayout(null);

		lblTitulo = new JLabel("COMBATE");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(new Color(255, 200, 0));
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
		lblTitulo.setBounds(0, 10, 1000, 35);
		add(lblTitulo);

		lblNombreJugador = new JLabel("JUGADOR");
		lblNombreJugador.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombreJugador.setForeground(Color.WHITE);
		lblNombreJugador.setFont(new Font("Arial", Font.BOLD, 22));
		lblNombreJugador.setBounds(40, 50, 300, 30);
		add(lblNombreJugador);

		lblRetratoJugador = new EtiquetaSprite();
		lblRetratoJugador.setHorizontalAlignment(SwingConstants.CENTER);
		lblRetratoJugador.setVerticalAlignment(SwingConstants.BOTTOM);
		lblRetratoJugador.setBounds(40, 80, 300, 200);
		add(lblRetratoJugador);

		barVidaJugador = new JProgressBar();
		barVidaJugador.setStringPainted(true);
		barVidaJugador.setFont(new Font("Arial", Font.BOLD, 15));
		barVidaJugador.setBounds(40, 285, 300, 28);
		add(barVidaJugador);

		barEnergiaJugador = new JProgressBar();
		barEnergiaJugador.setStringPainted(true);
		barEnergiaJugador.setFont(new Font("Arial", Font.BOLD, 15));
		barEnergiaJugador.setBounds(40, 320, 300, 28);
		add(barEnergiaJugador);

		lblNombreCpu = new JLabel("CPU");
		lblNombreCpu.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombreCpu.setForeground(Color.WHITE);
		lblNombreCpu.setFont(new Font("Arial", Font.BOLD, 22));
		lblNombreCpu.setBounds(660, 50, 300, 30);
		add(lblNombreCpu);

		lblRetratoCpu = new EtiquetaSprite();
		lblRetratoCpu.setEspejo(true);
		lblRetratoCpu.setHorizontalAlignment(SwingConstants.CENTER);
		lblRetratoCpu.setVerticalAlignment(SwingConstants.BOTTOM);
		lblRetratoCpu.setBounds(660, 80, 300, 200);
		add(lblRetratoCpu);

		barVidaCpu = new JProgressBar();
		barVidaCpu.setStringPainted(true);
		barVidaCpu.setFont(new Font("Arial", Font.BOLD, 15));
		barVidaCpu.setBounds(660, 285, 300, 28);
		add(barVidaCpu);

		barEnergiaCpu = new JProgressBar();
		barEnergiaCpu.setStringPainted(true);
		barEnergiaCpu.setFont(new Font("Arial", Font.BOLD, 15));
		barEnergiaCpu.setBounds(660, 320, 300, 28);
		add(barEnergiaCpu);

		JLabel lblVs = new JLabel("VS");
		lblVs.setHorizontalAlignment(SwingConstants.CENTER);
		lblVs.setForeground(new Color(200, 40, 40));
		lblVs.setFont(new Font("Arial", Font.BOLD, 60));
		lblVs.setBounds(400, 120, 200, 80);
		add(lblVs);

		lblAccionCpu = new JLabel("Elige tu acción");
		lblAccionCpu.setHorizontalAlignment(SwingConstants.CENTER);
		lblAccionCpu.setForeground(Color.WHITE);
		lblAccionCpu.setFont(new Font("Arial", Font.BOLD, 15));
		lblAccionCpu.setBounds(360, 220, 280, 25);
		add(lblAccionCpu);

		btnAtacar = new JButton("ATACAR (A)");
		btnAtacar.setToolTipText("Golpea según tu Potencia. Gasta energía.");
		btnAtacar.setForeground(Color.WHITE);
		btnAtacar.setBackground(new Color(200, 40, 40));
		btnAtacar.setFont(new Font("Arial", Font.BOLD, 18));
		btnAtacar.setFocusPainted(false);
		btnAtacar.setBounds(380, 260, 240, 42);
		add(btnAtacar);

		btnDefender = new JButton("DEFENDER (D)");
		btnDefender.setToolTipText("Bloquea según tu Velocidad. Gasta la mitad.");
		btnDefender.setForeground(Color.WHITE);
		btnDefender.setBackground(new Color(200, 40, 40));
		btnDefender.setFont(new Font("Arial", Font.BOLD, 18));
		btnDefender.setFocusPainted(false);
		btnDefender.setBounds(380, 310, 240, 42);
		add(btnDefender);

		btnDescansar = new JButton("DESCANSAR (S)");
		btnDescansar.setToolTipText("Recupera energía, pero quedas indefenso.");
		btnDescansar.setForeground(Color.WHITE);
		btnDescansar.setBackground(new Color(200, 40, 40));
		btnDescansar.setFont(new Font("Arial", Font.BOLD, 18));
		btnDescansar.setFocusPainted(false);
		btnDescansar.setBounds(380, 360, 240, 42);
		add(btnDescansar);

		lblResultado = new JLabel("¡VICTORIA!");
		lblResultado.setHorizontalAlignment(SwingConstants.CENTER);
		lblResultado.setForeground(new Color(40, 190, 70));
		lblResultado.setFont(new Font("Arial", Font.BOLD, 30));
		lblResultado.setVisible(false);
		lblResultado.setBounds(345, 212, 310, 40);
		add(lblResultado);

		txtResumen = new JTextArea();
		txtResumen.setText("Turnos jugados: 0\nDaño realizado: 0\nDaño recibido: 0\nDaño bloqueado: 0\nAtaques: 0   Defensas: 0   Descansos: 0\nAcciones fallidas por cansancio: 0");
		txtResumen.setEditable(false);
		txtResumen.setMargin(new Insets(3, 10, 3, 10));
		txtResumen.setForeground(Color.WHITE);
		txtResumen.setBackground(new Color(40, 40, 60));
		txtResumen.setFont(new Font("Arial", Font.PLAIN, 13));
		txtResumen.setVisible(false);
		txtResumen.setBounds(345, 257, 310, 108);
		add(txtResumen);

		btnNuevoCombate = new JButton("OTRA VEZ");
		btnNuevoCombate.setToolTipText("Elegir luchadores para otro combate (Intro)");
		btnNuevoCombate.setForeground(Color.WHITE);
		btnNuevoCombate.setBackground(new Color(200, 40, 40));
		btnNuevoCombate.setFont(new Font("Arial", Font.BOLD, 14));
		btnNuevoCombate.setFocusPainted(false);
		btnNuevoCombate.setVisible(false);
		btnNuevoCombate.setBounds(345, 372, 152, 40);
		add(btnNuevoCombate);

		btnMenu = new JButton("MENÚ");
		btnMenu.setToolTipText("Volver al menú principal");
		btnMenu.setForeground(Color.WHITE);
		btnMenu.setBackground(new Color(200, 40, 40));
		btnMenu.setFont(new Font("Arial", Font.BOLD, 14));
		btnMenu.setFocusPainted(false);
		btnMenu.setVisible(false);
		btnMenu.setBounds(503, 372, 152, 40);
		add(btnMenu);

		JScrollPane scrollRegistro = new JScrollPane();
		scrollRegistro.setBounds(40, 420, 920, 130);
		add(scrollRegistro);

		txtRegistro = new JTextArea();
		txtRegistro.setEditable(false);
		txtRegistro.setFont(new Font("Monospaced", Font.PLAIN, 14));
		scrollRegistro.setViewportView(txtRegistro);

		btnAbandonar = new JButton("<< ABANDONAR (Esc)");
		btnAbandonar.setToolTipText("Salir del combate");
		btnAbandonar.setForeground(Color.WHITE);
		btnAbandonar.setBackground(new Color(200, 40, 40));
		btnAbandonar.setFont(new Font("Arial", Font.BOLD, 18));
		btnAbandonar.setFocusPainted(false);
		btnAbandonar.setBounds(40, 560, 240, 45);
		add(btnAbandonar);

		lblDefensaJugador = new JLabel("DEFENSA");
		lblDefensaJugador.setHorizontalAlignment(SwingConstants.CENTER);
		lblDefensaJugador.setForeground(new Color(80, 200, 255));
		lblDefensaJugador.setFont(new Font("Arial", Font.BOLD, 26));
		lblDefensaJugador.setVisible(false);
		lblDefensaJugador.setBounds(40, 85, 300, 35);
		add(lblDefensaJugador);

		lblDefensaCpu = new JLabel("DEFENSA");
		lblDefensaCpu.setHorizontalAlignment(SwingConstants.CENTER);
		lblDefensaCpu.setForeground(new Color(80, 200, 255));
		lblDefensaCpu.setFont(new Font("Arial", Font.BOLD, 26));
		lblDefensaCpu.setVisible(false);
		lblDefensaCpu.setBounds(660, 85, 300, 35);
		add(lblDefensaCpu);

		lblFondo = new JLabel("");
		lblFondo.setBounds(0, 0, 1000, 620);
		add(lblFondo);
	}

	public void prepararCombate(Luchador jugador, Luchador cpu, String titulo, boolean esJefe) {
		lblTitulo.setText(titulo);
		if (esJefe) {
			lblTitulo.setForeground(new Color(255, 60, 60));
			setBackground(new Color(70, 15, 20)); // fondo rojo oscuro para el jefe final
			Imagenes.ponerImagen(lblFondo, "/imagenes/fondoBossFinal.jpg");
			Sonido.reproducir("/sonido/jefeFinalBison.wav");
		} else {
			lblTitulo.setForeground(new Color(255, 200, 0));
			setBackground(new Color(25, 25, 40));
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
		pararTemporizador();
		ponerPose(lblRetratoJugador, jugador, "idle");
		ponerPose(lblRetratoCpu, cpu, "idle");
		lblDefensaJugador.setVisible(false);
		lblDefensaCpu.setVisible(false);
		lblAccionCpu.setText("Elige tu acción");
		txtRegistro.setText("¡Comienza el combate! " + jugador.getNombre() + " contra " + cpu.getNombre() + "\n");
		setBotonesActivos(true);
		mostrarZonaResultado(false);
		actualizar(jugador, cpu);
	}

	public void actualizar(Luchador jugador, Luchador cpu) {
		ponerVida(barVidaJugador, jugador.getVida());
		ponerEnergia(barEnergiaJugador, jugador.getCansancio());
		ponerVida(barVidaCpu, cpu.getVida());
		ponerEnergia(barEnergiaCpu, cpu.getCansancio());
	}

	private void ponerVida(JProgressBar barra, int vida) {
		if (vida < 0) {
			vida = 0;
		}
		barra.setValue(vida);
		barra.setString("VIDA " + vida + " / 100");
		if (vida > 50) {
			barra.setForeground(new Color(40, 190, 70));
		} else if (vida > 25) {
			barra.setForeground(new Color(240, 170, 0));
		} else {
			barra.setForeground(new Color(220, 40, 40));
		}
	}

	private void ponerEnergia(JProgressBar barra, int energia) {
		barra.setValue(energia);
		barra.setString("ENERGÍA " + energia + " / 100");
		if (energia > 30) {
			barra.setForeground(new Color(50, 150, 255));
		} else {
			barra.setForeground(new Color(150, 90, 200));
		}
	}

	public void mostrarAccionCpu(Luchador cpu, Accion accion) {
		lblAccionCpu.setText(cpu.getNombre() + " " + accion.getTexto());
	}

	public void animarTurno(Accion accionJugador, Accion accionCpu) {
		pararTemporizador();
		ponerPose(lblRetratoJugador, jugadorActual, poseDe(jugadorActual, accionJugador));
		ponerPose(lblRetratoCpu, cpuActual, poseDe(cpuActual, accionCpu));
		lblDefensaJugador.setVisible(accionJugador == Accion.DEFENDER);
		lblDefensaCpu.setVisible(accionCpu == Accion.DEFENDER);

		temporizador = new Timer(1200, e -> volverAIdle());
		temporizador.setRepeats(false);
		temporizador.start();
	}

	private void volverAIdle() {
		ponerPose(lblRetratoJugador, jugadorActual, "idle");
		ponerPose(lblRetratoCpu, cpuActual, "idle");
		lblDefensaJugador.setVisible(false);
		lblDefensaCpu.setVisible(false);
	}

	private void pararTemporizador() {
		if (temporizador != null) {
			temporizador.stop();
		}
	}

	private String poseDe(Luchador luchador, Accion accion) {
		if (accion == Accion.ATACAR) {
			if (Imagenes.animacion(luchador, "ataque2", 300, 200) != null && random.nextBoolean()) {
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
		ImageIcon gif = Imagenes.animacion(luchador, pose, 300, 200);
		if (gif == null) {
			gif = Imagenes.animacion(luchador, "idle", 300, 200);
		}
		if (gif == null) {
			gif = Imagenes.retrato(luchador, 190, 190);
		}
		etiqueta.setIcon(gif);
	}

	public void anadirRegistro(String texto) {
		txtRegistro.append(texto);
		txtRegistro.setCaretPosition(txtRegistro.getText().length());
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
	}

	private void ponerDerrota(EtiquetaSprite etiqueta, Luchador luchador) {
		ImageIcon gif = Imagenes.animacion(luchador, "derrota", 300, 200);
		if (gif == null) {
			gif = Imagenes.retratoKO(luchador, 190, 190);
		}
		etiqueta.setIcon(gif);
	}

	public void mostrarResultado(boolean victoria, String resumen) {
		if (victoria) {
			lblResultado.setText("¡VICTORIA!");
			lblResultado.setForeground(new Color(40, 190, 70));
		} else {
			lblResultado.setText("DERROTA");
			lblResultado.setForeground(new Color(220, 40, 40));
		}
		txtResumen.setText(resumen);
		mostrarZonaResultado(true);
	}

	private void mostrarZonaResultado(boolean visible) {
		lblAccionCpu.setVisible(!visible);
		btnAtacar.setVisible(!visible);
		btnDefender.setVisible(!visible);
		btnDescansar.setVisible(!visible);
		btnAbandonar.setEnabled(!visible);

		lblResultado.setVisible(visible);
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


