import java.util.Scanner;

public class Biblioteca {
    static final int MAX_LIBROS = 10;
    static String[] titulos = new String[MAX_LIBROS];
    static String[] autores = new String[MAX_LIBROS];
    static String[] isbns = new String[MAX_LIBROS];
    static int totalLibros = 0;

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
        if(totalLibros >= MAX_LIBROS){
            System.out.println("maximo de libros excedido");
            return -1;
        }
        String titulo;
        String autor;
        String isbn;
        System.out.print("Titulo: ");
        titulo = sc.nextLine();
        System.out.print("Autor: ");
        autor = sc.nextLine();
        System.out.print("ISBN: ");
        isbn = sc.nextLine();
        titulos[totalLibros] = titulo;
        autores[totalLibros] = autor;
        isbns[totalLibros] = isbn;
        totalLibros += 1;
        return totalLibros;
    }
    public static void listarLibros(){
        if (totalLibros == 0){
            System.out.println("Listado no encontrado.");
            return;
        }

        System.out.print("Libros disponibles:  ");

        for(int i = 0; i < totalLibros; i++){
            System.out.print(i+1 + ": " + titulos[i] + " - " + autores[i] + " - " + isbns[i] + "\n");
            System.out.println("-------------------------------");
        }
    }

    public static void buscarLibro(Scanner sc){
        String titulobuscado;
        System.out.print("Titulo: ");
        titulobuscado = sc.nextLine();

        boolean encontrado = false;

        for (int i = 0; i < totalLibros; i++){
            if (titulos[i].equalsIgnoreCase(titulobuscado)) {
                System.out.println("Libro encontrado");
                System.out.println("Titulo: " + titulos[i]);
                System.out.println("Autor: " + autores[i]);
                System.out.println("ISBN: " + isbns[i]);
                encontrado = true;
                break;
            }
        }
        if (!encontrado){
            System.out.println("Libro no encontrado");
        }
    }

}
