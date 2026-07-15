package biblioteca;

import io.javalin.Javalin;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblio = new Biblioteca();
        ConexionBD.crearTabla();

        Javalin app = Javalin.create(config -> {
            config.routes.get("/libros", ctx -> {
                List<Libro> libros = biblio.obtenerLibros();
                ctx.json(libros);
            });

            config.routes.post("/libros", ctx -> {
                Libro nuevo = ctx.bodyAsClass(Libro.class);
                biblio.agregarLibro(nuevo.getTitulo(), nuevo.getAutor(), nuevo.getIsbn());
                ctx.status(201);
            });
            // En Main.java, dentro del bloque config.routes { ... }:
            config.routes.get("/libros/buscar", ctx -> {
                String titulo = ctx.queryParam("titulo");
                Libro libro = biblio.buscarPorTitulo(titulo);

                if (libro == null) {
                    ctx.status(404);
                } else {
                    ctx.json(libro);
                }
            });
        }).start(7000);
    }
}