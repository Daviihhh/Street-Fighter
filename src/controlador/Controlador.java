package controlador;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import modelo.Accion;
import modelo.Combate;
import modelo.ListaPersonajes;
import modelo.Luchador;
import vista.PanelCombate;
import vista.PanelFinalModoHistoria;
import vista.PanelRivales;
import vista.PanelInformacion;
import vista.PanelMenu;
import vista.PanelPersonajes;
import vista.PanelSeleccion;
import vista.Sonido;
import vista.VentanaPrincipal;

public class Controlador {
	private VentanaPrincipal ventana;
	private List<Luchador> personajes;
	private Combate combate;

	private boolean eligiendoRival;
	private Luchador seleccionado;
	private Luchador luchadorJugador;

// ----------------------------------------------- Modo historia --------------------------------------------
	
	private boolean modoHistoria; // true = estamos en el modo historia
	private ArrayList<Luchador> desbloqueados = new ArrayList<>(); 
	
	private ArrayList<Luchador> rivales = new ArrayList<>(); // los 6 rivales del torneo
	private int combateActual; // posición del rival actual en la lista (0 a 5)

	public Controlador() {
		
		
		ventana = new VentanaPrincipal();
		ventana.setLocationRelativeTo(null); // mantenemos en el centro
		ventana.mostrar(VentanaPrincipal.MENU);
		ventana.setVisible(true);

		personajes = ListaPersonajes.cargarPersonajes();//cargar personajes

		
		configurarMenu();
		configurarSeleccion();
		configurarPersonajes();
		configurarInformacion();
		configurarCombate();
		configurarRivales();
		configurarFinal();

		eligiendoRival = false;
		modoHistoria = false;
		
	}

// -------------------------------- MENÚ PRINCIPAL (Métodos)  --------------------------------

	private void configurarMenu() {
		
		PanelMenu panel = ventana.getPanelMenu();
		
		panel.getBtnHistoria().addActionListener(e -> empezarModoHistoria());
		panel.getBtnCombate().addActionListener(e -> empezarSeleccion());
		panel.getBtnPersonajes().addActionListener(e -> ventana.mostrar(VentanaPrincipal.PERSONAJES));
		panel.getBtnInformacion().addActionListener(e -> ventana.mostrar(VentanaPrincipal.INFORMACION));
		ventana.getBtnSonido().addActionListener(e -> cambiarSonido());
	}

	private void volverAlMenu() {
		eligiendoRival = false;
		ventana.mostrar(VentanaPrincipal.MENU);
	}

	private void cambiarSonido() {
		Sonido.cambiarSilencio();
		if (Sonido.isSilenciado()) {
			ventana.getBtnSonido().setText("🔇");
		} else {
			ventana.getBtnSonido().setText("🔊");
		}
	}

// ----------------------------------- SELECCIÓN DE LUCHADORES -----------------------------------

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
		modoHistoria = false;
		eligiendoRival = false;
		abrirSeleccion();
	}

	private void abrirSeleccion() {
		PanelSeleccion panel = ventana.getPanelSeleccion();

		if (modoHistoria) {
			int conseguidos = desbloqueados.size() - ListaPersonajes.NUM_INICIALES;
			panel.setTitulo("MODO HISTORIA - ELIGE TU LUCHADOR");
			panel.setAviso("Desbloqueados: " + conseguidos + " de " + (personajes.size() - ListaPersonajes.NUM_INICIALES)
					+ ". Gana a un rival para desbloquearlo.");
		} else if (!eligiendoRival) {
			panel.setTitulo("ELIGE TU LUCHADOR (1/2)");
			panel.setAviso("Pulsa un personaje para ver su ficha.");
		} else {
			panel.setTitulo("ELIGE AL RIVAL DE LA CPU (2/2)");
			panel.setAviso("Tu luchador: " + luchadorJugador.getNombre());
		}

		for (int i = 0; i < personajes.size(); i++) {
// En el modo historia solo se pueden elegir los desbloqueados; en combate, todos
			boolean disponible = !modoHistoria || desbloqueados.contains(personajes.get(i));
			panel.setDisponible(i, disponible);
		}

		seleccionado = personajes.get(0);
		panel.marcarSeleccionado(0);
		panel.getPanelFicha().mostrar(seleccionado);

		ventana.mostrar(VentanaPrincipal.SELECCION);
	}

	private void confirmarSeleccion() {
		if (modoHistoria) {
			confirmarLuchadorHistoria();
		} else if (!eligiendoRival) {
			luchadorJugador = seleccionado;
			eligiendoRival = true;
			abrirSeleccion();
		} else {
			empezarCombate(luchadorJugador, seleccionado);
		}
	}

	private void volverDesdeSeleccion() {
		
		if (modoHistoria) {
			
			salirModoHistoria();
		} else if (eligiendoRival) {

			eligiendoRival = false;
			abrirSeleccion();
		} else {
			
			volverAlMenu();
		}
	}

// -------------------------------------------- MODO HISTORIA ---------------------------------------

	private void empezarModoHistoria() {
		
		modoHistoria = true;
		eligiendoRival = false;

		desbloqueados.clear();//limpiamos array de desbloqueados.
		//elegimos 5 personajes iniciales, que son los 5 primeros.
		for (int i = 0; i < ListaPersonajes.NUM_INICIALES; i++) {
			desbloqueados.add(personajes.get(i));
		}

		abrirSeleccion(); // reutilizamos la misma pantalla de selección
	}

	private void confirmarLuchadorHistoria() {
		luchadorJugador = seleccionado;
		sortearRivales();

		// Pantalla intermedia con tu luchador y los rivales del torneo
		ventana.getPanelRivales().mostrar(luchadorJugador, rivales);
		ventana.mostrar(VentanaPrincipal.RIVALES);
	}

// --------------------------------- PANTALLA DE RIVALES DEL MODO HISTORIA ------------------------------

	private void configurarRivales() {
		PanelRivales panel = ventana.getPanelRivales();
		panel.getBtnEmpezar().addActionListener(e -> {
			combateActual = 0; // la cuenta siempre empieza de cero
			empezarCombateHistoria();
		});
		panel.getBtnVolver().addActionListener(e -> abrirSeleccion());

		Teclado.asignar(panel, KeyEvent.VK_ENTER, panel.getBtnEmpezar());
		Teclado.asignar(panel, KeyEvent.VK_ESCAPE, panel.getBtnVolver());
	}

	/** Empieza el combate contra el rival que toca. El último es el jefe final. */
	private void empezarCombateHistoria() {
		Luchador rival = rivales.get(combateActual);
		boolean esJefe = combateActual == rivales.size() - 1;

		String titulo;
		if (esJefe) {
			titulo = "¡JEFE FINAL! - COMBATE " + (combateActual + 1) + " / " + rivales.size();
		} else {
			titulo = "MODO HISTORIA - COMBATE " + (combateActual + 1) + " / " + rivales.size();
		}

		// Combate hace una copia de los luchadores: los dos empiezan con 100 de vida y energía
		combate = new Combate(luchadorJugador, rival);
		PanelCombate panel = ventana.getPanelCombate();
		panel.prepararCombate(combate.getJugador(), combate.getCpu(), titulo, esJefe);
		if (esJefe) {
			panel.anadirRegistro("¡CUIDADO! " + rival.getNombre() + " es el jefe final del torneo.\n");
		}
		ventana.mostrar(VentanaPrincipal.COMBATE);
	}

	/** Se llama cuando termina un combate del modo historia. */
	private void terminarCombateHistoria() {
		Luchador rival = rivales.get(combateActual);

		if (!combate.ganaJugador()) {
			// Derrota: vuelve a la elección de luchador y la cuenta se reinicia
			JOptionPane.showMessageDialog(ventana,
					"DERROTA. " + rival.getNombre() + " te ha vencido.\n\n"
							+ "Vuelves a la elección de luchador. Tendrás que ganar otra vez a 5 rivales y a "
							+ ListaPersonajes.NOMBRE_JEFE + ".",
					"Derrota", JOptionPane.ERROR_MESSAGE);
			abrirSeleccion();
			return;
		}

		// Victoria: el rival queda desbloqueado
		boolean nuevo = false;
		if (!desbloqueados.contains(rival)) {
			desbloqueados.add(rival);
			nuevo = true;
		}
		combateActual++;

		if (combateActual == rivales.size()) {
			// Se ha ganado al jefe: fin del modo historia
			Luchador desbloqueado = null;
			if (nuevo) {
				desbloqueado = rival;
			}
			ventana.getPanelFinal().mostrar(luchadorJugador, desbloqueado);
			ventana.mostrar(VentanaPrincipal.FINAL);
			return;
		}

		String texto = "¡VICTORIA! Has ganado a " + rival.getNombre() + ".\n";
		if (nuevo) {
			texto += "¡Nuevo personaje desbloqueado: " + rival.getNombre() + "!\n";
		}
		texto += "\nCombates ganados: " + combateActual + " / " + rivales.size() + "\n";

		Luchador siguiente = rivales.get(combateActual);
		if (combateActual == rivales.size() - 1) {
			texto += "\n¡ATENCIÓN! El siguiente combate es contra el JEFE FINAL: " + siguiente.getNombre();
			JOptionPane.showMessageDialog(ventana, texto, "Victoria", JOptionPane.WARNING_MESSAGE);
		} else {
			texto += "Siguiente rival: " + siguiente.getNombre();
			JOptionPane.showMessageDialog(ventana, texto, "Victoria", JOptionPane.INFORMATION_MESSAGE);
		}

		empezarCombateHistoria();
	}

// ----------------------------------- PANTALLA FINAL MODO HISTORIA ----------------------------

	private void configurarFinal() {
		PanelFinalModoHistoria panel = ventana.getPanelFinal();
		panel.getBtnMenu().addActionListener(e -> salirModoHistoria());
		panel.getBtnOtraVez().addActionListener(e -> abrirSeleccion()); // conserva los desbloqueados

		Teclado.asignar(panel, KeyEvent.VK_ESCAPE, panel.getBtnMenu());
		Teclado.asignar(panel, KeyEvent.VK_ENTER, panel.getBtnOtraVez());
	}

	//--  Se eligen 5 rivales aleatorios sin repetir y se añade a M.BISON al final. 
	private void sortearRivales() {
		
		rivales.clear();
		Luchador jefe = buscarJefe();

		while (rivales.size() < 5) {
			Luchador rival;
			do {
				int posicion = (int) (Math.random() * personajes.size());
				rival = personajes.get(posicion);
			} while (rival == luchadorJugador || rival == jefe || rivales.contains(rival));
			rivales.add(rival);
		}

		rivales.add(jefe); // el sexto combate siempre es contra el jefe
	}

	private Luchador buscarJefe() {
		for (Luchador luchador : personajes) {
			if (luchador.getNombre().equals(ListaPersonajes.NOMBRE_JEFE)) {
				return luchador;
			}
		}
		return null;
	}

	private void salirModoHistoria() {
		modoHistoria = false;
		desbloqueados.clear();
		rivales.clear();
		volverAlMenu();
	}

// ------------------------------- LISTA DE PERSONAJES -----------------------------------------------------------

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

// -------------------------------------- INFORMACIÓN ---------------------------------------------------------

	private void configurarInformacion() {
		PanelInformacion panel = ventana.getPanelInformacion();
		panel.getBtnVolver().addActionListener(e -> volverAlMenu());
		Teclado.asignar(panel, KeyEvent.VK_ESCAPE, panel.getBtnVolver());
	}

// ---------------------------------------- COMBATE ----------------------------------

	private void configurarCombate() {
		PanelCombate panel = ventana.getPanelCombate();
		panel.getBtnAtacar().addActionListener(e -> jugarTurno(Accion.ATACAR));
		panel.getBtnDefender().addActionListener(e -> jugarTurno(Accion.DEFENDER));
		panel.getBtnDescansar().addActionListener(e -> jugarTurno(Accion.DESCANSAR));
		panel.getBtnAbandonar().addActionListener(e -> abandonarCombate());
		panel.getBtnNuevoCombate().addActionListener(e -> empezarSeleccion());
		panel.getBtnMenu().addActionListener(e -> volverAlMenu());

		Teclado.asignar(panel, KeyEvent.VK_A, panel.getBtnAtacar());
		Teclado.asignar(panel, KeyEvent.VK_D, panel.getBtnDefender());
		Teclado.asignar(panel, KeyEvent.VK_S, panel.getBtnDescansar());
		Teclado.asignar(panel, KeyEvent.VK_ESCAPE, panel.getBtnAbandonar());
		Teclado.asignar(panel, KeyEvent.VK_ENTER, panel.getBtnNuevoCombate());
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
		panel.animarTurno(accion, combate.getUltimaAccionCpu());
		panel.actualizar(combate.getJugador(), combate.getCpu());

		if (combate.haTerminado()) {
			terminarCombate();
		}
	}

	private void terminarCombate() {
	    PanelCombate panel = ventana.getPanelCombate();
	    panel.setBotonesActivos(false);
	    panel.mostrarKO(combate.getJugador(), combate.getCpu());

	    if (modoHistoria) {
	        terminarCombateHistoria();
	        return;
	    }

	    // Enfrentamiento: resultado, resumen y botones OTRA VEZ / MENÚ
	    panel.mostrarResultado(combate.ganaJugador(), combate.getResumen());
	}

	private void abandonarCombate() {
		
		int respuesta = JOptionPane.showConfirmDialog(ventana, "¿Seguro que quieres abandonar el combate?",
				"Abandonar", JOptionPane.YES_NO_OPTION);
		if (respuesta == JOptionPane.YES_OPTION) {
			if (modoHistoria) {
				abrirSeleccion(); // en historia, abandonar cuenta como volver atrás
			} else {
				volverAlMenu();
			}
		}
	}

}

