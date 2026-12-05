package vista;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

public class Sonido {

	private static Clip clip;
	private static String cancionActual = "";
	private static boolean silenciado = false;
	private static Clip clic;
	private static int volumen = 80;

	public static void reproducir(String ruta) {
		if (ruta.equals(cancionActual)) {
			return;
		}
		parar();
		try {
			AudioInputStream audio = AudioSystem.getAudioInputStream(Sonido.class.getResource(ruta));
			clip = AudioSystem.getClip();
			clip.open(audio);
			aplicarVolumen(clip);
			if (!silenciado) {
				clip.loop(Clip.LOOP_CONTINUOUSLY);
			}
			cancionActual = ruta;
		} catch (Exception e) {
			System.out.println("No se pudo reproducir: " + ruta);
		}
	}

	public static void clic() {
		if (silenciado) {
			return;
		}
		try {
			if (clic == null) {
				clic = AudioSystem.getClip();
				clic.open(AudioSystem.getAudioInputStream(Sonido.class.getResource("/sonido/clic.wav")));
				aplicarVolumen(clic);
			}
			clic.stop();
			clic.setFramePosition(0);
			clic.start();
		} catch (Exception e) {
			System.out.println("No se pudo reproducir el clic");
		}
	}

	public static void parar() {
		if (clip != null) {
			clip.stop();
			clip.close();
		}
		cancionActual = "";
	}

	public static void cambiarSilencio() {
		silenciado = !silenciado;
		if (clip != null) {
			if (silenciado) {
				clip.stop();
			} else {
				clip.loop(Clip.LOOP_CONTINUOUSLY);
			}
		}
	}

	public static void setVolumen(int nuevoVolumen) {
		volumen = nuevoVolumen;
		aplicarVolumen(clip);
		aplicarVolumen(clic);
	}

	public static int getVolumen() {
		return volumen;
	}

	private static void aplicarVolumen(Clip sonido) {
		if (sonido == null || !sonido.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
			return;
		}
		FloatControl control = (FloatControl) sonido.getControl(FloatControl.Type.MASTER_GAIN);
		float decibelios = control.getMinimum();
		if (volumen > 0) {
			decibelios = (float) (20 * Math.log10(volumen / 100.0));
		}
		control.setValue(Math.max(control.getMinimum(), decibelios));
	}

	public static boolean isSilenciado() {
		return silenciado;
	}
}

