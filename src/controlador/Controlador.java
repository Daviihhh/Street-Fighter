package controlador;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import modelo.Accion;
import modelo.Combate;
import modelo.Dificultad;
import modelo.ListaPersonajes;
import modelo.Luchador;
import vista.PanelCombate;
import vista.PanelFinalModoHistoria;
import vista.PanelRivales;
import vista.PanelInformacion;
import vista.PanelMenu;
import vista.PanelOpciones;
import vista.PanelPersonajes;
import vista.PanelSeleccion;
import vista.Sonido;
import vista.VentanaPrincipal;

public class Controlador {
	private VentanaPrincipal ventana;
	private List<Luchador> personajes;
	private Combate combate;
	private Dificultad dificultad = Dificultad.NORMAL;

	private boolean eligiendoRival;
	private Luchador seleccionado;
	private Luchador luchadorJugador;

// ----------------------------------------------- Modo historia --------------------------------------------
	
	private boolean modoHistoria; // true = estamos en el modo historia
	private ArrayList<Luchador> desbloqueados = new ArrayList<>(); 
	
	private ArrayList<Luchador> rivales = new ArrayList<>(); // los 6 rivales del torneo
	private int combateActual; // posición del rival actual en la lista (0 a 5)
	private Luchador ultimoDesbloqueado; // rival desbloqueado en el último combate ganado (o null)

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
		configurarOpciones();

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
		panel.getBtnOpciones().addActionListener(e -> abrirOpciones());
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
		combate = new Combate(luchadorJugador, rival, dificultad);
		PanelCombate panel = ventana.getPanelCombate();
		panel.setDificultad(dificultad);
		panel.prepararCombate(combate.getJugador(), combate.getCpu(), titulo, esJefe);
		if (esJefe) {
			panel.anadirRegistro("¡CUIDADO! " + rival.getNombre() + " es el jefe final del torneo.\n");
		}
		ventana.mostrar(VentanaPrincipal.COMBATE);
	}

	/** Se llama cuando termina un combate del modo historia: muestra el resultado encima del combate. */
	private void terminarCombateHistoria() {
		PanelCombate panel = ventana.getPanelCombate();
		Luchador rival = rivales.get(combateActual);

		if (!combate.ganaJugador()) {
			// Derrota: con REINTENTAR se vuelve a la elección de luchador y la cuenta se reinicia
			panel.mostrarResultado(false, rival.getNombre() + " te ha vencido.\nTendrás que ganar otra vez a los 6 rivales.",
					combate.getResumen(), "REINTENTAR >>");
			return;
		}

		// Victoria: el rival queda desbloqueado
		String detalle = "Has ganado a " + rival.getNombre() + ".";
		ultimoDesbloqueado = null;
		if (!desbloqueados.contains(rival)) {
			desbloqueados.add(rival);
			ultimoDesbloqueado = rival;
			detalle = "¡Nuevo personaje desbloqueado: " + rival.getNombre() + "!";
		}
		combateActual++;

		if (combateActual == rivales.size()) {
			panel.mostrarResultado(true, detalle + "\n¡Has ganado el torneo!", combate.getResumen(), "VER FINAL >>");
		} else if (combateActual == rivales.size() - 1) {
			panel.mostrarResultado(true, detalle + "\nCombates ganados: " + combateActual + " / " + rivales.size()
					+ " · ¡Siguiente: el JEFE FINAL!", combate.getResumen(), "SIGUIENTE >>");
		} else {
			panel.mostrarResultado(true, detalle + "\nCombates ganados: " + combateActual + " / " + rivales.size()
					+ " · Siguiente: " + rivales.get(combateActual).getNombre(), combate.getResumen(), "SIGUIENTE >>");
		}
	}

	/** Botón de continuar de la zona de resultado (OTRA VEZ, SIGUIENTE, REINTENTAR o VER FINAL). */
	private void seguirTrasCombate() {
		if (!modoHistoria) {
			empezarSeleccion();
		} else if (!combate.ganaJugador()) {
			abrirSeleccion();
		} else if (combateActual == rivales.size()) {
			ventana.getPanelFinal().mostrar(luchadorJugador, ultimoDesbloqueado);
			ventana.mostrar(VentanaPrincipal.FINAL);
		} else {
			empezarCombateHistoria();
		}
	}

	private void salirTrasCombate() {
		if (modoHistoria) {
			salirModoHistoria();
		} else {
			volverAlMenu();
		}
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

// ---------------------------------------- OPCIONES ----------------------------------

	private void configurarOpciones() {
		PanelOpciones panel = ventana.getPanelOpciones();
		panel.getBtnBajarVolumen().addActionListener(e -> cambiarVolumen(-10));
		panel.getBtnSubirVolumen().addActionListener(e -> cambiarVolumen(10));
		panel.getBtnFacil().addActionListener(e -> elegirDificultad(Dificultad.FACIL));
		panel.getBtnNormal().addActionListener(e -> elegirDificultad(Dificultad.NORMAL));
		panel.getBtnDificil().addActionListener(e -> elegirDificultad(Dificultad.DIFICIL));
		panel.getBtnVolver().addActionListener(e -> volverAlMenu());
		Teclado.asignar(panel, KeyEvent.VK_ESCAPE, panel.getBtnVolver());
	}

	private void abrirOpciones() {
		PanelOpciones panel = ventana.getPanelOpciones();
		panel.mostrarVolumen(Sonido.getVolumen());
		panel.marcarDificultad(dificultad);
		ventana.mostrar(VentanaPrincipal.OPCIONES);
	}

	private void cambiarVolumen(int cambio) {
		int volumen = Math.max(0, Math.min(100, Sonido.getVolumen() + cambio));
		Sonido.setVolumen(volumen);
		ventana.getPanelOpciones().mostrarVolumen(volumen);
	}

	private void elegirDificultad(Dificultad nueva) {
		dificultad = nueva;
		ventana.getPanelOpciones().marcarDificultad(dificultad);
	}

// ---------------------------------------- COMBATE ----------------------------------

	private void configurarCombate() {
		PanelCombate panel = ventana.getPanelCombate();
		panel.getBtnAtacar().addActionListener(e -> jugarTurno(Accion.ATACAR));
		panel.getBtnDefender().addActionListener(e -> jugarTurno(Accion.DEFENDER));
		panel.getBtnDescansar().addActionListener(e -> jugarTurno(Accion.DESCANSAR));
		panel.getBtnAbandonar().addActionListener(e -> abandonarCombate());
		panel.getBtnNuevoCombate().addActionListener(e -> seguirTrasCombate());
		panel.getBtnMenu().addActionListener(e -> salirTrasCombate());

		Teclado.asignar(panel, KeyEvent.VK_A, panel.getBtnAtacar());
		Teclado.asignar(panel, KeyEvent.VK_D, panel.getBtnDefender());
		Teclado.asignar(panel, KeyEvent.VK_S, panel.getBtnDescansar());
		Teclado.asignar(panel, KeyEvent.VK_ESCAPE, panel.getBtnAbandonar());
		Teclado.asignar(panel, KeyEvent.VK_ENTER, panel.getBtnNuevoCombate());
	}

	private void empezarCombate(Luchador jugador, Luchador cpu) {
		combate = new Combate(jugador, cpu, dificultad);
		ventana.getPanelCombate().setDificultad(dificultad);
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
	    String detalle = "Has ganado a " + combate.getCpu().getNombre() + ".";
	    if (!combate.ganaJugador()) {
	        detalle = combate.getCpu().getNombre() + " te ha vencido.";
	    }
	    panel.mostrarResultado(combate.ganaJugador(), detalle, combate.getResumen(), "OTRA VEZ");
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


