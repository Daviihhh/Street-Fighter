package vista;

import java.awt.Color;
import java.awt.Font;
import java.io.InputStream;

import javax.swing.UIManager;

public class Estilo {

	public static final Color FONDO = new Color(18, 18, 30);
	public static final Color PANEL = new Color(10, 10, 20, 190);
	public static final Color AMARILLO = new Color(255, 200, 0);
	public static final Color ROJO = new Color(210, 40, 40);
	public static final Color AZUL = new Color(40, 120, 220);
	public static final Color VERDE = new Color(40, 160, 80);
	public static final Color GRIS = new Color(45, 45, 65);
	public static final Color VIDA = new Color(40, 200, 80);
	public static final Color ENERGIA = new Color(60, 160, 255);
	public static final Color AVISO = new Color(255, 150, 40);

	private static Font anton = cargarFuente("/fuentes/Anton-Regular.ttf");
	private static Font fira = cargarFuente("/fuentes/FiraSans-Regular.ttf");
	private static Font firaNegrita = cargarFuente("/fuentes/FiraSans-Bold.ttf");

	public static Font titulo(float tamano) {
		return anton.deriveFont(tamano);
	}

	public static Font texto(float tamano) {
		return fira.deriveFont(tamano);
	}

	public static Font negrita(float tamano) {
		return firaNegrita.deriveFont(tamano);
	}

	public static void aplicarAspecto() {
		UIManager.put("ToolTip.background", FONDO);
		UIManager.put("ToolTip.foreground", Color.WHITE);
		UIManager.put("ToolTip.font", texto(14));
		UIManager.put("OptionPane.background", FONDO);
		UIManager.put("Panel.background", FONDO);
		UIManager.put("OptionPane.messageForeground", Color.WHITE);
		UIManager.put("OptionPane.messageFont", texto(16));
		UIManager.put("OptionPane.buttonFont", negrita(15));
		UIManager.put("Button.background", ROJO);
		UIManager.put("Button.foreground", Color.WHITE);
	}

	private static Font cargarFuente(String ruta) {
		try (InputStream archivo = Estilo.class.getResourceAsStream(ruta)) {
			return Font.createFont(Font.TRUETYPE_FONT, archivo);
		} catch (Exception e) {
			return new Font("Arial", Font.BOLD, 12);
		}
	}
}
