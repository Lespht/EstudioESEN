import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {
    private ArrayList<Libro> libros = new ArrayList<>();


    public int agregarLibro(Scanner sc){

        String titulo;
        String autor;
        String isbn;
        System.out.print("Titulo: ");
        titulo = sc.nextLine();
        System.out.print("Autor: ");
        autor = sc.nextLine();
        System.out.print("ISBN: ");
        isbn = sc.nextLine();
        libros.add(new Libro(titulo,autor,isbn));
        return libros.size();
    }
    public void listarLibros(){
        if (libros.size() == 0){
            System.out.println("Listado no encontrado.");
            return;
        }

        System.out.print("Libros disponibles:  ");

        for(int i = 0; i < libros.size(); i++){
            Libro libro = libros.get(i);

            System.out.print(i+1 + ": " + libro.getTitulo() + " - " + libro.getAutor()+ " - " + libro.getIsbn() + "\n");
            System.out.println("-------------------------------");
        }
    }

    public void buscarLibro(Scanner sc){
        String titulobuscado;
        System.out.print("Titulo: ");
        titulobuscado = sc.nextLine();

        boolean encontrado = false;

        for (int i = 0; i < libros.size(); i++){
            Libro libro = libros.get(i);
            if (libro.getTitulo().equalsIgnoreCase(titulobuscado)) {
                System.out.println("Libro encontrado");
                System.out.println("Titulo: " + libro.getTitulo());
                System.out.println("Autor: " + libro.getAutor());
                System.out.println("ISBN: " + libro.getIsbn());
                encontrado = true;
                break;
            }
        }
        if (!encontrado){
            System.out.println("Libro no encontrado");
        }
    }

}
