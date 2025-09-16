package vista;

import controlador.ControladorVenta;
import modelo.Venta;
import modelo.DetalleVenta;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import controlador.Conexion;

public class VentanaVentaPersistente extends JFrame {
    private JTable tablaProductos;
    private JTable tablaVentas;
    private DefaultTableModel modeloTablaProductos;
    private DefaultTableModel modeloTablaVentas;
    private JLabel lblTotal;
    private JButton btnFinalizarVenta;
    private double totalVenta = 0.0;

    private ControladorVenta controlador;

    public VentanaVentaPersistente() {
        setTitle("Sistema de Ventas Persistente");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Obtener la conexión y crear el controlador
        Connection conexion = Conexion.conectar();
        if (conexion != null) {
            controlador = new ControladorVenta(conexion);
        } else {
            System.err.println("No se pudo establecer la conexión con la base de datos.");
            return;  // Salir si no hay conexión
        }

        // Panel para la venta actual
        JPanel panelVentaActual = new JPanel(new BorderLayout());
        modeloTablaProductos = new DefaultTableModel(new String[]{"Código", "Producto", "Cantidad", "Precio"}, 0);
        tablaProductos = new JTable(modeloTablaProductos);
        panelVentaActual.add(new JScrollPane(tablaProductos), BorderLayout.CENTER);

        // Panel para total y botón de finalizar venta
        JPanel panelInferior = new JPanel(new BorderLayout());
        lblTotal = new JLabel("Total: $0.00");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        btnFinalizarVenta = new JButton("Finalizar Venta");
        panelInferior.add(lblTotal, BorderLayout.WEST);
        panelInferior.add(btnFinalizarVenta, BorderLayout.EAST);

        panelVentaActual.add(panelInferior, BorderLayout.SOUTH);

        // Panel para las ventas realizadas
        JPanel panelVentasAnteriores = new JPanel(new BorderLayout());
        modeloTablaVentas = new DefaultTableModel(new String[]{"ID Venta", "Fecha", "Total"}, 0);
        tablaVentas = new JTable(modeloTablaVentas);
        panelVentasAnteriores.setBorder(BorderFactory.createTitledBorder("Ventas Anteriores"));
        panelVentasAnteriores.add(new JScrollPane(tablaVentas), BorderLayout.CENTER);

        // Configuración principal
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, panelVentaActual, panelVentasAnteriores);
        splitPane.setResizeWeight(0.5);
        add(splitPane);

        // Acción para finalizar la venta
        btnFinalizarVenta.addActionListener(this::finalizarVenta);

        // Cargar ventas anteriores al iniciar
        cargarVentasAnteriores();
    }

    private void agregarProducto(String codigo, String producto, int cantidad, double precio) {
        modeloTablaProductos.addRow(new Object[]{codigo, producto, cantidad, precio});
        totalVenta += cantidad * precio;
        calcularTotal();
    }

    private void calcularTotal() {
        lblTotal.setText(String.format("Total: $%.2f", totalVenta));
    }

    private void finalizarVenta(ActionEvent e) {
        if (modeloTablaProductos.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No hay productos en la venta actual.");
            return;
        }

        try {
            // Registrar la venta con la fecha y el total
            String fecha = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date());
            int idVenta = controlador.registrarVenta(fecha, totalVenta);

            // Recopilar los productos de la tabla
            List<DetalleVenta> detalles = new ArrayList<>();
            for (int i = 0; i < modeloTablaProductos.getRowCount(); i++) {
                String codigo = (String) modeloTablaProductos.getValueAt(i, 0);
                String producto = (String) modeloTablaProductos.getValueAt(i, 1);
                int cantidad = (int) modeloTablaProductos.getValueAt(i, 2);
                double precio = (double) modeloTablaProductos.getValueAt(i, 3);
                detalles.add(new DetalleVenta(codigo, cantidad, precio));
            }

            // Registrar los detalles de la venta
            boolean exito = controlador.registrarProductos(idVenta, detalles);
            if (!exito) {
                throw new SQLException("Error al registrar los detalles de la venta.");
            }

            // Limpiar la tabla de productos y actualizar total
            modeloTablaProductos.setRowCount(0);
            totalVenta = 0;
            calcularTotal();

            // Recargar las ventas anteriores
            cargarVentasAnteriores();

            JOptionPane.showMessageDialog(this, "Venta registrada correctamente.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al registrar la venta: " + ex.getMessage());
        }
    }

    private void cargarVentasAnteriores() {
        modeloTablaVentas.setRowCount(0);
        try {
            for (Venta venta : controlador.obtenerTodasLasVentas()) {
                modeloTablaVentas.addRow(new Object[]{venta.getId(), venta.getFecha(), venta.getTotal()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar las ventas: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaVentaPersistente().setVisible(true));
    }
}
