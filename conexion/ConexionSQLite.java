package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSQLite {
    
    // Ruta de nuestra base de datos. Si no existe, se crea sola en la carpeta del proyecto.
    private static String jdbcUrl = "jdbc:sqlite:universidad.db";

    // Método para conectarnos a la base de datos
    public Connection conectar() {
        Connection conexion = null;
        try {
            conexion = DriverManager.getConnection(jdbcUrl);
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
        }
        return conexion;
    }
}