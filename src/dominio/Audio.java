package dominio;

public abstract class Audio {
	private String titulo;
	private String rutaSonido;
	private String rutaImagen;

	public Audio(String titulo, String rutaSonido, String rutaImagen) {
		this.titulo = titulo;
		this.rutaSonido = rutaSonido;
		this.rutaImagen = rutaImagen;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getRutaSonido() {
		return rutaSonido;
	}

	public String getRutaImagen() {
		return rutaImagen;
	}

}
