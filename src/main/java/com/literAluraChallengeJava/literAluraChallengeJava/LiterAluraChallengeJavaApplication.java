package com.literAluraChallengeJava.literAluraChallengeJava;

import com.literAluraChallengeJava.literAluraChallengeJava.dto.ApiResponse;
import com.literAluraChallengeJava.literAluraChallengeJava.dto.AutorDTO;
import com.literAluraChallengeJava.literAluraChallengeJava.dto.LibroDTO;
import com.literAluraChallengeJava.literAluraChallengeJava.modelo.Autor;
import com.literAluraChallengeJava.literAluraChallengeJava.modelo.Libro;
import com.literAluraChallengeJava.literAluraChallengeJava.repository.AutorRepository;
import com.literAluraChallengeJava.literAluraChallengeJava.repository.LibroRepository;
import com.literAluraChallengeJava.literAluraChallengeJava.service.ConsumoAPI;
import com.literAluraChallengeJava.literAluraChallengeJava.service.ConvertirDatos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@SpringBootApplication
public class LiterAluraChallengeJavaApplication implements CommandLineRunner {

	@Autowired
	private LibroRepository libroRepository;
	
	@Autowired
	private AutorRepository autorRepository;
	
	private Scanner scanner = new Scanner(System.in);
	private ConsumoAPI consumoAPI = new ConsumoAPI();
	private ConvertirDatos convertirDatos = new ConvertirDatos();
	private final String URL_BASE = "https://gutendex.com/books/";

	public static void main(String[] args) {
		SpringApplication.run(LiterAluraChallengeJavaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		mostrarMenu();
	}
	
	public void mostrarMenu() {
		var opcion = -1;
		
		while (opcion != 0) {
			var menu = """
					
					Elija la opcion a traves de su numero:
					1. Buscar libro por titulo
					2. Listar libros registrados
					3. Listar autores registrados.
					4. Listar autores vivos en un determinado año
					5. Listar libros por idioma
					0. Salir
					""";
			
			System.out.println(menu);
			
			try {
				opcion = scanner.nextInt();
				scanner.nextLine(); // Consumir el salto de línea
				
				switch (opcion) {
					case 1:
						buscarLibroPorTitulo();
						break;
					case 2:
						listarLibrosRegistrados();
						break;
					case 3:
						listarAutoresRegistrados();
						break;
					case 4:
						listarAutoresVivosEnAnio();
						break;
					case 5:
						listarLibrosPorIdioma();
						break;
					case 0:
						System.out.println("Cerrando la aplicación...");
						break;
					default:
						System.out.println("Opción inválida");
				}
			} catch (Exception e) {
				System.out.println("Error: ingrese un número válido");
				scanner.nextLine(); // Limpiar el buffer
				opcion = -1;
			}
		}
	}
	
	private void buscarLibroPorTitulo() {
		System.out.println("Ingrese el nombre del libro que desea buscar:");
		var nombreLibro = scanner.nextLine();
		
		// Construir la URL con el parámetro de búsqueda
		var json = consumoAPI.obtenerDatos(URL_BASE + "?search=" + nombreLibro.replace(" ", "%20"));
		
		// Convertir el JSON a objeto ApiResponse
		ApiResponse apiResponse = convertirDatos.convertirDatos(json, ApiResponse.class);
		
		// Verificar si hay resultados
		if (apiResponse.getResults().isEmpty()) {
			System.out.println("Libro no encontrado");
			return;
		}
		
		// Obtener el primer libro de los resultados
		LibroDTO libroDTO = apiResponse.getResults().get(0);
		
		// Verificar si el libro ya existe en la base de datos
		Optional<Libro> libroExistente = libroRepository.findByTitulo(libroDTO.getTitulo());
		
		if (libroExistente.isPresent()) {
			System.out.println("\nEl libro ya está registrado en la base de datos:");
			System.out.println(libroExistente.get());
			return;
		}
		
		// Verificar que el libro tenga autor e idioma
		if (libroDTO.getAutores() == null || libroDTO.getAutores().isEmpty()) {
			System.out.println("El libro no tiene información de autor");
			return;
		}
		
		if (libroDTO.getIdiomas() == null || libroDTO.getIdiomas().isEmpty()) {
			System.out.println("El libro no tiene información de idioma");
			return;
		}
		
		// Obtener el primer autor
		AutorDTO autorDTO = libroDTO.getAutores().get(0);
		
		// Buscar o crear el autor
		Autor autor = autorRepository.findByNombre(autorDTO.getNombre())
				.orElseGet(() -> {
					Autor nuevoAutor = new Autor(
							autorDTO.getNombre(),
							autorDTO.getAnioNacimiento(),
							autorDTO.getAnioFallecimiento()
					);
					return autorRepository.save(nuevoAutor);
				});
		
		// Obtener el primer idioma
		String idioma = libroDTO.getIdiomas().get(0);
		
		// Crear y guardar el libro
		Libro libro = new Libro(
				libroDTO.getTitulo(),
				autor,
				idioma,
				libroDTO.getNumeroDescargas()
		);
		
		libroRepository.save(libro);
		
		System.out.println("\n¡Libro guardado exitosamente!");
		System.out.println(libro);
	}
	
	private void listarLibrosRegistrados() {
		List<Libro> libros = libroRepository.findAll();
		
		if (libros.isEmpty()) {
			System.out.println("\nNo hay libros registrados");
			return;
		}
		
		System.out.println("\n----- LIBROS REGISTRADOS -----");
		libros.forEach(System.out::println);
	}
	
	private void listarAutoresRegistrados() {
		List<Autor> autores = autorRepository.findAll();
		
		if (autores.isEmpty()) {
			System.out.println("\nNo hay autores registrados");
			return;
		}
		
		System.out.println("\n----- AUTORES REGISTRADOS -----");
		autores.forEach(System.out::println);
	}
	
	private void listarAutoresVivosEnAnio() {
		System.out.println("Ingrese el año para buscar autores vivos:");
		
		try {
			var anio = scanner.nextInt();
			scanner.nextLine(); // Consumir el salto de línea
			
			List<Autor> autores = autorRepository.findAutoresVivosEnAnio(anio);
			
			if (autores.isEmpty()) {
				System.out.println("\nNo se encontraron autores vivos en el año " + anio);
				return;
			}
			
			System.out.println("\n----- AUTORES VIVOS EN EL AÑO " + anio + " -----");
			autores.forEach(System.out::println);
		} catch (Exception e) {
			System.out.println("Error: ingrese un año válido");
			scanner.nextLine();
		}
	}
	
	private void listarLibrosPorIdioma() {
		var menuIdiomas = """
				
				Ingrese el idioma para buscar los libros:
				es - español
				en - inglés
				fr - francés
				pt - portugués
				""";
		
		System.out.println(menuIdiomas);
		var idioma = scanner.nextLine();
		
		List<Libro> libros = libroRepository.findByIdioma(idioma);
		
		if (libros.isEmpty()) {
			System.out.println("\nNo se encontraron libros en el idioma: " + idioma);
			return;
		}
		
		System.out.println("\n----- LIBROS EN IDIOMA: " + idioma + " -----");
		System.out.println("Cantidad de libros: " + libros.size());
		libros.forEach(System.out::println);
	}
}
