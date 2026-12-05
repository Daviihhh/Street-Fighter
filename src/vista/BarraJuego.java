package vista;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Shape;

import javax.swing.JProgressBar;

public class BarraJuego extends JProgressBar {

	private static final long serialVersionUID = 1L;

	public BarraJuego() {
		setForeground(Estilo.VIDA);
		setFont(Estilo.negrita(14));
		setStringPainted(true);
		setBorderPainted(false);
		setOpaque(false);
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		int ancho = getWidth() - 2;
		int alto = getHeight() - 2;
		int curva = alto;

		g2.setColor(new Color(0, 0, 0, 170));
		g2.fillRoundRect(1, 1, ancho, alto, curva, curva);

		int relleno = (int) (ancho * getPercentComplete());
		if (relleno > 0) {
			Color color = getForeground();
			g2.setPaint(new GradientPaint(0, 0, color.brighter(), 0, alto, color.darker()));
			g2.fillRoundRect(1, 1, relleno, alto, curva, curva);
		}

		g2.setColor(new Color(255, 255, 255, 120));
		g2.setStroke(new BasicStroke(1.5f));
		g2.drawRoundRect(1, 1, ancho, alto, curva, curva);

		if (isStringPainted() && getString() != null) {
			FontMetrics fm = g2.getFontMetrics(getFont());
			int x = (getWidth() - fm.stringWidth(getString())) / 2;
			int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
			Shape forma = getFont().createGlyphVector(g2.getFontRenderContext(), getString()).getOutline(x, y);
			g2.setColor(new Color(0, 0, 0, 200));
			g2.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
			g2.draw(forma);
			g2.setColor(Color.WHITE);
			g2.fill(forma);
		}
		g2.dispose();
	}
}
