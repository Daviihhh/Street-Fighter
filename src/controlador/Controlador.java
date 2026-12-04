package controlador;

import java.awt.event.KeyEvent;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import modelo.Accion;
import modelo.Combate;
import modelo.ListaPersonajes;
import modelo.Luchador;
import vista.PanelCombate;
import vista.PanelInformacion;
import vista.PanelMenu;
import vista.PanelPersonajes;
import vista.PanelSeleccion;
import vista.VentanaPrincipal;

public class Controlador {
	private VentanaPrincipal ventana;
	private List<Luchador> personajes;
	private Combate combate;

	private boolean eligiendoRival;
	private Luchador seleccionado;
	private Luchador luchadorJugador;

	public Controlador() {
		personajes = ListaPersonajes.crearTodos();
		ventana = new VentanaPrincipal();
		ventana.setLocationRelativeTo(null); // mantenemos en el centro

		configurarMenu();
		configurarSeleccion();
		configurarPersonajes();
		configurarInformacion();
		configurarCombate();

		eligiendoRival = false;
		ventana.mostrar(VentanaPrincipal.MENU);
		ventana.setVisible(true);
	}

	// ---------------- MENÚ PRINCIPAL ----------------

	private void configurarMenu() {
		PanelMenu panel = ventana.getPanelMenu();
		panel.getBtnCombate().addActionListener(e -> empezarSeleccion());
		panel.getBtnPersonajes().addActionListener(e -> ventana.mostrar(VentanaPrincipal.PERSONAJES));
		panel.getBtnInformacion().addActionListener(e -> ventana.mostrar(VentanaPrincipal.INFORMACION));
	}

	private void volverAlMenu() {
		eligiendoRival = false;
		ventana.mostrar(VentanaPrincipal.MENU);
	}

	// ---------------- SELECCIÓN DE LUCHADORES ----------------

	private void configurarSeleccion() {
		PanelSeleccion panel = ventana.getPanelSeleccion();
		panel.ponerRetratos(personajes);

		JButton[] botones = panel.getBotonesPersonaje();
		for (int i = 0; i < botones.length; i++) {
			final int indice = i;
			botones[i].addActionListener(e -> {
				seleccionado = personajes.get(indice);
				panel.marcarSeleccionado(indice);
				panel.getPanelFicha().mostrar(seleccionado);
			});
		}

		panel.getBtnConfirmar().addActionListener(e -> confirmarSeleccion());
		panel.getBtnVolver().addActionListener(e -> volverDesdeSeleccion());

		Teclado.asignar(panel, KeyEvent.VK_ENTER, panel.getBtnConfirmar());
		Teclado.asignar(panel, KeyEvent.VK_ESCAPE, panel.getBtnVolver());
	}

	private void empezarSeleccion() {
		eligiendoRival = false;
		abrirSeleccion();
	}

	private void abrirSeleccion() {
		PanelSeleccion panel = ventana.getPanelSeleccion();

		if (!eligiendoRival) {
			panel.setTitulo("ELIGE TU LUCHADOR (1/2)");
			panel.setAviso("Pulsa un personaje para ver su ficha.");
		} else {
			panel.setTitulo("ELIGE AL RIVAL DE LA CPU (2/2)");
			panel.setAviso("Tu luchador: " + luchadorJugador.getNombre());
		}

		for (int i = 0; i < personajes.size(); i++) {
			panel.setDisponible(i, true);
		}

		seleccionado = personajes.get(0);
		panel.marcarSeleccionado(0);
		panel.getPanelFicha().mostrar(seleccionado);

		ventana.mostrar(VentanaPrincipal.SELECCION);
	}

	private void confirmarSeleccion() {
		if (!eligiendoRival) {
			luchadorJugador = seleccionado;
			eligiendoRival = true;
			abrirSeleccion();
		} else {
			empezarCombate(luchadorJugador, seleccionado);
		}
	}

	private void volverDesdeSeleccion() {
		if (eligiendoRival) {
			// del paso 2/2 volvemos al paso 1/2
			eligiendoRival = false;
			abrirSeleccion();
		} else {
			// del paso 1/2 volvemos al menú principal
			volverAlMenu();
		}
	}

	// ---------------- LISTA DE PERSONAJES ----------------

	private void configurarPersonajes() {
		PanelPersonajes panel = ventana.getPanelPersonajes();
		panel.mostrarLista(personajes);
		panel.getListaPersonajes().addListSelectionListener(e -> {
			Luchador elegido = panel.getListaPersonajes().getSelectedValue();
			if (elegido != null) {
				panel.mostrarFicha(elegido);
			}
		});
		panel.getListaPersonajes().setSelectedIndex(0); // al entrar se ve el primero
		panel.getBtnVolver().addActionListener(e -> volverAlMenu());
		Teclado.asignar(panel, KeyEvent.VK_ESCAPE, panel.getBtnVolver());
	}

	// ---------------- INFORMACIÓN ----------------

	private void configurarInformacion() {
		PanelInformacion panel = ventana.getPanelInformacion();
		panel.getBtnVolver().addActionListener(e -> volverAlMenu());
		Teclado.asignar(panel, KeyEvent.VK_ESCAPE, panel.getBtnVolver());
	}

	// ---------------- COMBATE ----------------

	private void configurarCombate() {
		PanelCombate panel = ventana.getPanelCombate();
		panel.getBtnAtacar().addActionListener(e -> jugarTurno(Accion.ATACAR));
		panel.getBtnDefender().addActionListener(e -> jugarTurno(Accion.DEFENDER));
		panel.getBtnDescansar().addActionListener(e -> jugarTurno(Accion.DESCANSAR));
		panel.getBtnAbandonar().addActionListener(e -> abandonarCombate());

		Teclado.asignar(panel, KeyEvent.VK_A, panel.getBtnAtacar());
		Teclado.asignar(panel, KeyEvent.VK_D, panel.getBtnDefender());
		Teclado.asignar(panel, KeyEvent.VK_S, panel.getBtnDescansar());
		Teclado.asignar(panel, KeyEvent.VK_ESCAPE, panel.getBtnAbandonar());
	}

	private void empezarCombate(Luchador jugador, Luchador cpu) {
		combate = new Combate(jugador, cpu);
		ventana.getPanelCombate().prepararCombate(combate.getJugador(), combate.getCpu(), "COMBATE", false);
		ventana.mostrar(VentanaPrincipal.COMBATE);
	}

	private void jugarTurno(Accion accion) {
		PanelCombate panel = ventana.getPanelCombate();

		String resultado = combate.jugarTurno(accion);
		panel.anadirRegistro(resultado);
		panel.mostrarAccionCpu(combate.getCpu(), combate.getUltimaAccionCpu());
		panel.actualizar(combate.getJugador(), combate.getCpu());

		if (combate.haTerminado()) {
			terminarCombate();
		}
	}

	private void terminarCombate() {
		PanelCombate panel = ventana.getPanelCombate();
		panel.setBotonesActivos(false);
		panel.mostrarKO(combate.getJugador(), combate.getCpu());

		String mensaje;
		if (combate.ganaJugador()) {
			mensaje = "¡VICTORIA! Has ganado a " + combate.getCpu().getNombre();
		} else {
			mensaje = "DERROTA. " + combate.getCpu().getNombre() + " te ha vencido.";
		}

		String resumen = "\n\nRESUMEN DEL COMBATE\n" + combate.getResumen();

		int respuesta = JOptionPane.showConfirmDialog(ventana, mensaje + resumen + "\n\n¿Quieres jugar otra vez?",
				"Fin del combate", JOptionPane.YES_NO_OPTION);
		if (respuesta == JOptionPane.YES_OPTION) {
			empezarSeleccion();
		} else {
			volverAlMenu();
		}
	}

	private void abandonarCombate() {
		int respuesta = JOptionPane.showConfirmDialog(ventana, "¿Seguro que quieres abandonar el combate?",
				"Abandonar", JOptionPane.YES_NO_OPTION);
		if (respuesta == JOptionPane.YES_OPTION) {
			volverAlMenu();
		}
	}
}

