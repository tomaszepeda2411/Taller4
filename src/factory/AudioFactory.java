package factory;

import dominio.Audio;
import dominio.Cancion;
import dominio.Podcast;

public class AudioFactory {

	public static Audio crear(String[] partes) {
		if (partes == null || partes.length != 6) {
			return null;
		}

		String tipo = partes[0].trim().toLowerCase();
		String titulo = partes[1].trim();

		try {
			switch (tipo) {
			case "cancion":
				return new Cancion(titulo, partes[2].trim(), partes[3].trim(), partes[4].trim(), partes[5].trim());
			case "podcast":
				return new Podcast(titulo, partes[2].trim(), Integer.parseInt(partes[3].trim()), partes[4].trim(),
						partes[5].trim());
			default:
				return null;
			}
		} catch (NumberFormatException e) {
			return null;
		}
	}
}
