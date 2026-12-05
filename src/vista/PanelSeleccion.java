package vista;

import java.awt.Color;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import modelo.Luchador;

public class PanelSeleccion extends JPanel {

	private static final long serialVersionUID = 1L;
	private TextoJuego lblTitulo;
	private TextoJuego lblAviso;
	
	//Personajes
	private BotonJuego btnRyu, btnKen, btnGuile, btnChunLi, btnHonda, btnDhalsim, btnBlanka;
	private BotonJuego btnVega, btnZangief, btnDeeJay, btnTHawk, btnCammy, btnBalrog, btnSagat;
	private BotonJuego btnMBison;
	
	private BotonJuego btnVolver;
	private BotonJuego btnConfirmar;
	
	private PanelFicha panelFicha;
		
	public PanelSeleccion() {
		
		setBackground(Estilo.FONDO);
		setLayout(null);

		lblTitulo = new TextoJuego("ELIGE TU LUCHADOR");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(Estilo.AMARILLO);
		lblTitulo.setFont(Estilo.titulo(34));
		lblTitulo.setBounds(0, 4, 1000, 46);
		add(lblTitulo);

		lblAviso = new TextoJuego("");
		lblAviso.setForeground(Color.WHITE);
		lblAviso.setFont(Estilo.negrita(16));
		lblAviso.setBounds(30, 46, 560, 26);
		add(lblAviso);
		
		

		btnRyu = new BotonJuego("RYU");
		btnRyu.setColor(Estilo.GRIS);
		btnRyu.setFont(Estilo.titulo(17));
		btnRyu.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnRyu.setHorizontalTextPosition(SwingConstants.CENTER);
		btnRyu.setBounds(30, 75, 106, 151);
		add(btnRyu);

		btnKen = new BotonJuego("KEN");
		btnKen.setColor(Estilo.GRIS);
		btnKen.setFont(Estilo.titulo(17));
		btnKen.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnKen.setHorizontalTextPosition(SwingConstants.CENTER);
		btnKen.setBounds(144, 75, 106, 151);
		add(btnKen);

		btnGuile = new BotonJuego("GUILE");
		btnGuile.setColor(Estilo.GRIS);
		btnGuile.setFont(Estilo.titulo(17));
		btnGuile.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnGuile.setHorizontalTextPosition(SwingConstants.CENTER);
		btnGuile.setBounds(258, 75, 106, 151);
		add(btnGuile);

		btnChunLi = new BotonJuego("CHUN-LI");
		btnChunLi.setColor(Estilo.GRIS);
		btnChunLi.setFont(Estilo.titulo(17));
		btnChunLi.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnChunLi.setHorizontalTextPosition(SwingConstants.CENTER);
		btnChunLi.setBounds(372, 75, 106, 151);
		add(btnChunLi);

		btnHonda = new BotonJuego("HONDA");
		btnHonda.setColor(Estilo.GRIS);
		btnHonda.setFont(Estilo.titulo(17));
		btnHonda.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnHonda.setHorizontalTextPosition(SwingConstants.CENTER);
		btnHonda.setBounds(486, 75, 106, 151);
		add(btnHonda);

		btnDhalsim = new BotonJuego("DHALSIM");
		btnDhalsim.setColor(Estilo.GRIS);
		btnDhalsim.setFont(Estilo.titulo(17));
		btnDhalsim.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnDhalsim.setHorizontalTextPosition(SwingConstants.CENTER);
		btnDhalsim.setBounds(30, 234, 106, 151);
		add(btnDhalsim);

		btnBlanka = new BotonJuego("BLANKA");
		btnBlanka.setColor(Estilo.GRIS);
		btnBlanka.setFont(Estilo.titulo(17));
		btnBlanka.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnBlanka.setHorizontalTextPosition(SwingConstants.CENTER);
		btnBlanka.setBounds(144, 234, 106, 151);
		add(btnBlanka);

		btnVega = new BotonJuego("VEGA");
		btnVega.setColor(Estilo.GRIS);
		btnVega.setFont(Estilo.titulo(17));
		btnVega.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnVega.setHorizontalTextPosition(SwingConstants.CENTER);
		btnVega.setBounds(258, 234, 106, 151);
		add(btnVega);

		btnZangief = new BotonJuego("ZANGIEF");
		btnZangief.setColor(Estilo.GRIS);
		btnZangief.setFont(Estilo.titulo(17));
		btnZangief.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnZangief.setHorizontalTextPosition(SwingConstants.CENTER);
		btnZangief.setBounds(372, 234, 106, 151);
		add(btnZangief);

		btnDeeJay = new BotonJuego("DEE JAY");
		btnDeeJay.setColor(Estilo.GRIS);
		btnDeeJay.setFont(Estilo.titulo(17));
		btnDeeJay.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnDeeJay.setHorizontalTextPosition(SwingConstants.CENTER);
		btnDeeJay.setBounds(486, 234, 106, 151);
		add(btnDeeJay);

		btnTHawk = new BotonJuego("T.HAWK");
		btnTHawk.setColor(Estilo.GRIS);
		btnTHawk.setFont(Estilo.titulo(17));
		btnTHawk.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnTHawk.setHorizontalTextPosition(SwingConstants.CENTER);
		btnTHawk.setBounds(30, 393, 106, 151);
		add(btnTHawk);

		btnCammy = new BotonJuego("CAMMY");
		btnCammy.setColor(Estilo.GRIS);
		btnCammy.setFont(Estilo.titulo(17));
		btnCammy.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnCammy.setHorizontalTextPosition(SwingConstants.CENTER);
		btnCammy.setBounds(144, 393, 106, 151);
		add(btnCammy);

		btnBalrog = new BotonJuego("BALROG");
		btnBalrog.setColor(Estilo.GRIS);
		btnBalrog.setFont(Estilo.titulo(17));
		btnBalrog.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnBalrog.setHorizontalTextPosition(SwingConstants.CENTER);
		btnBalrog.setBounds(258, 393, 106, 151);
		add(btnBalrog);

		btnSagat = new BotonJuego("SAGAT");
		btnSagat.setColor(Estilo.GRIS);
		btnSagat.setFont(Estilo.titulo(17));
		btnSagat.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnSagat.setHorizontalTextPosition(SwingConstants.CENTER);
		btnSagat.setBounds(372, 393, 106, 151);
		add(btnSagat);

		btnMBison = new BotonJuego("M.BISON");
		btnMBison.setColor(Estilo.GRIS);
		btnMBison.setFont(Estilo.titulo(17));
		btnMBison.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnMBison.setHorizontalTextPosition(SwingConstants.CENTER);
		btnMBison.setBounds(486, 393, 106, 151);
		add(btnMBison);

		panelFicha = new PanelFicha();
		panelFicha.setBounds(600, 75, 380, 470);
		add(panelFicha);

		btnVolver = new BotonJuego("<< VOLVER");
		btnVolver.setToolTipText("Volver a la pantalla anterior (Esc)");
		btnVolver.setColor(Estilo.GRIS);
		btnVolver.setBounds(30, 560, 200, 48);
		add(btnVolver);

		btnConfirmar = new BotonJuego("¡A LUCHAR! >>");
		btnConfirmar.setToolTipText("Confirmar el luchador seleccionado (Intro)");
		btnConfirmar.setBounds(780, 560, 200, 48);
		add(btnConfirmar);
		
		JLabel lblFondoMenu = new JLabel("");
		lblFondoMenu.setBounds(0, 0, 1000, 620);
		Imagenes.ponerImagen(lblFondoMenu, "/imagenes/fondoSeleccion1.jpg");
		add(lblFondoMenu);
	}

	//Rellenar fotos de personajes
	public BotonJuego[] getBotonesPersonaje() {
		BotonJuego[] botones = { btnRyu, btnKen, btnGuile, btnChunLi, btnHonda, btnDhalsim, btnBlanka, btnVega, btnZangief, btnDeeJay, btnTHawk, btnCammy, btnBalrog, btnSagat, btnMBison };
		return botones;
	}

	public void ponerRetratos(List<Luchador> personajes) {
		JButton[] botones = getBotonesPersonaje();
		for (int i = 0; i < botones.length; i++) {
			botones[i].setIcon(Imagenes.retrato(personajes.get(i), 80, 80));
		}
	}
	
	 //-----Marcar disponibles o no de la lista.
	public void setDisponible(int posicion, boolean disponible) {
		JButton boton = getBotonesPersonaje()[posicion];
		boton.setEnabled(disponible);
		if (disponible) {
			boton.setToolTipText("Pulsa para ver su ficha");
		} else {
			boton.setToolTipText("Bloqueado: derrótalo en el modo historia para desbloquearlo");
		}
	}

	//cambiar borde del pj seleccionado 
	public void marcarSeleccionado(int posicion) {
		BotonJuego[] botones = getBotonesPersonaje();
		for (int i = 0; i < botones.length; i++) {
			botones[i].setSeleccionado(i == posicion);
		}
	}

	public void setTitulo(String titulo) {
		lblTitulo.setText(titulo);
	}

	public void setAviso(String aviso) {
		lblAviso.setText(aviso);
	}

	public PanelFicha getPanelFicha() {
		return panelFicha;
	}

	public JButton getBtnVolver() {
		return btnVolver;
	}

	public JButton getBtnConfirmar() {
		return btnConfirmar;
	}
}

