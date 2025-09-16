package controlador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import modelo.Usuario;

public class Ctrl_Usuario {

    // Método para iniciar sesión
    public boolean logiUser(Usuario objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();  // Asegúrate de que este método devuelva una conexión válida
        String sql = "SELECT usuario, password FROM usuarios WHERE usuario = ? AND password = ?"; // Cambié la tabla a 'usuarios'

        // Verifica que la conexión no sea null
        if (cn == null) {
            JOptionPane.showMessageDialog(null, "No se pudo conectar a la base de datos.");
            return false;
        }

        try (PreparedStatement st = cn.prepareStatement(sql)) {
            // Establecer los parámetros de la consulta
            st.setString(1, objeto.getUsuario());
            st.setString(2, objeto.getPassword());

            System.out.println("Consultando en la base de datos con: Usuario: " + objeto.getUsuario() + ", Contraseña: " + objeto.getPassword());

            try (ResultSet rs = st.executeQuery()) {  // Usando try-with-resources para ResultSet
                if (rs.next()) {
                    respuesta = true;  // Si se encuentra un usuario con esa combinación de usuario y contraseña
                } else {
                    System.out.println("No se encontró el usuario o la contraseña");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al iniciar sesión: " + e.getMessage());
            e.printStackTrace();  // Para depuración
            JOptionPane.showMessageDialog(null, "Error al iniciar sesión: " + e.getMessage());
        }

        return respuesta;
    }
}
