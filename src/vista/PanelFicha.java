package vista;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import modelo.Luchador;

public class PanelFicha extends JPanel {

	private static final long serialVersionUID = 1L;
	private JLabel lblRetrato;
	private JLabel lblNombre;
	private JLabel lblNacionalidad;
	private JLabel lblEdad;
	private JLabel lblEstatura;
	private JLabel lblPeso;
	private JProgressBar barPotencia;
	private JProgressBar barVelocidad;
	private JProgressBar barFisico;
	private JTextArea txtDescripcion;

	public PanelFicha() {
		setBackground(new Color(40, 40, 60));
		setLayout(null);

		lblRetrato = new JLabel("");
		lblRetrato.setBounds(20, 20, 130, 130);
		add(lblRetrato);

		lblNombre = new JLabel("NOMBRE");
		lblNombre.setForeground(new Color(255, 200, 0));
		lblNombre.setFont(new Font("Arial", Font.BOLD, 22));
		lblNombre.setBounds(165, 20, 210, 30);
		add(lblNombre);

		lblNacionalidad = new JLabel("Nacionalidad:");
		lblNacionalidad.setForeground(Color.WHITE);
		lblNacionalidad.setFont(new Font("Arial", Font.PLAIN, 15));
		lblNacionalidad.setBounds(165, 60, 210, 22);
		add(lblNacionalidad);

		lblEdad = new JLabel("Edad:");
		lblEdad.setForeground(Color.WHITE);
		lblEdad.setFont(new Font("Arial", Font.PLAIN, 15));
		lblEdad.setBounds(165, 85, 210, 22);
		add(lblEdad);

		lblEstatura = new JLabel("Estatura:");
		lblEstatura.setForeground(Color.WHITE);
		lblEstatura.setFont(new Font("Arial", Font.PLAIN, 15));
		lblEstatura.setBounds(165, 110, 210, 22);
		add(lblEstatura);

		lblPeso = new JLabel("Peso:");
		lblPeso.setForeground(Color.WHITE);
		lblPeso.setFont(new Font("Arial", Font.PLAIN, 15));
		lblPeso.setBounds(165, 135, 210, 22);
		add(lblPeso);

		JLabel lblPotencia = new JLabel("Potencia");
		lblPotencia.setForeground(Color.WHITE);
		lblPotencia.setFont(new Font("Arial", Font.PLAIN, 15));
		lblPotencia.setBounds(20, 170, 210, 22);
		add(lblPotencia);

		barPotencia = new JProgressBar();
		barPotencia.setMaximum(40);
		barPotencia.setStringPainted(true);
		barPotencia.setForeground(new Color(255, 200, 0));
		barPotencia.setFont(new Font("Arial", Font.BOLD, 15));
		barPotencia.setBounds(20, 195, 340, 24);
		add(barPotencia);

		JLabel lblVelocidad = new JLabel("Velocidad");
		lblVelocidad.setForeground(Color.WHITE);
		lblVelocidad.setFont(new Font("Arial", Font.PLAIN, 15));
		lblVelocidad.setBounds(20, 225, 210, 22);
		add(lblVelocidad);

		barVelocidad = new JProgressBar();
		barVelocidad.setMaximum(40);
		barVelocidad.setStringPainted(true);
		barVelocidad.setForeground(new Color(255, 200, 0));
		barVelocidad.setFont(new Font("Arial", Font.BOLD, 15));
		barVelocidad.setBounds(20, 250, 340, 24);
		add(barVelocidad);

		JLabel lblFisico = new JLabel("Físico");
		lblFisico.setForeground(Color.WHITE);
		lblFisico.setFont(new Font("Arial", Font.PLAIN, 15));
		lblFisico.setBounds(20, 280, 210, 22);
		add(lblFisico);

		barFisico = new JProgressBar();
		barFisico.setMaximum(40);
		barFisico.setStringPainted(true);
		barFisico.setForeground(new Color(255, 200, 0));
		barFisico.setFont(new Font("Arial", Font.BOLD, 15));
		barFisico.setBounds(20, 305, 340, 24);
		add(barFisico);

		JScrollPane scrollDescripcion = new JScrollPane();
		scrollDescripcion.setBounds(20, 345, 340, 110);
		add(scrollDescripcion);

		txtDescripcion = new JTextArea();
		txtDescripcion.setEditable(false);
		txtDescripcion.setLineWrap(true);
		txtDescripcion.setWrapStyleWord(true);
		txtDescripcion.setFont(new Font("Arial", Font.PLAIN, 15));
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
