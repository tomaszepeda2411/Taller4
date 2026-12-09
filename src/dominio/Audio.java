package dominio;

public abstract class Audio {
	private String titulo;

	public Audio(String titulo) {
		this.titulo = titulo;
	}

	public String getTitulo() {
		return titulo;
	}
	
	
}
