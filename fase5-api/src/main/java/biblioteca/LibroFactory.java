package biblioteca;

public class LibroFactory {
    public static Libro crear(String titulo, String autor, String isbn) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El titulo no puede estar vacio");
        }
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("El ISBN no puede estar vacio");
        }
        return new Libro(titulo, autor, isbn);
    }
}