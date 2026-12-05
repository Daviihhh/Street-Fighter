package vista;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JButton;

public class BotonJuego extends JButton {

	private static final long serialVersionUID = 1L;
	private Color color = Estilo.ROJO;
	private boolean seleccionado = false;

	public BotonJuego(String texto) {
		super(texto);
		setForeground(Color.WHITE);
		setFont(Estilo.titulo(20));
		setContentAreaFilled(false);
		setBorderPainted(false);
		setFocusPainted(false);
		setRolloverEnabled(true);
		setCursor(new Cursor(Cursor.HAND_CURSOR));
		addActionListener(e -> Sonido.clic());
	}

	public BotonJuego() {
		this("");
	}

	public void setColor(Color color) {
		this.color = color;
		repaint();
	}

	public void setSeleccionado(boolean seleccionado) {
		this.seleccionado = seleccionado;
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		Color base = color;
		if (!isEnabled()) {
			base = new Color(60, 60, 70);
		} else if (getModel().isPressed()) {
			base = color.darker();
		} else if (getModel().isRollover()) {
			base = color.brighter();
		}

		int ancho = getWidth() - 4;
		int alto = getHeight() - 4;
		g2.setPaint(new GradientPaint(0, 0, base.brighter(), 0, alto, base.darker()));
		g2.fillRoundRect(2, 2, ancho, alto, 18, 18);

		if (seleccionado) {
			g2.setColor(Estilo.AMARILLO);
			g2.setStroke(new BasicStroke(4));
		} else if (isEnabled() && getModel().isRollover()) {
			g2.setColor(Estilo.AMARILLO);
			g2.setStroke(new BasicStroke(2));
		} else {
			g2.setColor(new Color(0, 0, 0, 150));
			g2.setStroke(new BasicStroke(2));
		}
		g2.drawRoundRect(2, 2, ancho, alto, 18, 18);
		g2.dispose();

		super.paintComponent(g);
	}
}
