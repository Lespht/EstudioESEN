package biblioteca;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {
    private ArrayList<Libro> libros = new ArrayList<>();


    public void agregarLibro(Scanner sc){

        String titulo;
        String autor;
        String isbn;
        System.out.print("Titulo: ");
        titulo = sc.nextLine();
        System.out.print("Autor: ");
        autor = sc.nextLine();
        System.out.print("ISBN: ");
        isbn = sc.nextLine();

        String sql = "INSERT INTO libros (titulo, autor, isbn) VALUES (?, ?, ?)";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, titulo);
            pstmt.setString(2, autor);
            pstmt.setString(3, isbn);

            int filasAfectadas = pstmt.executeUpdate();
            System.out.println("Libro agregado. Filas afectadas: " + filasAfectadas);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void listarLibros() {
        String sql = "SELECT titulo, autor, isbn FROM libros";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             java.sql.ResultSet rs = pstmt.executeQuery()) {

            boolean hayLibros = false;
            System.out.println("Libros disponibles:");

            int contador = 1;
            while (rs.next()) {
                hayLibros = true;
                String titulo = rs.getString("titulo");
                String autor = rs.getString("autor");
                String isbn = rs.getString("isbn");

                System.out.println(contador + ": " + titulo + " - " + autor + " - " + isbn);
                System.out.println("-------------------------------");
                contador++;
            }

            if (!hayLibros) {
                System.out.println("Listado no encontrado.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void buscarLibro(Scanner sc) {
        String tituloBuscado;
        System.out.print("Titulo: ");
        tituloBuscado = sc.nextLine();

        String sql = "SELECT titulo, autor, isbn FROM libros WHERE titulo = ? COLLATE NOCASE";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, tituloBuscado);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Libro encontrado");
                    System.out.println("Titulo: " + rs.getString("titulo"));
                    System.out.println("Autor: " + rs.getString("autor"));
                    System.out.println("ISBN: " + rs.getString("isbn"));
                } else {
                    System.out.println("Libro no encontrado");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
