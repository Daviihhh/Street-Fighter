package modelo;

public enum Accion {
	ATACAR("ataca"),
	DEFENDER("se defiende"),
	DESCANSAR("descansa");

	private final String texto;

	Accion(String texto) {
		this.texto = texto;
	}

	public String getTexto() {
		return texto;
	}
}
