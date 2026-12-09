package logica;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class App {

	public static void main(String[] args) {
		Sistema sistema = SistemaImpl.getInstancia();
		leerBiblioteca(sistema);
	}

	private static void leerBiblioteca(Sistema sistema) {
		try {
			Scanner scan = new Scanner(new File("biblioteca.txt"));
			while (scan.hasNextLine()) {
				String linea = scan.nextLine();
				String[] partes = linea.split(";");

			}
			scan.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

	}

}
