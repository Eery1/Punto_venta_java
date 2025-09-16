package controlador;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Categoria;

public class Ctrl_Categoria{

	public boolean guardar(Categoria categoria) {
	    boolean respuesta = false;
	    Connection cn = Conexion.conectar();
	    try {
	        String sql = "INSERT INTO categoria (nombre, descripcion, codigo, imagen) VALUES (?, ?, ?, ?)";
	        PreparedStatement consulta = cn.prepareStatement(sql);

	        consulta.setString(1, categoria.getNombre());
	        consulta.setString(2, categoria.getDescripcion());
	        consulta.setString(3, categoria.getCodigo());
	        consulta.setString(4, categoria.getImagen()); // Almacena la ruta de la imagen

	        int filasAfectadas = consulta.executeUpdate();

	        if (filasAfectadas > 0) {
	            respuesta = true;
	        }
	    } catch (SQLException e) {
	        System.out.println("Error al guardar categoría: " + e.getMessage());
	    } finally {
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
	 public List<Categoria> obtenerCategorias() {
	        List<Categoria> categorias = new ArrayList<>();
	        Connection cn = Conexion.conectar();
	        try {
	            String sql = "SELECT nombre, descripcion, codigo, imagen, estado FROM categoria";
	            PreparedStatement consulta = cn.prepareStatement(sql);
	            ResultSet rs = consulta.executeQuery();

	            while (rs.next()) {
	                String nombre = rs.getString("nombre");
	                String descripcion = rs.getString("descripcion");
	                String codigo = rs.getString("codigo");
	                String imagen = rs.getString("imagen");
	                String estado = rs.getString("estado");

	                Categoria categoria = new Categoria(nombre,codigo,imagen,estado);
	                categorias.add(categoria);
	            }
	        } catch (SQLException e) {
	            System.out.println("Error al obtener las categoría: " + e.getMessage());
	        } finally {
	            try {
	                if (cn != null) {
	                    cn.close();
	                }
	            } catch (SQLException e) {
	                System.out.println("Error al cerrar la conexión: " + e.getMessage());
	            }
	        }
	        return categorias;
	    }
	 public boolean existeCategoria(String nombre) {
		    boolean existe = false;
		    Connection cn = Conexion.conectar();
		    try {
		        String sql = "SELECT COUNT(*) FROM categoria WHERE nombre = ?";
		        PreparedStatement consulta = cn.prepareStatement(sql);
		        consulta.setString(1, nombre);
		        ResultSet rs = consulta.executeQuery();

		        if (rs.next() && rs.getInt(1) > 0) {
		            existe = true;
		        }
		    } catch (SQLException e) {
		        System.out.println("Error al verificar categoría: " + e.getMessage());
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