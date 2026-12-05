package vista;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

import modelo.Luchador;

public class Imagenes {

	public static void ponerImagen(JLabel label, String ruta) {
		ImageIcon imagen = new ImageIcon(Imagenes.class.getResource(ruta));
		Image escalada = imagen.getImage().getScaledInstance(label.getWidth(), label.getHeight(), Image.SCALE_DEFAULT);
		label.setIcon(new ImageIcon(escalada));
	}

	public static ImageIcon retrato(Luchador luchador, int ancho, int alto) {
		URL ruta = Imagenes.class.getResource("/img/" + luchador.getNombreImagen() + ".png");
		if (ruta != null) {
			Image imagen = new ImageIcon(ruta).getImage();
			return new ImageIcon(imagen.getScaledInstance(ancho, alto, Image.SCALE_SMOOTH));
		}
		return new ImageIcon(dibujarProvisional(luchador, ancho, alto));
	}

	public static ImageIcon animacion(Luchador luchador, String pose, int ancho, int alto) {
		URL ruta = Imagenes.class.getResource("/img/" + luchador.getNombreImagen() + "_" + pose + ".gif");
		if (ruta == null) {
			return null;
		}
		ImageIcon gif = new ImageIcon(ruta);
		double escala = Math.min(1.25, Math.min((double) ancho / gif.getIconWidth(), (double) alto / gif.getIconHeight()));
		int nuevoAncho = (int) (gif.getIconWidth() * escala);
		int nuevoAlto = (int) (gif.getIconHeight() * escala);
		return new ImageIcon(gif.getImage().getScaledInstance(nuevoAncho, nuevoAlto, Image.SCALE_DEFAULT));
	}

	public static ImageIcon retratoKO(Luchador luchador, int ancho, int alto) {
		BufferedImage imagen = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g = imagen.createGraphics();
		g.drawImage(retrato(luchador, ancho, alto).getImage(), 0, 0, null);

		g.setColor(new Color(0, 0, 0, 150));
		g.fillRect(0, 0, ancho, alto);

		g.setColor(Color.RED);
		g.setStroke(new BasicStroke(10));
		g.drawLine(10, 10, ancho - 10, alto - 10);
		g.drawLine(ancho - 10, 10, 10, alto - 10);

		g.setFont(new Font("Arial", Font.BOLD, ancho / 4));
		escribirCentrado(g, "K.O.", ancho, alto, Color.WHITE);
		g.dispose();
		return new ImageIcon(imagen);
	}

	private static BufferedImage dibujarProvisional(Luchador luchador, int ancho, int alto) {
		BufferedImage imagen = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g = imagen.createGraphics();
		g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		float tono = Math.abs(luchador.getNombre().hashCode() % 360) / 360f;
		g.setColor(Color.getHSBColor(tono, 0.6f, 0.6f));
		g.fillRect(0, 0, ancho, alto);
		g.setColor(Color.WHITE);
		g.setStroke(new BasicStroke(3));
		g.drawRect(1, 1, ancho - 3, alto - 3);

		String iniciales = luchador.getNombreImagen().substring(0, 2).toUpperCase();
		g.setFont(new Font("Arial", Font.BOLD, ancho / 3));
		escribirCentrado(g, iniciales, ancho, alto, Color.WHITE);
		g.dispose();
		return imagen;
	}

	private static void escribirCentrado(Graphics2D g, String texto, int ancho, int alto, Color color) {
		FontMetrics fm = g.getFontMetrics();
		int x = (ancho - fm.stringWidth(texto)) / 2;
		int y = (alto - fm.getHeight()) / 2 + fm.getAscent();
		g.setColor(color);
		g.drawString(texto, x, y);
	}
}

