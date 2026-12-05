package vista;

import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JLabel;

public class EtiquetaSprite extends JLabel {

	private static final long serialVersionUID = 1L;
	private boolean espejo = false;

	public void setEspejo(boolean espejo) {
		this.espejo = espejo;
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g) {
		if (espejo) {
			Graphics2D g2 = (Graphics2D) g.create();
			g2.translate(getWidth(), 0);
			g2.scale(-1, 1);
			super.paintComponent(g2);
			g2.dispose();
		} else {
			super.paintComponent(g);
		}
	}
}

