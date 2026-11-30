package controlador;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

public class Teclado {

	public static void asignar(JPanel panel, int tecla, JButton boton) {
		String nombre = "tecla" + tecla;
		panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(tecla, 0), nombre);
		panel.getActionMap().put(nombre, new AbstractAction() {

			private static final long serialVersionUID = 1L;

			public void actionPerformed(ActionEvent e) {
				if (panel.isShowing() && boton.isEnabled()) {
					boton.doClick();
				}
			}
		});
	}
}
