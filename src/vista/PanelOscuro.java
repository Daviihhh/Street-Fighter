package vista;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JPanel;

public class PanelOscuro extends JPanel {

	private static final long serialVersionUID = 1L;
	private Color borde = new Color(255, 255, 255, 40);

	public PanelOscuro() {
		setOpaque(false);
		setLayout(null);
		setBackground(Estilo.PANEL);
	}

	public void setBorde(Color borde) {
		this.borde = borde;
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setColor(getBackground());
		g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 24, 24);
		g2.setColor(borde);
		g2.setStroke(new BasicStroke(2));
		g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 24, 24);
		g2.dispose();
	}
}
