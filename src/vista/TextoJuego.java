package vista;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Shape;

import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class TextoJuego extends JLabel {

	private static final long serialVersionUID = 1L;

	public TextoJuego(String texto) {
		super(texto);
		setForeground(Color.WHITE);
		setFont(Estilo.texto(16));
	}

	public TextoJuego() {
		this("");
	}

	@Override
	protected void paintComponent(Graphics g) {
		String texto = getText();
		if (texto == null || texto.isEmpty() || texto.startsWith("<html>") || getIcon() != null) {
			super.paintComponent(g);
			return;
		}

		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		FontMetrics fm = g2.getFontMetrics(getFont());

		int x = 4;
		if (getHorizontalAlignment() == SwingConstants.CENTER) {
			x = (getWidth() - fm.stringWidth(texto)) / 2;
		} else if (getHorizontalAlignment() == SwingConstants.RIGHT) {
			x = getWidth() - fm.stringWidth(texto) - 4;
		}
		int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();

		Shape forma = getFont().createGlyphVector(g2.getFontRenderContext(), texto).getOutline(x, y);
		g2.setColor(new Color(0, 0, 0, 220));
		g2.setStroke(new BasicStroke(Math.max(3, getFont().getSize() / 7f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		g2.draw(forma);
		g2.setColor(getForeground());
		g2.fill(forma);
		g2.dispose();
	}
}
