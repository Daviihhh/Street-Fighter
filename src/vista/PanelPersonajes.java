package vista;

import java.awt.Color;
import java.util.List;

import javax.swing.BorderFactory;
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

	
	private DefaultListModel<Luchador> modeloLista;
	private JList<Luchador> listaPersonajes;

	private JLabel lblRetrato;
	private JTextField txtNombre, txtNacionalidad, txtEdad, txtEstatura, txtPeso;
	private BarraJuego barPotencia, barVelocidad, barFisico;
	private JTextArea txtDescripcion;

	private BotonJuego btnVolver;

	public PanelPersonajes() {
		setBackground(Estilo.FONDO);
		setLayout(null);

		TextoJuego lblTitulo = new TextoJuego("PERSONAJES");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(Estilo.AMARILLO);
		lblTitulo.setFont(Estilo.titulo(40));
		lblTitulo.setBounds(0, 4, 1000, 54);
		add(lblTitulo);

		// ---------- LISTA ----------
		modeloLista = new DefaultListModel<>();
		listaPersonajes = new JList<>(modeloLista);
		listaPersonajes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		listaPersonajes.setFont(Estilo.titulo(22));
		listaPersonajes.setFixedCellHeight(40);
		listaPersonajes.setBackground(new Color(20, 20, 34));
		listaPersonajes.setForeground(Color.WHITE);
		listaPersonajes.setSelectionBackground(Estilo.ROJO);
		listaPersonajes.setSelectionForeground(Color.WHITE);

		JScrollPane scrollLista = new JScrollPane(listaPersonajes);
		scrollLista.setBorder(BorderFactory.createLineBorder(Estilo.AMARILLO, 2));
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

		barPotencia = crearBarra("Potencia", 270, Estilo.ROJO);
		barVelocidad = crearBarra("Velocidad", 305, Estilo.AZUL);
		barFisico = crearBarra("Físico", 340, Estilo.VERDE);

		JLabel lblDescripcion = new JLabel("DESCRIPCIÓN");
		lblDescripcion.setForeground(Estilo.AMARILLO);
		lblDescripcion.setFont(Estilo.titulo(18));
		lblDescripcion.setBounds(290, 378, 200, 26);
		add(lblDescripcion);

		txtDescripcion = new JTextArea();
		txtDescripcion.setEditable(false);
		txtDescripcion.setLineWrap(true);
		txtDescripcion.setWrapStyleWord(true);
		txtDescripcion.setFont(Estilo.texto(15));
		txtDescripcion.setOpaque(false);
		txtDescripcion.setForeground(Color.WHITE);

		JScrollPane scrollDescripcion = new JScrollPane(txtDescripcion);
		scrollDescripcion.setOpaque(false);
		scrollDescripcion.getViewport().setOpaque(false);
		scrollDescripcion.setBorder(null);
		scrollDescripcion.setBounds(290, 405, 670, 140);
		add(scrollDescripcion);

		PanelOscuro panelFicha = new PanelOscuro();
		panelFicha.setBounds(275, 60, 700, 495);
		add(panelFicha);

		// ---------- VOLVER ----------
		btnVolver = new BotonJuego("<< VOLVER (Esc)");
		btnVolver.setToolTipText("Volver al menú");
		btnVolver.setColor(Estilo.GRIS);
		btnVolver.setBounds(40, 560, 240, 48);
		add(btnVolver);
		JLabel lblFondoMenu = new JLabel("");
		lblFondoMenu.setBounds(0, 0, 1000, 620);
		Imagenes.ponerImagen(lblFondoMenu, "/imagenes/PersonajesFondo.jpg");
		add(lblFondoMenu);
	}

	// Crea una etiqueta y su caja de texto (solo lectura) en la posición x, y
	private JTextField crearCampo(String texto, int x, int y) {
		JLabel etiqueta = new JLabel(texto);
		etiqueta.setForeground(Estilo.AMARILLO);
		etiqueta.setFont(Estilo.titulo(17));
		etiqueta.setBounds(x, y, 120, 28);
		add(etiqueta);

		JTextField campo = new JTextField();
		campo.setEditable(false);
		campo.setFont(Estilo.texto(15));
		campo.setForeground(Color.WHITE);
		campo.setBackground(new Color(20, 20, 34));
		campo.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(90, 90, 120)), BorderFactory.createEmptyBorder(0, 8, 0, 8)));
		campo.setBounds(x + 125, y, 200, 28);
		add(campo);
		return campo;
	}


	private BarraJuego crearBarra(String texto, int y, Color color) {
		JLabel etiqueta = new JLabel(texto);
		etiqueta.setForeground(Estilo.AMARILLO);
		etiqueta.setFont(Estilo.titulo(17));
		etiqueta.setBounds(290, y, 120, 28);
		add(etiqueta);

		BarraJuego barra = new BarraJuego();
		barra.setMaximum(40);
		barra.setForeground(color);
		barra.setBounds(415, y + 2, 410, 24);
		add(barra);
		return barra;
	}

	//rellenar ArrayList personajes
	public void mostrarLista(List<Luchador> personajes) {
		modeloLista.clear();
		for (Luchador luchador : personajes) {
			modeloLista.addElement(luchador);
		}
	}

	//rellenarFicha
	public void mostrarFicha(Luchador luchador) {
		lblRetrato.setIcon(Imagenes.retrato(luchador, 180, 180));
		txtNombre.setText(luchador.getNombre());
		txtNacionalidad.setText(luchador.getNacionalidad());
		txtEdad.setText(luchador.getEdad() + " años");
		txtEstatura.setText(String.valueOf(luchador.getEstatura()));
		txtPeso.setText(String.valueOf(luchador.getPeso()));
		barPotencia.setValue(luchador.getPotencia());
		barPotencia.setString(String.valueOf(luchador.getPotencia()));
		barVelocidad.setValue(luchador.getVelocidad());
		barVelocidad.setString(String.valueOf(luchador.getVelocidad()));
		barFisico.setValue(luchador.getFisico());
		barFisico.setString(String.valueOf(luchador.getFisico()));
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

