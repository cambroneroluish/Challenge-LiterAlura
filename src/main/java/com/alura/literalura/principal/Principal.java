package com.alura.literalura.principal;

import com.alura.literalura.model.Autor;
import com.alura.literalura.model.DatosResultados;
import com.alura.literalura.model.Libro;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LibroRepository;
import com.alura.literalura.service.API;
import com.alura.literalura.service.convertirDatos;

import java.util.Scanner;

public class Principal {
    private Scanner teclado = new Scanner(System.in);
    private API consumoApi = new API();
    private final String URL_BASE = "https://gutendex.com/books/?search=";
    private convertirDatos conversor = new convertirDatos();

    private LibroRepository repositorioLibro;
    private AutorRepository repositorioAutor; // ¡Nuevo puente!


    public Principal(LibroRepository repositorioLibro, AutorRepository repositorioAutor) {
        this.repositorioLibro = repositorioLibro;
        this.repositorioAutor = repositorioAutor;
    }

    public void muestraElMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    \n***************************************************
                    Elija la opción a través de su número:
                    1 - Buscar libro por título
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en un determinado año
                    5 - Listar libros por idioma
                    0 - Salir
                    ***************************************************
                    """;
            System.out.println(menu);

            try {
                opcion = teclado.nextInt();
                teclado.nextLine();
            } catch (Exception e) {
                System.out.println("¡Error! Por favor, digite un número válido.");
                teclado.nextLine();
                continue;
            }

            switch (opcion) {
                case 1:
                    buscarLibroWeb();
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
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        }
    }

    private void buscarLibroWeb() {
        System.out.println("Ingrese el nombre del libro que desea buscar:");
        var tituloLibro = teclado.nextLine();
        var json = consumoApi.obtenerDatos(URL_BASE + tituloLibro.replace(" ", "%20"));
        var datos = conversor.obtenerDatos(json, DatosResultados.class);

        if (datos.resultados().isEmpty()) {
            System.out.println("Libro no encontrado.");
        } else {
            var datosLibro = datos.resultados().get(0);
            var datosAutor = datosLibro.autor().get(0);


            Autor autor = new Autor(datosAutor);


            repositorioAutor.save(autor);


            Libro libro = new Libro(datosLibro, autor);


            try {
                repositorioLibro.save(libro);
                System.out.println("--------------------------------------");
                System.out.println("Libro guardado exitosamente: " + libro.getTitulo());
                System.out.println("--------------------------------------");
            } catch (Exception e) {
                System.out.println("Ocurrió un error al guardar. (Tal vez el libro ya existe).");
            }
        }
    }

    private void listarLibrosRegistrados() {
        System.out.println("\n--- LISTA DE LIBROS REGISTRADOS ---");
        var libros = repositorioLibro.findAll();
        if (libros.isEmpty()) {
            System.out.println("Aún no hay libros guardados en la base de datos.");
        } else {
            for (var libro : libros) {
                System.out.println("Título: " + libro.getTitulo() +
                        " | Autor: " + libro.getAutor().getNombre() +
                        " | Idioma: " + libro.getIdioma() +
                        " | Descargas: " + libro.getNumeroDeDescargas());
            }
        }
        System.out.println("-----------------------------------\n");
    }


    private void listarAutoresRegistrados() {
        System.out.println("\n--- LISTA DE AUTORES REGISTRADOS ---");
        var autores = repositorioAutor.findAll();
        if (autores.isEmpty()) {
            System.out.println("Aún no hay autores guardados en la base de datos.");
        } else {
            for (var autor : autores) {
                System.out.println("Autor: " + autor.getNombre() +
                        " | Nacimiento: " + autor.getFechaDeNacimiento() +
                        " | Fallecimiento: " + autor.getFechaDeFallecimiento());
            }
        }
        System.out.println("------------------------------------\n");
    }


    private void listarAutoresVivosEnAnio() {
        System.out.println("Ingrese el año que desea consultar:");
        var lectura = teclado.nextLine(); // Leemos como String primero para validar mejor

        try {
            var anio = Integer.parseInt(lectura); // Intentamos convertir a número

            // Validación de sentido común
            if (anio < 0 || anio > 2026) {
                System.out.println("Por favor, ingrese un año válido (entre 0 y 2026).");
                return;
            }


            var autoresVivos = repositorioAutor.findByFechaDeNacimientoLessThanEqualAndFechaDeFallecimientoGreaterThanEqual(anio, anio);

            if (autoresVivos.isEmpty()) {
                System.out.println("No se encontraron registros de autores vivos en el año " + anio);
            } else {
                System.out.println("\n--- AUTORES VIVOS EN EL AÑO " + anio + " ---");
                autoresVivos.forEach(a -> System.out.println(
                        " Autor: " + a.getNombre() +
                                " | Nacimiento: " + a.getFechaDeNacimiento() +
                                " | Fallecimiento: " + a.getFechaDeFallecimiento()
                ));
                System.out.println("------------------------------------------\n");
            }

        } catch (NumberFormatException e) {
            System.out.println("⚠️ Error: Debe ingresar un número entero para el año (Ejemplo: 1950).");
        }
    }


    private void listarLibrosPorIdioma() {
        System.out.println("""
                Ingrese el idioma para buscar los libros:
                es - Español
                en - Inglés
                fr - Francés
                pt - Portugués
                """);
        var idioma = teclado.nextLine();
        var libros = repositorioLibro.findByIdioma(idioma);

        if (libros.isEmpty()) {
            System.out.println("No se encontraron libros en ese idioma.");
        } else {

            long cantidad = libros.size();
            System.out.println("----------------------------------------\n");
            System.out.println("\n========================================");
            System.out.println(" ESTADÍSTICAS POR IDIOMA (" + idioma.toUpperCase() + ")");
            System.out.println("Cantidad de libros encontrados: " + cantidad);
            System.out.println("========================================\n");
            var stats = libros.stream()
                    .mapToDouble(Libro::getNumeroDeDescargas)
                    .summaryStatistics();

            System.out.println("Promedio de descargas en este idioma: " + String.format("%.2f", stats.getAverage()));
            System.out.println("Máximo de descargas: " + stats.getMax());

            libros.forEach(l -> System.out.println("Título: " + l.getTitulo() + " | Autor: " + l.getAutor().getNombre()));
        }
    }
}
