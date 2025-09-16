package controlador;

import modelo.Producto;
import java.sql.*;
import java.util.*;

public class ControladorBajoStock {

    private Connection connection;

    // Constructor que recibe la conexión
    public ControladorBajoStock(Connection conexion) {
        this.connection = conexion;
    }

    // Método para obtener los productos con bajo stock
    public List<Producto> obtenerProductosBajoStock(int umbral) {
        List<Producto> productosBajoStock = new ArrayList<>();
        
        // Validación del umbral
        if (umbral <= 0) {
            System.err.println("El umbral de bajo stock debe ser mayor que 0");
            return productosBajoStock;
        }
        
        String sql = "SELECT * FROM producto WHERE cantidad <= ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, umbral);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Producto producto = new Producto();
                    producto.setCodigoBarras(rs.getString("codigoBarras"));
                    producto.setNombre(rs.getString("nombre"));
                    producto.setPrecio(rs.getDouble("precio"));
                    producto.setExistencia(rs.getInt("existencia"));
                    producto.setCategoria(rs.getString("categoria"));
                    producto.setProveedor(rs.getString("proveedor"));
                    producto.setUbicacion(rs.getString("ubicacion"));
                    productosBajoStock.add(producto);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener productos de bajo stock: " + e.getMessage());
            e.printStackTrace();
        }
        return productosBajoStock;
    }

    // Método para aumentar el stock de un producto
    public boolean aumentarStock(String codigoBarras, int nuevaCantidad) {
        String sql = "UPDATE producto SET cantidad = ? WHERE codigoBarras = ?";
        
        if (nuevaCantidad <= 0) {
            System.err.println("La cantidad a aumentar debe ser mayor que 0");
            return false;
        }

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, nuevaCantidad);
            stmt.setString(2, codigoBarras);

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al aumentar el stock del producto: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    // Método para agregar un nuevo producto
    public boolean agregarProducto(Producto producto) {
        String sql = "INSERT INTO producto (codigoBarras, nombre, precio, cantidad, categoria, proveedor, ubicacion) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        if (producto == null) {
            System.err.println("El producto no puede ser nulo");
            return false;
        }

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, producto.getCodigoBarras());
            stmt.setString(2, producto.getNombre());
            stmt.setDouble(3, producto.getPrecio());
            stmt.setInt(4, producto.getExistencia());
            stmt.setString(5, producto.getCategoria());
            stmt.setString(6, producto.getProveedor());
            stmt.setString(7, producto.getUbicacion());

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al agregar el producto: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    // Método para eliminar un producto
    public boolean eliminarProducto(String codigoBarras) {
        String sql = "DELETE FROM producto WHERE codigoBarras = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, codigoBarras);

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar el producto: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    // Método para obtener todos los productos
    public List<Producto> obtenerTodosLosProductos() {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT * FROM producto";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id"); // Obtener el id desde la base de datos
                String codigoBarras = rs.getString("codigoBarras");
                String nombre = rs.getString("nombre");
                double precio = rs.getDouble("precio");
                int existencia = rs.getInt("existencia");
                String categoria = rs.getString("categoria");
                String proveedor = rs.getString("proveedor");
                String ubicacion = rs.getString("ubicacion");

                // Crear el objeto Producto con todos los datos obtenidos
                Producto producto = new Producto(id, codigoBarras, nombre, precio, existencia, categoria, proveedor, ubicacion);
                productos.add(producto);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener todos los productos: " + e.getMessage());
            e.printStackTrace();
        }
        return productos;
    }
}

