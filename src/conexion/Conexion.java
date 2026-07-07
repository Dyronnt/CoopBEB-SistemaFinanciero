package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Dyron Torres
 */

public class Conexion {

    private static final String URL      = "jdbc:oracle:thin:@localhost:1521:XE";
    private static final String USUARIO  = "ADMIN_BEB";
    private static final String PASSWORD = "admin";

    private static Connection conexion = null;

    public static Connection getConexion() {
        try {
            
            if (conexion == null || conexion.isClosed()) {
                Class.forName("oracle.jdbc.driver.OracleDriver");
                conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
                System.out.println("Conexión establecida correctamente."); 
            }
        } catch (ClassNotFoundException e) {
            System.out.println("Driver Oracle no encontrado: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return conexion;
    }

    public static void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("Conexión cerrada correctamente.");
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar conexión: " + e.getMessage());
        }
    }
}
