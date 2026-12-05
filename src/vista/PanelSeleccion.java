package vista;

import java.awt.Color;
import java.awt.Font;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import modelo.Luchador;

public class PanelSeleccion extends JPanel {

	private static final long serialVersionUID = 1L;
	private JLabel lblTitulo;
	private JLabel lblAviso;
	
	//Personajes
	private JButton btnRyu, btnKen, btnGuile, btnChunLi, btnHonda, btnDhalsim, btnBlanka;
	private JButton btnVega, btnZangief, btnDeeJay, btnTHawk, btnCammy, btnBalrog, btnSagat;
	private JButton btnMBison;
	
	private JButton btnVolver;
	private JButton btnConfirmar;
	
	private PanelFicha panelFicha;
		
	public PanelSeleccion() {
		
		setBackground(new Color(25, 25, 40));
		setLayout(null);

		lblTitulo = new JLabel("ELIGE TU LUCHADOR");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(new Color(255, 200, 0));
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
		lblTitulo.setBounds(0, 10, 1000, 35);
		add(lblTitulo);

		lblAviso = new JLabel("");
		lblAviso.setForeground(Color.WHITE);
		lblAviso.setFont(new Font("Arial", Font.PLAIN, 15));
		lblAviso.setBounds(30, 45, 560, 22);
		add(lblAviso);
		
		

		btnRyu = new JButton("RYU");
		btnRyu.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnRyu.setHorizontalTextPosition(SwingConstants.CENTER);
		btnRyu.setForeground(Color.WHITE);
		btnRyu.setBackground(new Color(40, 40, 60));
		btnRyu.setFont(new Font("Arial", Font.BOLD, 15));
		btnRyu.setFocusPainted(false);
		btnRyu.setBounds(30, 75, 106, 151);
		add(btnRyu);

		btnKen = new JButton("KEN");
		btnKen.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnKen.setHorizontalTextPosition(SwingConstants.CENTER);
		btnKen.setForeground(Color.WHITE);
		btnKen.setBackground(new Color(40, 40, 60));
		btnKen.setFont(new Font("Arial", Font.BOLD, 15));
		btnKen.setFocusPainted(false);
		btnKen.setBounds(144, 75, 106, 151);
		add(btnKen);

		btnGuile = new JButton("GUILE");
		btnGuile.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnGuile.setHorizontalTextPosition(SwingConstants.CENTER);
		btnGuile.setForeground(Color.WHITE);
		btnGuile.setBackground(new Color(40, 40, 60));
		btnGuile.setFont(new Font("Arial", Font.BOLD, 15));
		btnGuile.setFocusPainted(false);
		btnGuile.setBounds(258, 75, 106, 151);
		add(btnGuile);

		btnChunLi = new JButton("CHUN-LI");
		btnChunLi.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnChunLi.setHorizontalTextPosition(SwingConstants.CENTER);
		btnChunLi.setForeground(Color.WHITE);
		btnChunLi.setBackground(new Color(40, 40, 60));
		btnChunLi.setFont(new Font("Arial", Font.BOLD, 15));
		btnChunLi.setFocusPainted(false);
		btnChunLi.setBounds(372, 75, 106, 151);
		add(btnChunLi);

		btnHonda = new JButton("HONDA");
		btnHonda.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnHonda.setHorizontalTextPosition(SwingConstants.CENTER);
		btnHonda.setForeground(Color.WHITE);
		btnHonda.setBackground(new Color(40, 40, 60));
		btnHonda.setFont(new Font("Arial", Font.BOLD, 15));
		btnHonda.setFocusPainted(false);
		btnHonda.setBounds(486, 75, 106, 151);
		add(btnHonda);

		btnDhalsim = new JButton("DHALSIM");
		btnDhalsim.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnDhalsim.setHorizontalTextPosition(SwingConstants.CENTER);
		btnDhalsim.setForeground(Color.WHITE);
		btnDhalsim.setBackground(new Color(40, 40, 60));
		btnDhalsim.setFont(new Font("Arial", Font.BOLD, 15));
		btnDhalsim.setFocusPainted(false);
		btnDhalsim.setBounds(30, 234, 106, 151);
		add(btnDhalsim);

		btnBlanka = new JButton("BLANKA");
		btnBlanka.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnBlanka.setHorizontalTextPosition(SwingConstants.CENTER);
		btnBlanka.setForeground(Color.WHITE);
		btnBlanka.setBackground(new Color(40, 40, 60));
		btnBlanka.setFont(new Font("Arial", Font.BOLD, 15));
		btnBlanka.setFocusPainted(false);
		btnBlanka.setBounds(144, 234, 106, 151);
		add(btnBlanka);

		btnVega = new JButton("VEGA");
		btnVega.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnVega.setHorizontalTextPosition(SwingConstants.CENTER);
		btnVega.setForeground(Color.WHITE);
		btnVega.setBackground(new Color(40, 40, 60));
		btnVega.setFont(new Font("Arial", Font.BOLD, 15));
		btnVega.setFocusPainted(false);
		btnVega.setBounds(258, 234, 106, 151);
		add(btnVega);

		btnZangief = new JButton("ZANGIEF");
		btnZangief.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnZangief.setHorizontalTextPosition(SwingConstants.CENTER);
		btnZangief.setForeground(Color.WHITE);
		btnZangief.setBackground(new Color(40, 40, 60));
		btnZangief.setFont(new Font("Arial", Font.BOLD, 15));
		btnZangief.setFocusPainted(false);
		btnZangief.setBounds(372, 234, 106, 151);
		add(btnZangief);

		btnDeeJay = new JButton("DEE JAY");
		btnDeeJay.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnDeeJay.setHorizontalTextPosition(SwingConstants.CENTER);
		btnDeeJay.setForeground(Color.WHITE);
		btnDeeJay.setBackground(new Color(40, 40, 60));
		btnDeeJay.setFont(new Font("Arial", Font.BOLD, 15));
		btnDeeJay.setFocusPainted(false);
		btnDeeJay.setBounds(486, 234, 106, 151);
		add(btnDeeJay);

		btnTHawk = new JButton("T.HAWK");
		btnTHawk.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnTHawk.setHorizontalTextPosition(SwingConstants.CENTER);
		btnTHawk.setForeground(Color.WHITE);
		btnTHawk.setBackground(new Color(40, 40, 60));
		btnTHawk.setFont(new Font("Arial", Font.BOLD, 15));
		btnTHawk.setFocusPainted(false);
		btnTHawk.setBounds(30, 393, 106, 151);
		add(btnTHawk);

		btnCammy = new JButton("CAMMY");
		btnCammy.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnCammy.setHorizontalTextPosition(SwingConstants.CENTER);
		btnCammy.setForeground(Color.WHITE);
		btnCammy.setBackground(new Color(40, 40, 60));
		btnCammy.setFont(new Font("Arial", Font.BOLD, 15));
		btnCammy.setFocusPainted(false);
		btnCammy.setBounds(144, 393, 106, 151);
		add(btnCammy);

		btnBalrog = new JButton("BALROG");
		btnBalrog.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnBalrog.setHorizontalTextPosition(SwingConstants.CENTER);
		btnBalrog.setForeground(Color.WHITE);
		btnBalrog.setBackground(new Color(40, 40, 60));
		btnBalrog.setFont(new Font("Arial", Font.BOLD, 15));
		btnBalrog.setFocusPainted(false);
		btnBalrog.setBounds(258, 393, 106, 151);
		add(btnBalrog);

		btnSagat = new JButton("SAGAT");
		btnSagat.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnSagat.setHorizontalTextPosition(SwingConstants.CENTER);
		btnSagat.setForeground(Color.WHITE);
		btnSagat.setBackground(new Color(40, 40, 60));
		btnSagat.setFont(new Font("Arial", Font.BOLD, 15));
		btnSagat.setFocusPainted(false);
		btnSagat.setBounds(372, 393, 106, 151);
		add(btnSagat);

		btnMBison = new JButton("M.BISON");
		btnMBison.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnMBison.setHorizontalTextPosition(SwingConstants.CENTER);
		btnMBison.setForeground(Color.WHITE);
		btnMBison.setBackground(new Color(40, 40, 60));
		btnMBison.setFont(new Font("Arial", Font.BOLD, 15));
		btnMBison.setFocusPainted(false);
		btnMBison.setBounds(486, 393, 106, 151);
		add(btnMBison);

		panelFicha = new PanelFicha();
		panelFicha.setBounds(600, 75, 380, 470);
		add(panelFicha);

		btnVolver = new JButton("<< VOLVER");
		btnVolver.setToolTipText("Volver a la pantalla anterior (Esc)");
		btnVolver.setForeground(Color.WHITE);
		btnVolver.setBackground(new Color(200, 40, 40));
		btnVolver.setFont(new Font("Arial", Font.BOLD, 18));
		btnVolver.setFocusPainted(false);
		btnVolver.setBounds(30, 560, 200, 45);
		add(btnVolver);

		btnConfirmar = new JButton("¡A LUCHAR! >>");
		btnConfirmar.setToolTipText("Confirmar el luchador seleccionado (Intro)");
		btnConfirmar.setForeground(Color.WHITE);
		btnConfirmar.setBackground(new Color(200, 40, 40));
		btnConfirmar.setFont(new Font("Arial", Font.BOLD, 18));
		btnConfirmar.setFocusPainted(false);
		btnConfirmar.setBounds(780, 560, 200, 45);
		add(btnConfirmar);
		
		JLabel lblFondoMenu = new JLabel("");
		lblFondoMenu.setBounds(0, 0, 1000, 620);
		Imagenes.ponerImagen(lblFondoMenu, "/imagenes/fondoSeleccion1.jpg");
		add(lblFondoMenu);
	}

	//Rellenar fotos de personajes
	public JButton[] getBotonesPersonaje() {
		JButton[] botones = { btnRyu, btnKen, btnGuile, btnChunLi, btnHonda, btnDhalsim, btnBlanka, btnVega, btnZangief, btnDeeJay, btnTHawk, btnCammy, btnBalrog, btnSagat, btnMBison };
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
		JButton[] botones = getBotonesPersonaje();
		for (int i = 0; i < botones.length; i++) {
			if (i == posicion) {
				botones[i].setBorder(BorderFactory.createLineBorder(new Color(255, 200, 0), 4));
			} else {
				botones[i].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));
			}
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
