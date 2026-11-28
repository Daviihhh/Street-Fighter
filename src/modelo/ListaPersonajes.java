package modelo;

import java.util.ArrayList;
import java.util.List;

public class ListaPersonajes {
	public static List<Luchador> crearTodos() {
		List<Luchador> lista = new ArrayList<>();

		lista.add(new Luchador("RYU", "JAPÓN", 26, 1.75, 85, 30, 29, 31,
				"Luchador entrenado por Gouken famoso por su potente Hadoken, golpe ganador con el que derrotó a Sagat en el primer torneo y lo hirió gravemente.",
				"Tras vencer a M.Bison, Ryu rechaza el trofeo y se marcha caminando. Para él no hay meta final: sólo el siguiente combate."));

		lista.add(new Luchador("KEN", "EEUU", 25, 1.75, 86, 32, 31, 27,
				"Descendiente de una rica familia estadounidense, su padre pagó para formarle en kárate. Discípulo de Gouken igual que Ryu pretende ser el mejor luchador del mundo, por encima de Ryu.",
				"Ken vuelve a casa como campeón del mundo. En la fiesta de celebración sólo piensa en una cosa: la revancha con Ryu."));

		return lista;
	}
}
