package biblioteca;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Biblioteca {

    public void agregarLibro(String titulo, String autor, String isbn) {
        String sql = "INSERT INTO libros (titulo, autor, isbn) VALUES (?, ?, ?)";
        try {
            Connection conn = ConexionBD.conectar();
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, titulo);
                pstmt.setString(2, autor);
                pstmt.setString(3, isbn);
                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Libro> obtenerLibros() {
        List<Libro> resultado = new ArrayList<>();
        String sql = "SELECT titulo, autor, isbn FROM libros";
        try {
            Connection conn = ConexionBD.conectar();

            try (PreparedStatement pstmt = conn.prepareStatement(sql);
                 ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    resultado.add(LibroFactory.crear(rs.getString("titulo"), rs.getString("autor"), rs.getString("isbn")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    // En Biblioteca.java, nuevo método sin Scanner:
    public Libro buscarPorTitulo(String titulo) {
        String sql = "SELECT titulo, autor, isbn FROM libros WHERE titulo = ? COLLATE NOCASE";
        try {
            Connection conn = ConexionBD.conectar();

             try(PreparedStatement pstmt = conn.prepareStatement(sql)) {

                 pstmt.setString(1, titulo);

                 try (ResultSet rs = pstmt.executeQuery()) {
                     if (rs.next()) {
                         return LibroFactory.crear(rs.getString("titulo"), rs.getString("autor"), rs.getString("isbn"));
                     }
                 }
             }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // no encontrado
    }

}
