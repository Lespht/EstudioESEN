package biblioteca;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionBD {
    private static Connection instancia;
    private static final String URL = "jdbc:sqlite:biblioteca.db";

    private ConexionBD() {}

    public static Connection conectar() throws SQLException {
        if (instancia == null || instancia.isClosed()) {
            instancia = DriverManager.getConnection(URL);
        }
        return instancia;
    }

    public static void crearTabla() {
        try {
            Connection conn = conectar();
            try (Statement stmt = conn.createStatement()) {
                String sql = "CREATE TABLE IF NOT EXISTS libros (id INTEGER PRIMARY KEY AUTOINCREMENT, titulo TEXT NOT NULL, autor TEXT NOT NULL, isbn TEXT NOT NULL UNIQUE)";
                stmt.execute(sql);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}