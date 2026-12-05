package modelo;

import java.util.Random;

public class Combate {
	private Luchador jugador;
	private Luchador cpu;
	private Random random = new Random();

	private int turnos = 0;
	private int danioHecho = 0;
	private int danioRecibido = 0;
	private int danioBloqueado = 0;
	private int vecesAtacar = 0;
	private int vecesDefender = 0;
	private int vecesDescansar = 0;
	private int fallos = 0;

	private int ultimoDanioJugador = 0;
	private int ultimoDanioCpu = 0;

	private Accion ultimaAccionCpu;
	private Dificultad dificultad;

	public Combate(Luchador jugador, Luchador cpu, Dificultad dificultad) {
		this.jugador = jugador.copia();
		this.cpu = cpu.copia();
		this.dificultad = dificultad;
	}

	private int valorAleatorio(int atributo) {
		int minimo = (atributo + 1) / 2;
		return minimo + random.nextInt(atributo - minimo + 1);
	}

	private int realizarAccion(Luchador luchador, Accion accion, StringBuilder mensaje, boolean esJugador) {
		String nombre = luchador.getNombre();

		if (accion == Accion.ATACAR) {
			int ataque = valorAleatorio(luchador.getPotencia());
			if (ataque > luchador.getCansancio() && perdonarCansancio(luchador, esJugador)) {
				ataque = luchador.getCansancio();
			}
			if (ataque > luchador.getCansancio()) {
				mensaje.append(nombre + " intenta atacar pero está agotado. ¡Falla!\n");
				if (esJugador) {
					fallos++;
				}
				return 0;
			}
			luchador.gastarCansancio(ataque);
			mensaje.append(nombre + " ataca con " + ataque + " de fuerza.\n");
			return ataque;
		}

		if (accion == Accion.DEFENDER) {
			int defensa = valorAleatorio(luchador.getVelocidad());
			int coste = (defensa + 1) / 2;
			if (coste > luchador.getCansancio() && perdonarCansancio(luchador, esJugador)) {
				coste = luchador.getCansancio();
				defensa = coste * 2;
			}
			if (coste > luchador.getCansancio()) {
				mensaje.append(nombre + " intenta defenderse pero está agotado. ¡Falla!\n");
				if (esJugador) {
					fallos++;
				}
				return 0;
			}
			luchador.gastarCansancio(coste);
			mensaje.append(nombre + " se defiende con " + defensa + " (gasta " + coste + ").\n");
			return defensa;
		}

		int recupera = valorAleatorio(luchador.getFisico());
		luchador.recuperarCansancio(recupera);
		mensaje.append(nombre + " descansa y recupera " + recupera + " de energía.\n");
		return 0;
	}

	private boolean perdonarCansancio(Luchador luchador, boolean esJugador) {
		return esJugador && dificultad == Dificultad.FACIL && luchador.getCansancio() > 0;
	}

	private int calcularDanio(Accion accionAtacante, int ataque, Accion accionDefensor, int defensa) {
		if (accionAtacante != Accion.ATACAR || ataque == 0) {
			return 0;
		}

		if (accionDefensor == Accion.DEFENDER) {
			return Math.max(0, ataque - defensa);
		}

		return ataque;
	}

	public String jugarTurno(Accion accionJugador) {
		turnos++;
		Accion accionCpu = elegirAccionCpu();
		ultimaAccionCpu = accionCpu;
		contarAccion(accionJugador);

		StringBuilder mensaje = new StringBuilder("--- Turno " + turnos + " ---\n");

		int valorJugador = realizarAccion(jugador, accionJugador, mensaje, true);
		int valorCpu = realizarAccion(cpu, accionCpu, mensaje, false);

		int danioACpu = calcularDanio(accionJugador, valorJugador, accionCpu, valorCpu);
		int danioAJugador = calcularDanio(accionCpu, valorCpu, accionJugador, valorJugador);
		if (dificultad == Dificultad.FACIL) {
			danioAJugador = danioAJugador * 3 / 4;
		} else if (dificultad == Dificultad.NORMAL) {
			danioAJugador = danioAJugador * 9 / 10;
		}

		if (accionCpu == Accion.ATACAR && valorCpu > 0 && accionJugador == Accion.DEFENDER) {
			danioBloqueado += Math.min(valorCpu, valorJugador);
			if (danioAJugador == 0) {
				mensaje.append("¡" + jugador.getNombre() + " para el golpe por completo!\n");
			}
		}
		if (accionJugador == Accion.ATACAR && valorJugador > 0 && accionCpu == Accion.DEFENDER && danioACpu == 0) {
			mensaje.append("¡" + cpu.getNombre() + " para tu golpe!\n");
		}

		cpu.recibirDanio(danioACpu);
		jugador.recibirDanio(danioAJugador);
		danioHecho += danioACpu;
		danioRecibido += danioAJugador;
		ultimoDanioJugador = danioACpu;
		ultimoDanioCpu = danioAJugador;

		if (danioACpu > 0) {
			mensaje.append(cpu.getNombre() + " recibe " + danioACpu + " de daño.\n");
		}
		if (danioAJugador > 0) {
			mensaje.append(jugador.getNombre() + " recibe " + danioAJugador + " de daño.\n");
		}
		return mensaje.toString();
	}

	private Accion elegirAccionCpu() {
		if (dificultad == Dificultad.FACIL || (dificultad == Dificultad.NORMAL && random.nextBoolean())) {
			return Accion.values()[random.nextInt(3)];
		}
		int probabilidad = random.nextInt(100);

		if (cpu.getCansancio() < cpu.getPotencia()) {
			if (probabilidad < 80) {
				return Accion.DESCANSAR;
			}
		}
		if (jugador.getPotencia() >= 34 && probabilidad < 35) {
			return Accion.DEFENDER;
		}
		if (probabilidad < 20) {
			return Accion.DEFENDER;
		}
		return Accion.ATACAR;
	}

	private void contarAccion(Accion accion) {
		if (accion == Accion.ATACAR) {
			vecesAtacar++;
		} else if (accion == Accion.DEFENDER) {
			vecesDefender++;
		} else {
			vecesDescansar++;
		}
	}

	public String getResumen() {
		return "Turnos jugados: " + turnos + "\n"
				+ "Daño realizado: " + danioHecho + "\n"
				+ "Daño recibido: " + danioRecibido + "\n"
				+ "Daño bloqueado: " + danioBloqueado + "\n"
				+ "Ataques: " + vecesAtacar + "   Defensas: " + vecesDefender + "   Descansos: " + vecesDescansar + "\n"
				+ "Acciones fallidas por cansancio: " + fallos;
	}

	public boolean haTerminado() {
		return jugador.estaMuerto() || cpu.estaMuerto();
	}

	public boolean ganaJugador() {
		if (jugador.estaMuerto() && cpu.estaMuerto()) {
			return ultimoDanioJugador >= ultimoDanioCpu;
		}
		return cpu.estaMuerto();
	}

	public Luchador getJugador() {
		return jugador;
	}

	public Luchador getCpu() {
		return cpu;
	}

	public Accion getUltimaAccionCpu() {
		return ultimaAccionCpu;
	}
}


