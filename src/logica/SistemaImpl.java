package logica;

import java.util.ArrayList;

import dominio.Audio;
import factory.AudioFactory;

public class SistemaImpl implements Sistema {
	private static SistemaImpl instancia;
	private ArrayList<Audio> audios;
	
	private SistemaImpl() {
		audios = new ArrayList<>();
	}
	
	public static SistemaImpl getInstancia() {
		if(instancia == null) {
			instancia = new SistemaImpl();
		}
		return instancia;
	}
	@Override
	public void agregarAudio(String[] partes) {
		Audio audio = AudioFactory.crear(partes);
		if(audio!=null) {
			audios.add(audio);
		}
	}

}
