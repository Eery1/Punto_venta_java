package controlador;

import modelo.Venta;
import modelo.DetalleVenta;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ControladorVenta {

    private Connection connection;

    public ControladorVenta(Connection conexion) {
        this.connection = conexion;
    }

    // Método para procesar la venta (inserta la venta y sus detalles en la base de datos)
    public boolean procesarVenta(Venta venta) {
        String sqlVenta = "INSERT INTO venta (fecha, total, idCliente) VALUES (?, ?, ?)"; 
        String sqlDetalleVenta = "INSERT INTO detalle_venta (codigoBarras, cantidad, precio, idVenta) VALUES (?, ?, ?, ?)"; 
        String sqlActualizarStock = "UPDATE producto SET stock = stock - ? WHERE codigoBarras = ?";

        // Iniciar la transacción
        try (PreparedStatement stmtVenta = connection.prepareStatement(sqlVenta, Statement.RETURN_GENERATED_KEYS)) {
            connection.setAutoCommit(false); // Desactivar auto-commit

            // Insertar la venta
            stmtVenta.setDate(1, Date.valueOf(venta.getFecha()));
            stmtVenta.setDouble(2, venta.getTotal());
            stmtVenta.setInt(3, venta.getIdCliente());

            int filasAfectadas = stmtVenta.executeUpdate();
            if (filasAfectadas > 0) {
                try (ResultSet rs = stmtVenta.getGeneratedKeys()) {
                    if (rs.next()) {
                        int idVenta = rs.getInt(1); // ID de la venta recién insertada

                        // Insertar los detalles de la venta y actualizar el stock
                        try (PreparedStatement stmtDetalle = connection.prepareStatement(sqlDetalleVenta);
                             PreparedStatement stmtStock = connection.prepareStatement(sqlActualizarStock)) {
                             
                            // Batch update para detalles de la venta
                            for (DetalleVenta detalle : venta.getDetalles()) {
                                // Insertar detalle de la venta
                                stmtDetalle.setString(1, detalle.getCodigoBarras());
                                stmtDetalle.setInt(2, detalle.getCantidad());
                                stmtDetalle.setDouble(3, detalle.getPrecio());
                                stmtDetalle.setInt(4, idVenta);
                                stmtDetalle.addBatch();  // Agregar a batch
                                
                                // Actualizar stock en batch
                                stmtStock.setInt(1, detalle.getCantidad());
                                stmtStock.setString(2, detalle.getCodigoBarras());
                                stmtStock.addBatch(); // Agregar a batch
                            }

                            // Ejecutar batch de inserción de detalles y actualización de stock
                            stmtDetalle.executeBatch();
                            stmtStock.executeBatch();

                            // Commit de la transacción
                            connection.commit();
                            return true;
                        }
                    }
                }
            }
        } catch (SQLException e) {
            try {
                // Si ocurre un error, revertir la transacción
                connection.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                // Restaurar el auto-commit
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return false;
    }



    // Método para obtener todas las ventas
    public List<Venta> obtenerTodasLasVentas() {
        String sql = "SELECT * FROM venta";
        String sqlDetalle = "SELECT * FROM detalle_venta WHERE idVenta = ?";
        List<Venta> ventas = new ArrayList<>();

        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                Date fecha = rs.getDate("fecha");
                double total = rs.getDouble("total");
                int idCliente = rs.getInt("idCliente");

                List<DetalleVenta> detalles = new ArrayList<>();
                try (PreparedStatement stmtDetalle = connection.prepareStatement(sqlDetalle)) {
                    stmtDetalle.setInt(1, id);
                    try (ResultSet rsDetalle = stmtDetalle.executeQuery()) {
                        while (rsDetalle.next()) {
                            String codigoBarras = rsDetalle.getString("codigoBarras");
                            int cantidad = rsDetalle.getInt("cantidad");
                            double precio = rsDetalle.getDouble("precio");
                            detalles.add(new DetalleVenta(codigoBarras, cantidad, precio));
                        }
                    }
                }

                ventas.add(new Venta(id, fecha.toLocalDate(), total, idCliente, detalles));
            }
        } catch (SQLException e) {
            // Manejo adecuado de excepciones
            e.printStackTrace();
        }
        return ventas;
    }

    // Método para registrar una nueva venta y obtener su ID
    public int registrarVenta(String fecha, double total) throws SQLException {
        String sql = "INSERT INTO venta (fecha, total) VALUES (?, ?)";
        try (PreparedStatement stmtVenta = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmtVenta.setString(1, fecha);
            stmtVenta.setDouble(2, total);
            stmtVenta.executeUpdate();

            ResultSet generatedKeys = stmtVenta.getGeneratedKeys();
            if (generatedKeys.next()) {
                return generatedKeys.getInt(1); // ID de la venta
            }
        }
        throw new SQLException("Error al obtener el ID de la venta.");
    }

    // Método para obtener detalles de una venta por ID
    public List<DetalleVenta> obtenerDetallesVenta(int idVenta) throws SQLException {
        List<DetalleVenta> detalles = new ArrayList<>();
        String sql = "SELECT * FROM detalle_venta WHERE idVenta = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, idVenta);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String codigoBarras = rs.getString("codigoBarras");
                    int cantidad = rs.getInt("cantidad");
                    double precio = rs.getDouble("precio");
                    detalles.add(new DetalleVenta(codigoBarras, cantidad, precio));
                }
            }
        }
        return detalles;
    }

    // Método para registrar los productos en la venta (agrega detalles de venta)
    public boolean registrarProductos(int idVenta, List<DetalleVenta> productos) {
        String sqlDetalleVenta = "INSERT INTO detalle_venta (codigoBarras, cantidad, precio, idVenta) VALUES (?, ?, ?, ?)";
        String sqlActualizarStock = "UPDATE producto SET stock = stock - ? WHERE codigoBarras = ?";

        try (PreparedStatement stmtDetalle = connection.prepareStatement(sqlDetalleVenta)) {
            for (DetalleVenta detalle : productos) {
                // Insertar detalle de venta
                stmtDetalle.setString(1, detalle.getCodigoBarras());
                stmtDetalle.setInt(2, detalle.getCantidad());
                stmtDetalle.setDouble(3, detalle.getPrecio());
                stmtDetalle.setInt(4, idVenta);
                stmtDetalle.executeUpdate();

                // Actualizar el stock del producto
                try (PreparedStatement stmtStock = connection.prepareStatement(sqlActualizarStock)) {
                    stmtStock.setInt(1, detalle.getCantidad());
                    stmtStock.setString(2, detalle.getCodigoBarras());
                    int filasActualizadas = stmtStock.executeUpdate();
                    if (filasActualizadas == 0) {
                        throw new SQLException("Error al actualizar el stock del producto");
                    }
                }
            }
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
}
