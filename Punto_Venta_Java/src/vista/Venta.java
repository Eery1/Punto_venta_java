package vista;

import java.awt.*;
import java.awt.print.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import modelo.Producto;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Venta extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textFieldCodigoProducto;
    private JTextField textFieldCntidad;
    private JTextField textFieldPago;
    private JTable table;
    private JLabel lblTotal;
    private JButton btnIngresarProducto;
    private JButton btnCobrar;
    private JButton btnEliminar;
    private JButton btnPendiente;
    private JButton btnImprimirTicket;

    private DefaultTableModel modeloTabla;
    private double totalVenta = 0.0;

    public Venta() {
        // Configuración inicial de la ventana
        setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\dulce\\Downloads\\icon.jpg"));
        setTitle("Sistema punto de venta");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 998, 750);

        // Barra de menú
        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        JMenu mnProductos = new JMenu("Productos");
        mnProductos.setForeground(new Color(255, 128, 0));
        menuBar.add(mnProductos);

        JMenu mnCorte = new JMenu("Corte");
        mnCorte.setForeground(new Color(255, 128, 0));
        menuBar.add(mnCorte);

        JMenu mnGastos = new JMenu("Gastos");
        mnGastos.setForeground(new Color(255, 128, 0));
        menuBar.add(mnGastos);

        JMenu mnCancelaciones = new JMenu("Cancelaciones");
        mnCancelaciones.setForeground(new Color(255, 128, 0));
        menuBar.add(mnCancelaciones);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout());

        // Panel superior
        JPanel panelSuperior = new JPanel();
        panelSuperior.setBackground(new Color(0, 0, 0));
        contentPane.add(panelSuperior, BorderLayout.NORTH);

        JLabel lblTitulo = new JLabel("Venta de Productos");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 17));
        panelSuperior.add(lblTitulo);

        JLabel lblFecha = new JLabel("Fecha: " + new SimpleDateFormat("dd/MM/yyyy").format(new Date()));
        lblFecha.setForeground(Color.WHITE);
        lblFecha.setFont(new Font("Tahoma", Font.PLAIN, 16));
        panelSuperior.add(lblFecha);

        JButton btnCerrar = new JButton("Cerrar punto de venta");
        btnCerrar.addActionListener(e -> dispose());
        btnCerrar.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnCerrar.setBackground(new Color(255, 117, 51));
        btnCerrar.setForeground(Color.WHITE);
        panelSuperior.add(btnCerrar);

        // Panel central
        JPanel panelCentral = new JPanel();
        contentPane.add(panelCentral, BorderLayout.CENTER);
        panelCentral.setLayout(new BorderLayout());

        // Panel de búsqueda
        JPanel panelBusqueda = new JPanel();
        panelBusqueda.setBackground(new Color(255, 128, 64));
        panelCentral.add(panelBusqueda, BorderLayout.NORTH);

        JLabel lblCodigoProducto = new JLabel("Código del Producto");
        lblCodigoProducto.setFont(new Font("Tahoma", Font.PLAIN, 16));
        panelBusqueda.add(lblCodigoProducto);

        textFieldCodigoProducto = new JTextField();
        textFieldCodigoProducto.setFont(new Font("Tahoma", Font.PLAIN, 16));
        textFieldCodigoProducto.setColumns(10);
        panelBusqueda.add(textFieldCodigoProducto);

        btnIngresarProducto = new JButton("Ingresar producto");
        btnIngresarProducto.setFont(new Font("Tahoma", Font.PLAIN, 16));
        panelBusqueda.add(btnIngresarProducto);

        JLabel lblBuscarProducto = new JLabel("cantidad");
        lblBuscarProducto.setFont(new Font("Tahoma", Font.PLAIN, 16));
        panelBusqueda.add(lblBuscarProducto);

        textFieldCntidad = new JTextField();
        textFieldCntidad.setColumns(10);
        panelBusqueda.add(textFieldCntidad);

        // Tabla de productos
        String[] columnas = { "Código de Barras", "Nombre", "Cantidad", "Precio","Existencia" };
        modeloTabla = new DefaultTableModel(columnas, 0);
        table = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(table);
        panelCentral.add(scrollPane, BorderLayout.CENTER);

        // Panel combinado para SOUTH
        JPanel panelCombinado = new JPanel();
        panelCombinado.setLayout(new BorderLayout());

        // Panel inferior
        JPanel panelInferior = new JPanel();
        panelInferior.setBackground(new Color(0, 0, 0));
        panelCombinado.add(panelInferior, BorderLayout.NORTH);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setFont(new Font("Tahoma", Font.PLAIN, 16));
        panelInferior.add(btnEliminar);

        btnPendiente = new JButton("Pendiente");
        btnPendiente.setFont(new Font("Tahoma", Font.PLAIN, 16));
        panelInferior.add(btnPendiente);

        btnCobrar = new JButton("Cobrar");
        btnCobrar.setFont(new Font("Tahoma", Font.PLAIN, 16));
        panelInferior.add(btnCobrar);

        lblTotal = new JLabel("Total: $0.00");
        lblTotal.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTotal.setForeground(Color.WHITE);
        panelInferior.add(lblTotal);

        // Panel de pago
        JPanel panelPago = new JPanel();
        panelPago.setBackground(new Color(255, 128, 0));
        panelPago.setLayout(new FlowLayout());
        panelCombinado.add(panelPago, BorderLayout.SOUTH);

        JLabel lblMetodoPago = new JLabel("Método de Pago:");
        lblMetodoPago.setFont(new Font("Tahoma", Font.PLAIN, 16));
        panelPago.add(lblMetodoPago);

        String[] metodosPago = { "Efectivo", "Tarjeta de Crédito", "Tarjeta de Débito" };
        JComboBox<String> comboBoxMetodoPago = new JComboBox<>(metodosPago);
        comboBoxMetodoPago.setFont(new Font("Tahoma", Font.PLAIN, 14));
        comboBoxMetodoPago.setForeground(Color.WHITE);
        comboBoxMetodoPago.setBackground(Color.BLACK);
        panelPago.add(comboBoxMetodoPago);

        // Agregar el ActionListener para manejar el cambio de selección del combo box
        comboBoxMetodoPago.addActionListener(e -> {
            String metodoSeleccionado = (String) comboBoxMetodoPago.getSelectedItem();
            System.out.println("Método de pago seleccionado: " + metodoSeleccionado);
        });

        JLabel lblPago = new JLabel("Pago con:");
        lblPago.setFont(new Font("Tahoma", Font.PLAIN, 16));
        panelPago.add(lblPago);

        textFieldPago = new JTextField();
        textFieldPago.setFont(new Font("Tahoma", Font.PLAIN, 16));
        textFieldPago.setColumns(10);
        panelPago.add(textFieldPago);

        btnImprimirTicket = new JButton("Imprimir Ticket");
        btnImprimirTicket.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		imprimirTicket();
        	}
        });
        btnImprimirTicket.setFont(new Font("Tahoma", Font.PLAIN, 16));
        panelPago.add(btnImprimirTicket);

        // Agregar el panel combinado al contentPane
        contentPane.add(panelCombinado, BorderLayout.SOUTH);

        // Acciones de los botones
        btnIngresarProducto.addActionListener(e -> ingresarProducto());

        btnEliminar.addActionListener(e -> {
            int filaSeleccionada = table.getSelectedRow();
            if (filaSeleccionada != -1) {
                double precioProducto = (double) modeloTabla.getValueAt(filaSeleccionada, 3);
                modeloTabla.removeRow(filaSeleccionada);
                totalVenta -= precioProducto;
                lblTotal.setText("Total: $" + totalVenta);
            }
        });

        btnCobrar.addActionListener(e -> {
            String textoPago = textFieldPago.getText();
            if (textoPago != null && !textoPago.isEmpty()) {
                try {
                    double pago = Double.parseDouble(textoPago);
                    double cambio = pago - totalVenta;
                    lblTotal.setText("Cambio: $" + cambio);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Por favor, ingresa un valor numérico válido.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "El campo de pago no puede estar vacío.");
            }
        });
    }

    private void ingresarProducto() {
        String codigo = textFieldCodigoProducto.getText();
        String cantidadStr = textFieldCntidad.getText();

        if (codigo.isEmpty() || cantidadStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor ingresa el código y la cantidad", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validar la cantidad
        int cantidad;
        try {
            cantidad = Integer.parseInt(cantidadStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "La cantidad debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Buscar producto en la base de datos
        Producto producto = buscarProducto(codigo);

        if (producto != null) {
            if (producto.getExistencia() < cantidad) {
                JOptionPane.showMessageDialog(this, "No hay suficiente stock disponible", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Si hay suficiente stock, añadir producto a la tabla de productos
            Object[] fila = { producto.getCodigoBarras(), producto.getNombre(), cantidad, producto.getPrecio(), producto.getExistencia() };
            modeloTabla.addRow(fila);
            totalVenta += producto.getPrecio() * cantidad;
            lblTotal.setText("Total: $" + totalVenta);

            // Registrar la venta en la tabla de ventas
            registrarVentaEnTabla(codigo, producto.getNombre(), cantidad, producto.getPrecio());

            // Registrar la venta en la base de datos
            registrarVentaEnBaseDeDatos(codigo, producto.getNombre(), cantidad, producto.getPrecio(), totalVenta);

            // Actualizar la existencia del producto en la base de datos
            int nuevaExistencia = producto.getExistencia() - cantidad;
            actualizarExistenciaProducto(codigo, nuevaExistencia);

            // Actualizar la tabla visualmente para reflejar el cambio en la existencia
            actualizarTablaProducto(codigo, nuevaExistencia);
        } else {
            JOptionPane.showMessageDialog(this, "Producto no encontrado", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void registrarVentaEnTabla(String codigoBarras, String nombreProducto, int cantidad, double precio) {
        // Agregar la venta a la tabla de ventas
        Object[] venta = { codigoBarras, nombreProducto, cantidad, precio, cantidad * precio };
        modeloTabla.addRow(venta);
    }
    private void registrarVentaEnBaseDeDatos(String codigoBarras, String nombreProducto, int cantidad, double precio, double totalVenta) {
        String URL = "jdbc:mysql://localhost:3306/tienda";
        String USER = "dulce";
        String PASSWORD = "dulce123";
        
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "INSERT INTO ventas (codigoBarras, nombreProducto, cantidad, precio, totalVenta, fecha) VALUES (?, ?, ?, ?, ?, NOW())";
            
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, codigoBarras);
                stmt.setString(2, nombreProducto);
                stmt.setInt(3, cantidad);
                stmt.setDouble(4, precio);
                stmt.setDouble(5, totalVenta);
                stmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



 // Método para actualizar la tabla de productos
    private void actualizarTablaProducto(String codigo, int nuevaExistencia) {
        // Buscar la fila correspondiente en la tabla utilizando el código del producto
        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            String codigoTabla = (String) modeloTabla.getValueAt(i, 0); // Suponiendo que la primera columna es el código de barras
            if (codigoTabla.equals(codigo)) {
                // Actualizar la cantidad y existencia en la tabla
                modeloTabla.setValueAt(nuevaExistencia, i, 4); // Suponiendo que la columna 4 es 'Existencia'
                break;
            }
        }
    }



    private void finalizarVenta() {
        // Limpiar la tabla de productos para registrar una nueva venta
        modeloTabla.setRowCount(0); // Limpiar la tabla de productos

        // Restablecer el total de la venta
        totalVenta = 0;
        lblTotal.setText("Total: $0");
    }


    private Producto buscarProducto(String codigoBarras) {
        // Realizar consulta a la base de datos para obtener el producto
        String URL = "jdbc:mysql://localhost:3306/tienda";
        String USER = "dulce";
        String PASSWORD = "dulce123";
        
        Producto producto = null;
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "SELECT * FROM producto WHERE codigoBarras = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, codigoBarras);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    producto = new Producto(
                        rs.getString("codigoBarras"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("existencia"),
                        rs.getString("categoria"),  
                        rs.getString("proveedor"),  // Asumiendo que este campo existe
                        rs.getString("ubicacion")   // Asumiendo que este campo existe
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return producto;
    }


    private void actualizarExistenciaProducto(String codigo, int nuevaExistencia) {
        String URL = "jdbc:mysql://localhost:3306/tienda";
        String USER = "dulce";
        String PASSWORD = "dulce123";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "UPDATE producto SET existencia = ? WHERE codigoBarras = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, nuevaExistencia);
                stmt.setString(2, codigo);
                stmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void imprimirTicket() {
        // Lógica de impresión del ticket
        PrinterJob printerJob = PrinterJob.getPrinterJob();
        printerJob.setPrintable(new Printable() {
            public int print(Graphics graphics, PageFormat pageFormat, int pageIndex) throws PrinterException {
                if (pageIndex > 0) {
                    return NO_SUCH_PAGE;
                }
                graphics.translate((int) pageFormat.getImageableX(), (int) pageFormat.getImageableY());
                graphics.setFont(new Font("Monospaced", Font.PLAIN, 12));

                graphics.drawString("Ticket de Venta", 100, 100);
                graphics.drawString("Fecha: " + new SimpleDateFormat("dd/MM/yyyy").format(new Date()), 100, 120);
                graphics.drawString("--------------------------------------------------", 100, 140);
                
                int y = 160;
                for (int i = 0; i < modeloTabla.getRowCount(); i++) {
                    graphics.drawString(
                        modeloTabla.getValueAt(i, 0) + " " +
                        modeloTabla.getValueAt(i, 1) + " " +
                        modeloTabla.getValueAt(i, 2) + "x" +
                        modeloTabla.getValueAt(i, 3),
                        100, y
                    );
                    y += 20;
                }
                graphics.drawString("--------------------------------------------------", 100, y);
                graphics.drawString("Total: $" + totalVenta, 100, y + 20);
                return PAGE_EXISTS;
            }
        });
        if (printerJob.printDialog()) {
            try {
                printerJob.print();
            } catch (PrinterException e) {
                e.printStackTrace();
            }
        }
    }
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Venta frame = new Venta();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
 
}
