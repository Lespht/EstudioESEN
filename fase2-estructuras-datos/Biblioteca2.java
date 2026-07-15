import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca2 {
    static ArrayList<String> titulos = new ArrayList<>();
    static ArrayList<String> autores = new ArrayList<>();
    static ArrayList<String> isbns = new ArrayList<>();

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("Biblioteca Menu");
            System.out.println("1. Crear Libro");
            System.out.println("2. Listar libros");
            System.out.println("3. Buscar libro");
            System.out.println("4. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion){
                case 1:
                    agregarLibro(sc);
                    break;
                case 2:
                    listarLibros();
                    break;
                case 3:
                    buscarLibro(sc);
                    break;
                case 4:
                    System.out.println("Saliendo.");
                    break;
                default:
                    System.out.println("opcion invalida.");
            }
        } while (opcion != 4);

        sc.close();
    }
    public static int agregarLibro(Scanner sc){

        String titulo;
        String autor;
        String isbn;
        System.out.print("Titulo: ");
        titulo = sc.nextLine();
        System.out.print("Autor: ");
        autor = sc.nextLine();
        System.out.print("ISBN: ");
        isbn = sc.nextLine();
        titulos.add(titulo);
        autores.add(autor);
        isbns.add(isbn);
        return titulos.size();
    }
    public static void listarLibros(){
        if (titulos.size() == 0){
            System.out.println("Listado no encontrado.");
            return;
        }

        System.out.print("Libros disponibles:  ");

        for(int i = 0; i < titulos.size(); i++){
            System.out.print(i+1 + ": " + titulos.get(i) + " - " + autores.get(i) + " - " + isbns.get(i) + "\n");
            System.out.println("-------------------------------");
        }
    }

    public static void buscarLibro(Scanner sc){
        String titulobuscado;
        System.out.print("Titulo: ");
        titulobuscado = sc.nextLine();

        boolean encontrado = false;

        for (int i = 0; i < titulos.size(); i++){
            if (titulos.get(i).equalsIgnoreCase(titulobuscado)) {
                System.out.println("Libro encontrado");
                System.out.println("Titulo: " + titulos.get(i));
                System.out.println("Autor: " + autores.get(i));
                System.out.println("ISBN: " + isbns.get(i));
                encontrado = true;
                break;
            }
        }
        if (!encontrado){
            System.out.println("Libro no encontrado");
        }
    }

}
