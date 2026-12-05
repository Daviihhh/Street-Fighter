package vista;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Sonido {

	private static Clip clip;
	private static String cancionActual = "";

	public static void reproducir(String ruta) {
		if (ruta.equals(cancionActual)) {
			return;
		}
		parar();
		try {
			AudioInputStream audio = AudioSystem.getAudioInputStream(Sonido.class.getResource(ruta));
			clip = AudioSystem.getClip();
			clip.open(audio);
			clip.loop(Clip.LOOP_CONTINUOUSLY);
			cancionActual = ruta;
		} catch (Exception e) {
			System.out.println("No se pudo reproducir: " + ruta);
		}
	}

	public static void parar() {
		if (clip != null) {
			clip.stop();
			clip.close();
		}
		cancionActual = "";
	}
}