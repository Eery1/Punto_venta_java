package controlador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProveedorControlador {

    // Método para registrar un proveedor directamente desde el controlador
    public boolean registrarProveedor(String nombre, String contacto, String telefono, String direccion) {
        boolean respuesta = false;

        // Validar los datos ingresados
        if (nombre == null || nombre.isEmpty() ||
            contacto == null || contacto.isEmpty() ||
            telefono == null || telefono.isEmpty() ||
            direccion == null || direccion.isEmpty()) {
            System.out.println("Error: Todos los campos son obligatorios.");
            return false;
        }

        // Crear conexión
        Connection cn = Conexion.conectar();

        try {
            // Preparar consulta SQL
            String sql = "INSERT INTO proveedor (nombre, contacto, telefono, direccion) VALUES (?, ?, ?, ?)";
            PreparedStatement consulta = cn.prepareStatement(sql);
            consulta.setString(1, nombre);
            consulta.setString(2, contacto);
            consulta.setString(3, telefono);
            consulta.setString(4, direccion);

            // Ejecutar consulta
            int filasAfectadas = consulta.executeUpdate();
            if (filasAfectadas > 0) {
                respuesta = true; // Registro exitoso
            }
        } catch (SQLException e) {
            System.out.println("Error al registrar proveedor: " + e.getMessage());
        } finally {
            // Cerrar conexión
            try {
                if (cn != null) {
                    cn.close();
                }
            } catch (SQLException e) {
                System.out.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }

        return respuesta;
    }
    public boolean existeProveedor(String nombre) {
        boolean existe = false;
        Connection cn = Conexion.conectar();
        try {
            String sql = "SELECT COUNT(*) FROM proveedor WHERE nombre = ?";
            PreparedStatement consulta = cn.prepareStatement(sql);
            consulta.setString(1, nombre);
            ResultSet rs = consulta.executeQuery();

            if (rs.next() && rs.getInt(1) > 0) {
                existe = true;
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar proveedor: " + e.getMessage());
        } finally {
            try {
                if (cn != null) cn.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
        return existe;
    }


}
