package vista;

import controlador.Ctrl_Producto;
import modelo.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ListaProducto extends JFrame {

    private Ctrl_Producto ctrlProducto;

    public ListaProducto() {
        setTitle("Lista de Productos");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Inicializar el controlador
        this.ctrlProducto = new Ctrl_Producto();

        // Crear panel principal
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());

        // Columnas de la tabla
        String[] columnas = {"Nombre", "Precio", "Existencia", "Categoría", "Proveedor", "Código de Barras", "Ubicación"};

        // Modelo de tabla sin datos
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        // Crear tabla
        JTable tablaProductos = new JTable(modelo);

        // Agregar tabla a un JScrollPane
        JScrollPane scrollPane = new JScrollPane(tablaProductos);

        // Crear panel de botones y campo de texto
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));

        // Campo de texto
        JTextField txtBuscar = new JTextField(20);

        // Botones
        JButton btnBuscar = new JButton("Buscar");
        JButton btnCancelar = new JButton("Cancelar");
        JButton btnImprimir = new JButton("Imprimir");

        // Agregar componentes al panel
        panelBotones.add(new JLabel("Buscar:"));
        panelBotones.add(txtBuscar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnCancelar);
        panelBotones.add(btnImprimir);

        // Agregar componentes al panel principal
        panelPrincipal.add(scrollPane, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        // Agregar panel principal al JFrame
        add(panelPrincipal);

        // Cargar los productos en la tabla al inicio
        cargarProductosEnTabla(modelo);

        // Acciones de los botones
        btnBuscar.addActionListener(e -> {
            String termino = txtBuscar.getText();
            JOptionPane.showMessageDialog(this, "Buscando: " + termino);
        });
        btnCancelar.addActionListener(e -> JOptionPane.showMessageDialog(this, "Función Cancelar en desarrollo."));
        btnImprimir.addActionListener(e -> JOptionPane.showMessageDialog(this, "Función Imprimir en desarrollo."));
    }

    private void cargarProductosEnTabla(DefaultTableModel modelo) {
        // Obtener los productos desde el controlador
        List<Producto> productos = ctrlProducto.obtenerProductos();

        // Vaciar la tabla antes de llenarla
        modelo.setRowCount(0);

        // Insertar los productos en la tabla
        for (Producto producto : productos) {
            Object[] fila = {
                    producto.getNombre(),
                    producto.getPrecio(),
                    producto.getExistencia(),
                    producto.getCategoria(),
                    producto.getProveedor(),
                    producto.getCodigoBarras(),
                    producto.getUbicacion()
            };
            modelo.addRow(fila);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ListaProducto frame = new ListaProducto();
            frame.setVisible(true);
        });
    }
}
