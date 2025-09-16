package vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import controlador.ControladorBajoStock;
import modelo.Producto;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;

public class VentanaBajoStock extends JFrame {
    private JTable table;
    private JPanel contentPane;
    private ControladorBajoStock controlador;
    private JTextField txtNombre;
    private JTextField txtCategoria;
    private JTextField txtProveedor;
    private JTextField txtCodigoBarras;
    private JTextField txtUbicacion;
    private JTextField txtCantidad;

    public VentanaBajoStock() {
        // Crear la conexión a la base de datos
        Connection conexion = null;
        try {
            // Asegúrate de tener el controlador JDBC de MySQL cargado
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection("jdbc:mysql://localhost:3306/tienda", "dulce", "dulce123");

            // Inicializamos el controlador con la conexión
            controlador = new ControladorBajoStock(conexion);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "No se pudo conectar a la base de datos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Configuración básica de la ventana
        setTitle("Productos con Bajo Stock");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 860, 590);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout());

        // Panel para mostrar la tabla de bajo stock
        JPanel panel = new JPanel();
        contentPane.add(panel, BorderLayout.CENTER);

        // Crear el modelo de la tabla
        String[] columnNames = {"Código", "Nombre", "Existencia", "Ubicación"};
        DefaultTableModel model = new DefaultTableModel(null, columnNames);
        panel.setLayout(new GridLayout(0, 1, 0, 0));
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane);

        // Llamada a actualizarTabla que llenará la tabla con productos de bajo stock
        actualizarTabla();

        // Panel para los botones de interacción
        JPanel buttonPanel = new JPanel();
        contentPane.add(buttonPanel, BorderLayout.SOUTH);

        // Botón para aumentar stock
        JButton btnAumentarStock = new JButton("Aumentar Stock");
        btnAumentarStock.addActionListener(e -> aumentarStock());
        buttonPanel.add(btnAumentarStock);

        // Botón de "Actualizar"
        JButton btnNewButton = new JButton("Actualizar");
        btnNewButton.addActionListener(e -> actualizarTabla());  // Acción de actualización
        buttonPanel.add(btnNewButton);

        // Panel para ingresar datos de un nuevo producto
        JPanel inputPanel = new JPanel();
        contentPane.add(inputPanel, BorderLayout.NORTH);
        inputPanel.setLayout(new GridLayout(6, 2));

        inputPanel.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        inputPanel.add(txtNombre);

        inputPanel.add(new JLabel("Categoría:"));
        txtCategoria = new JTextField();
        inputPanel.add(txtCategoria);

        inputPanel.add(new JLabel("Proveedor:"));
        txtProveedor = new JTextField();
        inputPanel.add(txtProveedor);

        inputPanel.add(new JLabel("Código de Barras:"));
        txtCodigoBarras = new JTextField();
        inputPanel.add(txtCodigoBarras);

        inputPanel.add(new JLabel("Ubicación:"));
        txtUbicacion = new JTextField();
        inputPanel.add(txtUbicacion);

        inputPanel.add(new JLabel("Cantidad:"));
        txtCantidad = new JTextField();
        inputPanel.add(txtCantidad);
    }

    // Método para actualizar la tabla con productos de bajo stock
    public void actualizarTabla() {
        // Definir el umbral de bajo stock
        int umbral = 5;

        // Obtener los productos con bajo stock usando el controlador
        List<Producto> productos = controlador.obtenerProductosBajoStock(umbral);

        // Verificar si productos contiene datos
        if (productos == null || productos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay productos con bajo stock.");
            return;
        }

        // Obtener el modelo de la tabla
        DefaultTableModel model = (DefaultTableModel) table.getModel();

        // Limpiar la tabla antes de agregar los nuevos datos
        model.setRowCount(0);

        // Agregar los productos a la tabla
        for (Producto producto : productos) {
            model.addRow(new Object[]{producto.getCodigoBarras(), producto.getNombre(), producto.getExistencia(), producto.getUbicacion()});
        }
    }


    // Método para aumentar el stock del producto seleccionado
    private void aumentarStock() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            String codigoBarras = (String) table.getValueAt(selectedRow, 0);
            int cantidadActual = (int) table.getValueAt(selectedRow, 2);

            // Solicitar la cantidad a aumentar
            String cantidadStr = JOptionPane.showInputDialog(this, "Existencia a aumentar:", cantidadActual);

            if (cantidadStr != null && !cantidadStr.isEmpty()) {
                try {
                    int cantidadAumentada = Integer.parseInt(cantidadStr);
                    int nuevaCantidad = cantidadActual + cantidadAumentada;

                    // Llamada al controlador para actualizar la cantidad en la base de datos
                    boolean exito = controlador.aumentarStock(codigoBarras, nuevaCantidad);

                    if (exito) {
                        // Actualizar la tabla
                        actualizarTabla();
                        JOptionPane.showMessageDialog(this, "Stock actualizado con éxito.");
                    } else {
                        JOptionPane.showMessageDialog(this, "Error al actualizar el stock.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Por favor ingrese un número válido.");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un producto para aumentar el stock.");
        }
    }

    // Método para agregar un nuevo producto
   


    public static void main(String[] args) {
        // Cargar el controlador JDBC para MySQL (asegúrate de tener el JAR de MySQL Connector en tu classpath)
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "No se encontró el controlador JDBC de MySQL.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Mostrar la ventana
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    VentanaBajoStock frame = new VentanaBajoStock();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
