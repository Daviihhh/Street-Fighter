package main;

import java.awt.Color;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import controlador.Controlador;

public class Main {
	public static void main(String[] args) {
		UIManager.put("ProgressBar.selectionForeground", Color.BLACK);
		UIManager.put("ProgressBar.selectionBackground", Color.BLACK);

		SwingUtilities.invokeLater(() -> new Controlador());
	}
}
