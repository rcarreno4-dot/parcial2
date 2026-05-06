package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:oracle:thin:@//192.168.254.215:1521/ORCL";
    private static final String USER = "barberia";
    private static final String PASS = "barberia2026";
    private static Connection conn = null;

    public static Connection getConexion() {
        try {
            // Registrar el driver de Oracle (opcional en versiones nuevas, pero recomendado)
            Class.forName("oracle.jdbc.OracleDriver");
            
            // Si la conexión es nula o está cerrada, crear una nueva
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection(URL, USER, PASS);
                System.out.println("Conexión exitosa a Oracle Database");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("Error: No se encontró el driver ojdbc8.jar");
        } catch (SQLException e) {
            System.err.println("Error al conectar: " + e.getMessage());
        }
        return conn;
    }

    public static void cerrarConexion() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("Conexión cerrada.");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar: " + e.getMessage());
        }
    }
}