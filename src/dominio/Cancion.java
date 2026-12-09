package dominio;

public class Cancion extends Audio {

	private String artista;
	private String genero;

	public Cancion(String titulo,String artista, String genero, String rutaSonido, String rutaImagen) {
		super(titulo, rutaSonido, rutaImagen);
		this.artista = artista;
		this.genero = genero;
	}

	public String getArtista() {
		return artista;
	}

	public String getGenero() {
		return genero;
	}

}
