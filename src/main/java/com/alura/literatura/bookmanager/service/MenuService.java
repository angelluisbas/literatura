package com.alura.literatura.bookmanager.service;

import com.alura.literatura.bookmanager.model.Language;
import com.alura.literatura.bookmanager.model.Author;
import com.alura.literatura.bookmanager.model.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Scanner;

@Service
public class MenuService {
    @Autowired
    private ApiService apiService;

    @Autowired
    private DatabaseService databaseService;

    private final Scanner scanner = new Scanner(System.in);

    public void displayMenu() {
        while (true) {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Buscar libros por título");
            System.out.println("2. Listar libros agregados");
            System.out.println("3. Listar autores registrados");
            System.out.println("4. Listar autores vivos en determinado año");
            System.out.println("5. Listar libros por idioma");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            int option = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (option) {
                case 1:
                    searchBookByTitle();
                    break;
                case 2:
                    listAllBooks();
                    break;
                case 3:
                    listAllAuthors();
                    break;
                case 4:
                    listAuthorsAliveInYear();
                    break;
                case 5:
                    listBooksByLanguage();
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    return;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        }
    }

    private void searchBookByTitle() {
        System.out.print("Ingrese el título del libro a buscar: ");
        String title = scanner.nextLine();

        try {
            Book book = apiService.searchBookByTitle(title);
            if (book != null) {
                System.out.println("\nLibro encontrado:");
                System.out.println("Título: " + book.getTitle());
                System.out.println("Autores: " +
                        book.getAuthors().stream()
                                .map(Author::getName)
                                .reduce((a, b) -> a + ", " + b)
                                .orElse("Desconocido"));
                System.out.println("Idiomas: " +
                        book.getLanguages().stream()
                                .map(Language::getCode)
                                .reduce((a, b) -> a + ", " + b)
                                .orElse("Desconocido"));
                System.out.println("Número de descargas: " + book.getDownloadCount());
                System.out.println("Libro guardado en la base de datos.");
            } else {
                System.out.println("No se encontraron libros con ese título.");
            }
        } catch (Exception e) {
            System.out.println("Error al buscar el libro: " + e.getMessage());
        }
    }

    private void listAllBooks() {
        List<Book> books = databaseService.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No hay libros registrados en la base de datos.");
            return;
        }

        System.out.println("\nLibros registrados:");
        books.forEach(book -> {
            System.out.println("\nTítulo: " + book.getTitle());
            System.out.println("Autores: " +
                    book.getAuthors().stream()
                            .map(Author::getName)
                            .reduce((a, b) -> a + ", " + b)
                            .orElse("Desconocido"));
            System.out.println("Idiomas: " +
                    book.getLanguages().stream()
                            .map(Language::getCode)
                            .reduce((a, b) -> a + ", " + b)
                            .orElse("Desconocido"));
            System.out.println("Descargas: " + book.getDownloadCount());
        });
    }

    private void listAllAuthors() {
        List<Author> authors = databaseService.getAllAuthors();
        if (authors.isEmpty()) {
            System.out.println("No hay autores registrados en la base de datos.");
            return;
        }

        System.out.println("\nAutores registrados:");
        authors.forEach(author -> {
            System.out.println("\nAutor: " + author.getName());
            System.out.println("Nacimiento: " +
                    (author.getBirthYear() != 0 ? author.getBirthYear() : "Desconocido"));
            System.out.println("Fallecimiento: " +
                    (author.getDeathYear() != 0 ? author.getDeathYear() :
                            author.getBirthYear() != 0 ? "Presente" : "Desconocido"));
            System.out.println("Libros: " +
                    author.getBooks().stream()
                            .map(Book::getTitle)
                            .reduce((a, b) -> a + ", " + b)
                            .orElse("Ninguno registrado"));
        });
    }

    private void listAuthorsAliveInYear() {
        System.out.print("Ingrese el año: ");
        int year = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        List<Author> authors = databaseService.getAuthorsAliveInYear(year);
        if (authors.isEmpty()) {
            System.out.println("No hay autores registrados que estuvieran vivos en " + year + ".");
            return;
        }

        System.out.println("\nAutores vivos en " + year + ":");
        authors.forEach(author -> {
            System.out.println("\nAutor: " + author.getName());
            System.out.println("Fecha de Nacimiento: " + author.getBirthYear());
            System.out.println("Fecha de Fallecimiento: " +
                    (author.getDeathYear() != 0 ? author.getDeathYear() : "Presente"));
            System.out.println("Libros: " +
                    author.getBooks().stream()
                            .map(Book::getTitle)
                            .reduce((a, b) -> a + ", " + b)
                            .orElse("Ninguno registrado"));
        });
    }

    private void listBooksByLanguage() {
        System.out.print("Ingrese el código de idioma (ej. en, es, fr): ");
        String languageCode = scanner.nextLine();

        List<Book> books = databaseService.getBooksByLanguage(languageCode);
        if (books.isEmpty()) {
            System.out.println("No hay libros registrados en el idioma '" + languageCode + "'.");
            return;
        }

        System.out.println("\nLibros en idioma '" + languageCode + "':");
        books.forEach(book -> {
            System.out.println("\nTítulo: " + book.getTitle());
            System.out.println("Autores: " +
                    book.getAuthors().stream()
                            .map(Author::getName)
                            .reduce((a, b) -> a + ", " + b)
                            .orElse("Desconocido"));
            System.out.println("Descargas: " + book.getDownloadCount());
        });
    }
}