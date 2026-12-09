package dominio;

public class Podcast extends Audio {
	private String nombrePodcast;
	private int numEpisodio;
	public Podcast(String titulo, String nombrePodcast, int numEpisodio) {
		super(titulo);
		this.nombrePodcast = nombrePodcast;
		this.numEpisodio = numEpisodio;
	}
	public String getNombrePodcast() {
		return nombrePodcast;
	}
	public int getNumEpisodio() {
		return numEpisodio;
	}

}
