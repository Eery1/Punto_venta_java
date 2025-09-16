package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    // Método para conectar a la base de datos
    public static Connection conectar() {
        Connection conn = null;
        try {
            // Cambia esta URL si el puerto o la dirección del servidor son diferentes
            String url = "jdbc:mysql://localhost:3306/tienda";
            String usuario = "dulce";
            String contraseña = "dulce123";
            
            // Establecer la conexión
            conn = DriverManager.getConnection(url, usuario, contraseña);
            System.out.println("Conexión exitosa");

        } catch (SQLException e) {
            System.err.println("Error en la conexión local: " + e.getMessage());
        }

        // Retornar la conexión (puede ser null si hubo un error)
        return conn;
    }

    // Método para cerrar la conexión (opcional)
    public static void cerrarConexion(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("Conexión cerrada.");
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}
