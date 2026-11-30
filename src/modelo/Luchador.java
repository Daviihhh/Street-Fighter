package modelo;

public class Luchador {
	public static final int VIDA_MAXIMA = 100;
	public static final int CANSANCIO_MAXIMO = 100;

	private String nombre;
	private String nacionalidad;
	private int edad;
	private double estatura;
	private int peso;
	private int potencia;
	private int velocidad;
	private int fisico;
	private String descripcion;
	private String finalHistoria;

	private int vida;
	private int cansancio;

	public Luchador(String nombre, String nacionalidad, int edad, double estatura, int peso, int potencia,
			int velocidad, int fisico, String descripcion, String finalHistoria) {
		this.nombre = nombre;
		this.nacionalidad = nacionalidad;
		this.edad = edad;
		this.estatura = estatura;
		this.peso = peso;
		this.potencia = potencia;
		this.velocidad = velocidad;
		this.fisico = fisico;
		this.descripcion = descripcion;
		this.finalHistoria = finalHistoria;
		reiniciar();
	}

	public Luchador copia() {
		return new Luchador(nombre, nacionalidad, edad, estatura, peso, potencia, velocidad, fisico, descripcion,
				finalHistoria);
	}

	public void reiniciar() {
		vida = VIDA_MAXIMA;
		cansancio = CANSANCIO_MAXIMO;
	}

	public boolean estaMuerto() {
		return vida <= 0;
	}

	public void recibirDanio(int danio) {
		vida = vida - danio;
	}

	public void gastarCansancio(int cantidad) {
		cansancio = cansancio - cantidad;
	}

	public void recuperarCansancio(int cantidad) {
		cansancio = Math.min(CANSANCIO_MAXIMO, cansancio + cantidad);
	}

	public String getNombreImagen() {
		return nombre.toLowerCase().replaceAll("[^a-z]", "");
	}

	public String getNombre() {
		return nombre;
	}

	public String getNacionalidad() {
		return nacionalidad;
	}

	public int getEdad() {
		return edad;
	}

	public double getEstatura() {
		return estatura;
	}

	public int getPeso() {
		return peso;
	}

	public int getPotencia() {
		return potencia;
	}

	public int getVelocidad() {
		return velocidad;
	}

	public int getFisico() {
		return fisico;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public String getFinalHistoria() {
		return finalHistoria;
	}

	public int getVida() {
		return vida;
	}

	public int getCansancio() {
		return cansancio;
	}

	@Override
	public String toString() {
		return nombre;
	}
}
