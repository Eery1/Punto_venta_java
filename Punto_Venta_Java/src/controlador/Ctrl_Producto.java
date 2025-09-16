package controlador;

import modelo.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class Ctrl_Producto {

    private Connection conexion;

    public Ctrl_Producto() {
        // Inicializamos la conexión
        this.conexion = Conexion.conectar();
    }

    // Método para guardar o actualizar un producto
    public void guardarOActualizarProducto(Producto producto) {
        String sql;
        if (producto.getId() == 0) {
            sql = "INSERT INTO producto (codigoBarras, nombre, precio, existencia, categoria, proveedor, ubicacion) VALUES (?, ?, ?, ?, ?, ?, ?)";
        } else {
            sql = "UPDATE producto SET nombre = ?, precio = ?, existencia = ?, categoria = ?, proveedor = ?, ubicacion = ? WHERE id = ?";
        }

        try (PreparedStatement stmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, producto.getCodigoBarras());
            stmt.setString(2, producto.getNombre());
            stmt.setDouble(3, producto.getPrecio());
            stmt.setInt(4, producto.getExistencia());
            stmt.setString(5, producto.getCategoria());
            stmt.setString(6, producto.getProveedor());
            stmt.setString(7, producto.getUbicacion());

            if (producto.getId() != 0) {
                stmt.setInt(8, producto.getId());
            }

            int affectedRows = stmt.executeUpdate();

            if (affectedRows > 0 && producto.getId() == 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        producto.setId(generatedKeys.getInt(1)); // Asignamos el ID generado al producto
                    }
                }
            }

            JOptionPane.showMessageDialog(null, "Producto " + (producto.getId() == 0 ? "creado" : "actualizado") + " exitosamente.");
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al guardar o actualizar el producto.");
        }
    }


    // Método para obtener todos los productos
    public List<Producto> obtenerProductos() {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT * FROM producto";
        try (Statement stmt = conexion.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Producto producto = new Producto(
                        rs.getInt("id"),
                        rs.getString("codigoBarras"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("existencia"),
                        rs.getString("categoria"),
                        rs.getString("proveedor"),
                        rs.getString("ubicacion")
                );
                productos.add(producto);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener productos: " + e.getMessage());
        }
        return productos;
    }
    

    // Método para eliminar un producto
    public void eliminarProducto(String codigoBarras) {
        String sql = "DELETE FROM producto WHERE codigoBarras = ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, codigoBarras);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Producto eliminado exitosamente.");
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al eliminar el producto.");
        }
    }

    // Método para obtener productos con bajo stock
    public List<Producto> obtenerProductosBajoStock(int umbral) {
        List<Producto> productosBajoStock = new ArrayList<>();
        String sql = "SELECT * FROM producto WHERE cantidad <= ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, umbral);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Producto producto = new Producto(
                            rs.getInt("id"),
                            rs.getString("codigoBarras"),
                            rs.getString("nombre"),
                            rs.getDouble("precio"),
                            rs.getInt("existencia"),
                            rs.getString("categoria"),
                            rs.getString("proveedor"),
                            rs.getString("ubicacion")
                    );
                    productosBajoStock.add(producto);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return productosBajoStock;
    }

    // Método para obtener productos por nombre
    public List<Producto> buscarProductoPorNombre(String nombre) {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT * FROM producto WHERE nombre LIKE ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, "%" + nombre + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Producto producto = new Producto(
                            rs.getInt("id"),
                            rs.getString("codigoBarras"),
                            rs.getString("nombre"),
                            rs.getDouble("precio"),
                            rs.getInt("existencia"),
                            rs.getString("categoria"),
                            rs.getString("proveedor"),
                            rs.getString("ubicacion")
                    );
                    productos.add(producto);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return productos;
    }

    // Método para buscar producto por código de barras
    public Producto buscarProductoPorCodigoBarras(String codigoBarras) {
        Producto producto = null;
        String sql = "SELECT * FROM producto WHERE codigoBarras = ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, codigoBarras);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    producto = new Producto(
                            rs.getInt("id"),
                            rs.getString("codigoBarras"),
                            rs.getString("nombre"),
                            rs.getDouble("precio"),
                            rs.getInt("existencia"),
                            rs.getString("categoria"),
                            rs.getString("proveedor"),
                            rs.getString("ubicacion")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return producto;
    }

    // Método para actualizar la cantidad de un producto
    public void actualizarCantidadProducto(String codigoBarras, int cantidad) {
        String sql = "UPDATE producto SET cantidad = ? WHERE codigoBarras = ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, cantidad);
            stmt.setString(2, codigoBarras);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Cantidad del producto actualizada exitosamente.");
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al actualizar la cantidad del producto.");
        }
    }

    // Método para obtener productos por categoría
    public List<Producto> obtenerProductosPorCategoria(String categoria) {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT * FROM producto WHERE categoria = ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, categoria);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Producto producto = new Producto(
                            rs.getInt("id"),
                            rs.getString("codigoBarras"),
                            rs.getString("nombre"),
                            rs.getDouble("precio"),
                            rs.getInt("existencia"),
                            rs.getString("categoria"),
                            rs.getString("proveedor"),
                            rs.getString("ubicacion")
                    );
                    productos.add(producto);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return productos;
    }

    // Método para cerrar la conexión
    public void cerrarConexion() {
        Conexion.cerrarConexion(conexion);
    }

    public void insertarProductoEnBaseDeDatos(Producto producto) {
        String sql = "INSERT INTO producto (codigoBarras, nombre, precio, existencia, categoria, proveedor, ubicacion) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, producto.getCodigoBarras());
            stmt.setString(2, producto.getNombre());
            stmt.setDouble(3, producto.getPrecio());
            stmt.setInt(4, producto.getExistencia());
            stmt.setString(5, producto.getCategoria());
            stmt.setString(6, producto.getProveedor());
            stmt.setString(7, producto.getUbicacion());

            int affectedRows = stmt.executeUpdate();

            // Si la inserción fue exitosa, obtenemos el ID generado
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int generatedId = generatedKeys.getInt(1);  // Obtenemos el ID generado
                        producto.setId(generatedId);  // Asignamos el ID al producto
                    }
                }
            }

            JOptionPane.showMessageDialog(null, "Producto creado exitosamente.");
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al crear el producto.");
        }
    }

    public void editarProducto(int id, String nombre, double precio, int existencia, String categoria, String proveedor, String ubicacion) {
        String sql = "UPDATE producto SET nombre = ?, precio = ?, existencia = ?, categoria = ?, proveedor = ?, ubicacion = ? WHERE id = ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, nombre);
            stmt.setDouble(2, precio);
            stmt.setInt(3, existencia);
            stmt.setString(4, categoria);
            stmt.setString(5, proveedor);
            stmt.setString(6, ubicacion);
            stmt.setInt(7, id);

            int filasAfectadas = stmt.executeUpdate();
            
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Producto actualizado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró el producto con el ID proporcionado.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al actualizar el producto.");
        }
    }
}


