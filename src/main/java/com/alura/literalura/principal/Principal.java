package com.alura.literalura.principal;

import com.alura.literalura.model.Autor;
import com.alura.literalura.model.DatosLibro;


import com.alura.literalura.model.Libro;
import com.alura.literalura.repository.IAutorRepository;
import com.alura.literalura.repository.IObraRepository;
import com.alura.literalura.service.ConsumoAPI;
import com.alura.literalura.service.ConvierteDatos;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private Scanner input = new Scanner(System.in);
    private final String URL_BASE = "https://gutendex.com/books?search=";
    private ConsumoAPI consumoApi = new ConsumoAPI();
    private ConvierteDatos conversor = new ConvierteDatos();

    private IAutorRepository autorRepository;
    private IObraRepository obraRepository;




    public void muestraMenu(){
        int cod = -1;
        String menu = """
                -------MENU-------
                1 - Buscar por autor o obra.
                2 - Listar todos los libros en la Data Base.
                3 - Lista de autores en Data Base.
                4 - Autores vivos por año.
                5 - Libros por idioma.
                
                0 - Finalizar
                """;

        while(cod != 0){

            System.out.println(menu);
            cod = input.nextInt();
            input.nextLine();

            switch(cod){
                case 1:getDatosLibro();
                    break;
                case 2:
                    listarLibrosGuardados();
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
                    System.out.println("Cerrando programa...");
                    break;
                default:
                    System.out.println("Ingrese una opcion valida.");
            }
        }
    }

    private void buscarLibro(){
        System.out.println("Ingrese el nombre del Libro");

    }

    private void listarLibrosGuardados() {
        var libros = obraRepository.findAll();
        if (libros.isEmpty()) {
            System.out.println("No hay libros en la base de datos.");
        } else {
            System.out.println("\n--- BIBLIOTECA PERSONAL ---");
            libros.forEach(System.out::println);
            System.out.println("---------------------------\n");
        }
    }

    private void getDatosLibro() {
        System.out.println("Ingrese el nombre del libro: ");
        var nombreLibro = input.nextLine();
        var url = URL_BASE + nombreLibro.replace(" ", "%20");

        System.out.println("Buscando en: " + url);
        var json = consumoApi.obtenerDatos(url);


        if (json == null || json.isEmpty() || !json.contains("results")) {
            System.out.println("Error: La API no devolvió datos válidos para esta búsqueda.");
            return;
        }


        var datosBusqueda = conversor.obtenerDatos(json, DatosLibro.DatosRespuesta.class);

        Optional<DatosLibro> libroBuscado = datosBusqueda.resultados().stream()
                .filter(l -> l.titulo().toUpperCase().contains(nombreLibro.toUpperCase()))
                .findFirst();

        if (libroBuscado.isPresent()) {
            Libro libro = new Libro(libroBuscado.get());
            obraRepository.save(libro);
            System.out.println("Libro encontrado y guardado: " + libro);
        } else {
            System.out.println("No se encontraron resultados específicos.");
        }
    }

    private void listarAutoresRegistrados() {
        var autores = autorRepository.findAll();
        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados.");
        } else {
            System.out.println("\n--- AUTORES REGISTRADOS ---");
            autores.forEach(a -> System.out.println(
                    "Autor: " + a.getNombre() +
                            " (" + a.getFechaNacimiento() + " - " + a.getFechaMuerte() + ")"
            ));
        }
    }

    private void listarAutoresVivosEnAnio() {
        System.out.println("Ingrese el año que desea consultar:");
        try {
            var anio = input.nextInt();
            input.nextLine();

            List<Autor> autoresVivos = autorRepository.autoresVivosEnDeterminadoAnio(anio);

            if (autoresVivos.isEmpty()) {
                System.out.println("No se encontraron autores vivos en el año " + anio);
            } else {
                System.out.println("\n--- AUTORES VIVOS EN " + anio + " ---");
                autoresVivos.forEach(a -> System.out.println(a.getNombre()));
            }
        } catch (Exception e) {
            System.out.println("Año no válido.");
            input.nextLine();
        }
    }

    private void listarLibrosPorIdioma() {
        System.out.println("""
            Ingrese el idioma para buscar los libros:
            es - español
            en - inglés
            fr - francés
            pt - portugués
            """);
        var idioma = input.nextLine();
        var librosPorIdioma = obraRepository.findByIdioma(idioma);

        if (librosPorIdioma.isEmpty()) {
            System.out.println("No hay libros en el idioma buscado.");
        } else {

            System.out.println("Cantidad de libros en '" + idioma + "': " + librosPorIdioma.size());

            System.out.println("\n-Lista de Libros-");
            librosPorIdioma.forEach(System.out::println);
            System.out.println("\n");
        }
    }


    public Principal(IObraRepository obraRepository, IAutorRepository autorRepository) {
        this.obraRepository = obraRepository;
        this.autorRepository = autorRepository;
    }
}
