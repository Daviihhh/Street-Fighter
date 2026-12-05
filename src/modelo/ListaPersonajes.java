package modelo;

import java.util.ArrayList;
import java.util.List;

public class ListaPersonajes {
	public static final int NUM_INICIALES = 5;

	public static final String NOMBRE_JEFE = "M.BISON";

	public static List<Luchador> cargarPersonajes() {
		List<Luchador> lista = new ArrayList<>();

		lista.add(new Luchador("RYU", "JAPÓN", 26, 1.75, 85, 30, 29, 31,
				"Luchador entrenado por Gouken famoso por su potente Hadoken, golpe ganador con el que derrotó a Sagat en el primer torneo y lo hirió gravemente.",
				"Tras vencer a M.Bison, Ryu rechaza el trofeo y se marcha caminando. Para él no hay meta final: sólo el siguiente combate."));

		lista.add(new Luchador("KEN", "EEUU", 25, 1.75, 86, 32, 31, 27,
				"Descendiente de una rica familia estadounidense, su padre pagó para formarle en kárate. Discípulo de Gouken igual que Ryu pretende ser el mejor luchador del mundo, por encima de Ryu.",
				"Ken vuelve a casa como campeón del mundo. En la fiesta de celebración sólo piensa en una cosa: la revancha con Ryu."));

		lista.add(new Luchador("GUILE", "EEUU", 42, 1.85, 100, 34, 25, 31,
				"Ingresa al torneo para poner a M.Bison bajo custodia por ser el asesino de su mejor amigo Charlie, sólo la victoria sobre el mismo le hará enfrentarse a él y poder derrotarlo.",
				"Guile detiene a M.Bison y lo entrega a la justicia. Por fin puede volver con su familia sabiendo que Charlie ha sido vengado."));

		lista.add(new Luchador("CHUN-LI", "CHINA", 19, 1.65, 58, 20, 35, 35,
				"Artista marcial experta y oficial de la Interpol. Sin descanso, ella busca venganza por la muerte de su padre a manos del líder de la organización criminal Shadaloo, M.Bison.",
				"Chun-Li desmantela Shadaloo junto a la Interpol. Ante la tumba de su padre le promete que seguirá protegiendo a los inocentes."));

		lista.add(new Luchador("HONDA", "JAPÓN", 40, 1.89, 170, 40, 20, 30,
				"Luchador de sumo profesional de Japón que entra al torneo para demostrar que el sumo es el mejor estilo de lucha del mundo por lo que retará a todo el que pretenda enfrentarse a él.",
				"Honda abre una escuela de sumo para todo el mundo. Las inscripciones se agotan en un día: el sumo ha demostrado ser el mejor."));

		lista.add(new Luchador("DHALSIM", "INDIA", 58, 1.76, 65, 27, 34, 29,
				"Pacifista pero entró a un torneo de lucha para recaudar dinero para su aldea empobrecida. Ha dedicado su vida a la meditación lo que le permite expulsar fuego por la boca y estirar su cuerpo.",
				"Con el premio, Dhalsim construye un pozo y una escuela en su aldea. Después vuelve a meditar, en paz consigo mismo."));

		lista.add(new Luchador("BLANKA", "BRASIL", 27, 1.84, 98, 29, 34, 27,
				"Hombre brasileño cuyo cuerpo ha sido infectado con demasiada clorofila proveniente de las selvas donde vive. Es famoso por su movimiento especial eléctrico y sus movimientos rodantes.",
				"Una mujer reconoce a Blanka por una pulsera: es su madre. Tras años en la selva, Blanka por fin vuelve a tener familia."));

		lista.add(new Luchador("VEGA", "ESPAÑA", 24, 1.86, 80, 27, 39, 24,
				"Luchador español contratado por Shadoloo que utiliza un estilo de lucha muy particular en el que mezcla una rápida habilidad de esquiva parecida a la esgrima con una potente garra.",
				"Vega se queda con el torneo y abandona Shadaloo. Vuelve a España, donde se convierte en la estrella de las arenas."));

		lista.add(new Luchador("ZANGIEF", "RUSIA", 44, 2.13, 160, 38, 22, 30,
				"Luchador ruso acostumbrado a entrenar con grandes osos. Es un luchador lento, pero si logra agarrarte, estás acabado. Ingresa al evento por motivos económicos.",
				"Zangief vuelve a Rusia como héroe nacional. Con el dinero del premio se compra un oso nuevo con el que seguir entrenando."));

		lista.add(new Luchador("DEE JAY", "JAMAICA", 31, 1.89, 87, 28, 28, 34,
				"Cantante que se interesó en un torneo de lucha como medio para ganar popularidad. Su fortaleza viene de un desastre en un concierto que le hizo ganar una onda expansiva en sus puños.",
				"El disco de Dee Jay sobre el torneo es número uno en todo el mundo. Su gira mundial empieza con un combate en cada concierto."));

		lista.add(new Luchador("T.HAWK", "MÉXICO", 39, 2.06, 112, 36, 24, 30,
				"Ingresa al torneo para vengar a sus compatriotas indios nativos, ya que M.Bison destruyó su asentamiento por el oro y la cantidad de riquezas que poseían.",
				"T.Hawk recupera las tierras de su pueblo. Su gente vuelve a casa y reconstruye el asentamiento que M.Bison les quitó."));

		lista.add(new Luchador("CAMMY", "REINO UNIDO", 26, 1.68, 65, 23, 40, 27,
				"Tiene algunos lazos misteriosos con M.Bison, es una especialista de las fuerzas especiales del ejército británico conocido como Delta Red.",
				"Al derrotar a M.Bison, Cammy descubre la verdad sobre su pasado. Decide quedarse en Delta Red y empezar una vida nueva."));

		lista.add(new Luchador("BALROG", "EEUU", 35, 1.98, 118, 39, 24, 27,
				"Ex boxeador profesional que trabaja bajo las órdenes de M.Bison en la organización criminal de Shadaloo. Lucha pura y exclusivamente con los puños.",
				"Balrog se queda con todo el dinero de Shadaloo y se va a Las Vegas. Allí monta su propio casino... y su propio ring."));

		lista.add(new Luchador("SAGAT", "TAILANDIA", 49, 2.25, 150, 37, 31, 22,
				"Integrante de Shadaloo, ingresa al torneo por venganza contra Ryu que años antes en una pelea le causó la cicatriz que tiene en el pecho.",
				"Sagat vuelve a ser el rey del Muay Thai. Comprende que la venganza no le hacía más fuerte y deja Shadaloo para siempre."));

		lista.add(new Luchador(NOMBRE_JEFE, "DESCONOCIDA", 51, 2.10, 115, 34, 32, 34,
				"Líder de la organización criminal de Shadaloo. Es el organizador principal del torneo, aunque realmente es una tapadera, es un contrabandista de armas y drogas cegado por el poder.",
				"Nadie puede detener a M.Bison. Shadaloo controla ahora el mundo entero... ¿o aparecerá alguien capaz de vencerle?"));

		return lista;
	}
}
