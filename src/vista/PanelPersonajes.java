package vista;

import java.awt.Color;
import java.awt.Font;
import java.util.List;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;

import modelo.Luchador;

public class PanelPersonajes extends JPanel {

	private static final long serialVersionUID = 1L;

	// Lista de la izquierda
	private DefaultListModel<Luchador> modeloLista;
	private JList<Luchador> listaPersonajes;

	// Ficha de la derecha: un campo por cada variable de Luchador
	private JLabel lblRetrato;
	private JTextField txtNombre;
	private JTextField txtNacionalidad;
	private JTextField txtEdad;
	private JTextField txtEstatura;
	private JTextField txtPeso;
	private JTextField txtPotencia;
	private JTextField txtVelocidad;
	private JTextField txtFisico;
	private JTextArea txtDescripcion;

	private JButton btnVolver;

	public PanelPersonajes() {
		setBackground(new Color(25, 25, 40));
		setLayout(null);

		JLabel lblTitulo = new JLabel("PERSONAJES");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(new Color(255, 200, 0));
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 30));
		lblTitulo.setBounds(0, 15, 1000, 40);
		add(lblTitulo);

		// ---------- LISTA ----------
		modeloLista = new DefaultListModel<>();
		listaPersonajes = new JList<>(modeloLista);
		listaPersonajes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		listaPersonajes.setFont(new Font("Arial", Font.BOLD, 20));
		listaPersonajes.setFixedCellHeight(40);
		listaPersonajes.setSelectionBackground(new Color(200, 40, 40));
		listaPersonajes.setSelectionForeground(Color.WHITE);

		JScrollPane scrollLista = new JScrollPane(listaPersonajes);
		scrollLista.setBounds(40, 70, 220, 475);
		add(scrollLista);

		// ---------- FICHA ----------
		lblRetrato = new JLabel("");
		lblRetrato.setBounds(290, 70, 180, 180);
		add(lblRetrato);

		txtNombre = crearCampo("Nombre", 500, 70);
		txtNacionalidad = crearCampo("Nacionalidad", 500, 105);
		txtEdad = crearCampo("Edad", 500, 140);
		txtEstatura = crearCampo("Estatura (m)", 500, 175);
		txtPeso = crearCampo("Peso (kg)", 500, 210);

		txtPotencia = crearCampo("Potencia", 290, 270);
		txtVelocidad = crearCampo("Velocidad", 290, 305);
		txtFisico = crearCampo("Físico", 290, 340);

		JLabel lblDescripcion = new JLabel("Descripción");
		lblDescripcion.setForeground(Color.WHITE);
		lblDescripcion.setFont(new Font("Arial", Font.BOLD, 15));
		lblDescripcion.setBounds(290, 380, 200, 22);
		add(lblDescripcion);

		txtDescripcion = new JTextArea();
		txtDescripcion.setEditable(false);
		txtDescripcion.setLineWrap(true);
		txtDescripcion.setWrapStyleWord(true);
		txtDescripcion.setFont(new Font("Arial", Font.PLAIN, 15));

		JScrollPane scrollDescripcion = new JScrollPane(txtDescripcion);
		scrollDescripcion.setBounds(290, 405, 670, 140);
		add(scrollDescripcion);

		// ---------- VOLVER ----------
		btnVolver = new JButton("<< VOLVER (Esc)");
		btnVolver.setToolTipText("Volver al menú");
		btnVolver.setForeground(Color.WHITE);
		btnVolver.setBackground(new Color(200, 40, 40));
		btnVolver.setFont(new Font("Arial", Font.BOLD, 18));
		btnVolver.setFocusPainted(false);
		btnVolver.setBounds(40, 560, 240, 45);
		add(btnVolver);
	}

	// Crea una etiqueta y su caja de texto (solo lectura) en la posición x, y
	private JTextField crearCampo(String texto, int x, int y) {
		JLabel etiqueta = new JLabel(texto);
		etiqueta.setForeground(Color.WHITE);
		etiqueta.setFont(new Font("Arial", Font.BOLD, 15));
		etiqueta.setBounds(x, y, 120, 28);
		add(etiqueta);

		JTextField campo = new JTextField();
		campo.setEditable(false);
		campo.setFont(new Font("Arial", Font.PLAIN, 15));
		campo.setBounds(x + 125, y, 200, 28);
		add(campo);
		return campo;
	}

	// Rellena la lista con los personajes
	public void mostrarLista(List<Luchador> personajes) {
		modeloLista.clear();
		for (Luchador luchador : personajes) {
			modeloLista.addElement(luchador);
		}
	}

	// Rellena la ficha con los datos del luchador seleccionado
	public void mostrarFicha(Luchador luchador) {
		lblRetrato.setIcon(Imagenes.retrato(luchador, 180, 180));
		txtNombre.setText(luchador.getNombre());
		txtNacionalidad.setText(luchador.getNacionalidad());
		txtEdad.setText(luchador.getEdad() + " años");
		txtEstatura.setText(String.valueOf(luchador.getEstatura()));
		txtPeso.setText(String.valueOf(luchador.getPeso()));
		txtPotencia.setText(String.valueOf(luchador.getPotencia()));
		txtVelocidad.setText(String.valueOf(luchador.getVelocidad()));
		txtFisico.setText(String.valueOf(luchador.getFisico()));
		txtDescripcion.setText(luchador.getDescripcion());
		txtDescripcion.setCaretPosition(0);
	}

	public JList<Luchador> getListaPersonajes() {
		return listaPersonajes;
	}

	public JButton getBtnVolver() {
		return btnVolver;
	}
}
