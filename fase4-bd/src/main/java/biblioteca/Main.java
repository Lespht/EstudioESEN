package biblioteca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblio = new Biblioteca();
        Scanner sc = new Scanner(System.in);
        ConexionBD.crearTabla();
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

            switch (opcion) {
                case 1:
                    biblio.agregarLibro(sc);
                    break;
                case 2:
                    biblio.listarLibros();
                    break;
                case 3:
                    biblio.buscarLibro(sc);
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
}
