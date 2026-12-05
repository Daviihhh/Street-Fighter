package main;

import javax.swing.SwingUtilities;

import controlador.Controlador;
import vista.Estilo;

public class Main {
	public static void main(String[] args) {
		Estilo.aplicarAspecto();

		SwingUtilities.invokeLater(() -> new Controlador());
	}
}

