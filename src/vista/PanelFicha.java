package vista;

import java.awt.Color;

import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import modelo.Luchador;

public class PanelFicha extends PanelOscuro {

	private static final long serialVersionUID = 1L;

	private JLabel lblRetrato, lblNombre, lblNacionalidad, lblEdad, lblEstatura, lblPeso;
	private JProgressBar barPotencia, barVelocidad, barFisico;
	private JTextArea txtDescripcion;

	public PanelFicha() {

		setBorde(Estilo.AMARILLO);

		lblRetrato = new JLabel("");
		lblRetrato.setBounds(20, 20, 130, 130);
		add(lblRetrato);

		lblNombre = new TextoJuego("NOMBRE");
		lblNombre.setForeground(Estilo.AMARILLO);
		lblNombre.setFont(Estilo.titulo(30));
		lblNombre.setBounds(161, 14, 210, 42);
		add(lblNombre);

		lblNacionalidad = new JLabel("Nacionalidad:");
		lblNacionalidad.setForeground(Color.WHITE);
		lblNacionalidad.setFont(Estilo.texto(15));
		lblNacionalidad.setBounds(165, 60, 210, 22);
		add(lblNacionalidad);

		lblEdad = new JLabel("Edad:");
		lblEdad.setForeground(Color.WHITE);
		lblEdad.setFont(Estilo.texto(15));
		lblEdad.setBounds(165, 85, 210, 22);
		add(lblEdad);

		lblEstatura = new JLabel("Estatura:");
		lblEstatura.setForeground(Color.WHITE);
		lblEstatura.setFont(Estilo.texto(15));
		lblEstatura.setBounds(165, 110, 210, 22);
		add(lblEstatura);

		lblPeso = new JLabel("Peso:");
		lblPeso.setForeground(Color.WHITE);
		lblPeso.setFont(Estilo.texto(15));
		lblPeso.setBounds(165, 135, 210, 22);
		add(lblPeso);

		JLabel lblPotencia = new JLabel("POTENCIA");
		lblPotencia.setForeground(Estilo.AMARILLO);
		lblPotencia.setFont(Estilo.titulo(16));
		lblPotencia.setBounds(20, 168, 210, 24);
		add(lblPotencia);

		barPotencia = new BarraJuego();
		barPotencia.setMaximum(40);
		barPotencia.setForeground(Estilo.ROJO);
		barPotencia.setBounds(20, 193, 340, 22);
		add(barPotencia);

		JLabel lblVelocidad = new JLabel("VELOCIDAD");
		lblVelocidad.setForeground(Estilo.AMARILLO);
		lblVelocidad.setFont(Estilo.titulo(16));
		lblVelocidad.setBounds(20, 223, 210, 24);
		add(lblVelocidad);

		barVelocidad = new BarraJuego();
		barVelocidad.setMaximum(40);
		barVelocidad.setForeground(Estilo.AZUL);
		barVelocidad.setBounds(20, 248, 340, 22);
		add(barVelocidad);

		JLabel lblFisico = new JLabel("FÍSICO");
		lblFisico.setForeground(Estilo.AMARILLO);
		lblFisico.setFont(Estilo.titulo(16));
		lblFisico.setBounds(20, 278, 210, 24);
		add(lblFisico);

		barFisico = new BarraJuego();
		barFisico.setMaximum(40);
		barFisico.setForeground(Estilo.VERDE);
		barFisico.setBounds(20, 303, 340, 22);
		add(barFisico);

		JScrollPane scrollDescripcion = new JScrollPane();
		scrollDescripcion.setOpaque(false);
		scrollDescripcion.getViewport().setOpaque(false);
		scrollDescripcion.setBorder(null);
		scrollDescripcion.setBounds(20, 340, 340, 115);
		add(scrollDescripcion);

		txtDescripcion = new JTextArea();
		txtDescripcion.setEditable(false);
		txtDescripcion.setOpaque(false);
		txtDescripcion.setForeground(Color.WHITE);
		txtDescripcion.setLineWrap(true);
		txtDescripcion.setWrapStyleWord(true);
		txtDescripcion.setFont(Estilo.texto(15));
		scrollDescripcion.setViewportView(txtDescripcion);
	}

	public void mostrar(Luchador luchador) {
		lblRetrato.setIcon(Imagenes.retrato(luchador, 130, 130));
		lblNombre.setText(luchador.getNombre());
		lblNacionalidad.setText("Nacionalidad: " + luchador.getNacionalidad());
		lblEdad.setText("Edad: " + luchador.getEdad() + " años");
		lblEstatura.setText("Estatura: " + String.format("%.2f", luchador.getEstatura()) + " m");
		lblPeso.setText("Peso: " + luchador.getPeso() + " kg");

		barPotencia.setValue(luchador.getPotencia());
		barPotencia.setString("" + luchador.getPotencia());
		barVelocidad.setValue(luchador.getVelocidad());
		barVelocidad.setString("" + luchador.getVelocidad());
		barFisico.setValue(luchador.getFisico());
		barFisico.setString("" + luchador.getFisico());

		txtDescripcion.setText(luchador.getDescripcion());
		txtDescripcion.setCaretPosition(0);
	}
}

