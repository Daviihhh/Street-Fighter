package controlador;

import java.awt.event.KeyEvent;
import java.util.List;

import javax.swing.JOptionPane;

import modelo.Accion;
import modelo.Combate;
import modelo.ListaPersonajes;
import modelo.Luchador;
import vista.PanelCombate;
import vista.VentanaPrincipal;

public class Controlador {
	private VentanaPrincipal ventana;
	private List<Luchador> personajes;
	private Combate combate;

	public Controlador() {
		personajes = ListaPersonajes.crearTodos();
		ventana = new VentanaPrincipal();
		ventana.setLocationRelativeTo(null);

		configurarCombate();

		empezarCombate(personajes.get(0), personajes.get(1));
		ventana.setVisible(true);
	}

	private void configurarCombate() {
		PanelCombate panel = ventana.getPanelCombate();
		panel.getBtnAtacar().addActionListener(e -> jugarTurno(Accion.ATACAR));
		panel.getBtnDefender().addActionListener(e -> jugarTurno(Accion.DEFENDER));
		panel.getBtnDescansar().addActionListener(e -> jugarTurno(Accion.DESCANSAR));
		panel.getBtnAbandonar().addActionListener(e -> salir());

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

		int respuesta = JOptionPane.showConfirmDialog(ventana, mensaje + "\n\n¿Quieres jugar otra vez?",
				"Fin del combate", JOptionPane.YES_NO_OPTION);
		if (respuesta == JOptionPane.YES_OPTION) {
			empezarCombate(personajes.get(0), personajes.get(1));
		} else {
			System.exit(0);
		}
	}

	private void salir() {
		int respuesta = JOptionPane.showConfirmDialog(ventana, "¿Seguro que quieres salir del juego?", "Salir",
				JOptionPane.YES_NO_OPTION);
		if (respuesta == JOptionPane.YES_OPTION) {
			System.exit(0);
		}
	}
}
