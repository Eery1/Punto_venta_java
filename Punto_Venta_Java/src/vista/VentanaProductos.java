package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import controlador.Ctrl_Producto;
import modelo.Producto;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class VentanaProductos extends JFrame {

    private JTextField textFieldId;
    private JTextField textFieldCodigoBarras;
    private JTextField textFieldNombre;
    private JTextField textFieldPrecio;
    private JTextField textFieldCantidad;
    private JTextField textFieldCategoria;
    private JTextField textFieldProveedor;
    private JTextField textFieldUbicacion;
    private JButton botonCrearProducto, botonEditarProducto, botonEliminarProducto;
    private Ctrl_Producto controladorProducto;
    private JTable tableProductos;
    private DefaultTableModel tableModel;
    private Producto productoSeleccionado;

    public VentanaProductos() {
        controladorProducto = new Ctrl_Producto();
        setTitle("Ventana Productos");
        setSize(600, 450); // Tamaño de la ventana ajustado
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel de campos de texto
        JPanel panelCampos = crearPanelCampos();

        // Botones para crear, editar y eliminar productos
        JPanel panelBotones = new JPanel();
        botonCrearProducto = new JButton("Crear Producto");
        botonEditarProducto = new JButton("Editar Producto");
        botonEliminarProducto = new JButton("Eliminar Producto");
        panelBotones.add(botonCrearProducto);
        panelBotones.add(botonEditarProducto);
        panelBotones.add(botonEliminarProducto);

        panelCampos.add(panelBotones);
        add(panelCampos, BorderLayout.NORTH);

        // Inicializar tabla de productos con DefaultTableModel
        String[] columnNames = {"ID", "Código de Barras", "Nombre", "Precio", "Cantidad", "Categoría", "Proveedor", "Ubicación"};
        tableModel = new DefaultTableModel(null, columnNames);
        tableProductos = new JTable(tableModel);

        // Configurar para permitir selección de filas y columnas
        tableProductos.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        tableProductos.setColumnSelectionAllowed(true);  // Permitir seleccionar columnas
        tableProductos.setRowSelectionAllowed(true);     // Permitir seleccionar filas

        JScrollPane scrollPane = new JScrollPane(tableProductos);
        add(scrollPane, BorderLayout.CENTER);
        cargarProductos();

        // Acción del botón para crear un producto
        botonCrearProducto.addActionListener(this::crearProductoDesdeCampos);

        // Acción del botón para editar un producto
        botonEditarProducto.addActionListener(this::editarProductoSeleccionado);

        // Acción del botón para eliminar un producto
        botonEliminarProducto.addActionListener(this::eliminarProductoSeleccionado);

        // Listener de selección de tabla para habilitar la edición y eliminación
        tableProductos.getSelectionModel().addListSelectionListener(e -> {
            int selectedRow = tableProductos.getSelectedRow();
            if (selectedRow != -1) {
                productoSeleccionado = obtenerProductoDesdeTabla(selectedRow);
                actualizarCamposDeTexto();
                habilitarBotones(true);
            }
        });

        // Listener para manejar la selección de columnas
        tableProductos.getColumnModel().getSelectionModel().addListSelectionListener(e -> {
            int[] selectedColumns = tableProductos.getSelectedColumns();
            if (selectedColumns.length > 0) {
                // Aquí puedes procesar la columna seleccionada
                int selectedColumn = selectedColumns[0];
                System.out.println("Columna seleccionada: " + selectedColumn);

                // Asegúrate de que la celda no sea nula antes de hacer cualquier acción
                if (selectedColumn >= 0) {
                    for (int row = 0; row < tableProductos.getRowCount(); row++) {
                        Object value = tableProductos.getValueAt(row, selectedColumn);
                        if (value != null) {
                            System.out.println("Valor en la celda: " + value.toString());
                        } else {
                            System.out.println("Celda vacía en la columna " + selectedColumn + " fila " + row);
                        }
                    }
                }
            }
        });
    }

    private JPanel crearPanelCampos() {
        JPanel panelCampos = new JPanel();
        panelCampos.setLayout(new GridLayout(9, 2));

        panelCampos.add(new JLabel("ID:"));
        textFieldId = new JTextField(15);
        textFieldId.setEditable(false);
        panelCampos.add(textFieldId);

        panelCampos.add(new JLabel("Código de Barras:"));
        textFieldCodigoBarras = new JTextField(15);
        panelCampos.add(textFieldCodigoBarras);

        panelCampos.add(new JLabel("Nombre:"));
        textFieldNombre = new JTextField(15);
        panelCampos.add(textFieldNombre);

        panelCampos.add(new JLabel("Precio:"));
        textFieldPrecio = new JTextField(15);
        panelCampos.add(textFieldPrecio);

        panelCampos.add(new JLabel("Cantidad:"));
        textFieldCantidad = new JTextField(15);
        panelCampos.add(textFieldCantidad);

        panelCampos.add(new JLabel("Categoría:"));
        textFieldCategoria = new JTextField(15);
        panelCampos.add(textFieldCategoria);

        panelCampos.add(new JLabel("Proveedor:"));
        textFieldProveedor = new JTextField(15);
        panelCampos.add(textFieldProveedor);

        panelCampos.add(new JLabel("Ubicación:"));
        textFieldUbicacion = new JTextField(15);
        panelCampos.add(textFieldUbicacion);

        return panelCampos;
    }

    private void actualizarCamposDeTexto() {
        textFieldId.setText(String.valueOf(productoSeleccionado.getId()));
        textFieldCodigoBarras.setText(productoSeleccionado.getCodigoBarras());
        textFieldNombre.setText(productoSeleccionado.getNombre());
        textFieldPrecio.setText(String.valueOf(productoSeleccionado.getPrecio()));
        textFieldCantidad.setText(String.valueOf(productoSeleccionado.getExistencia()));
        textFieldCategoria.setText(productoSeleccionado.getCategoria());
        textFieldProveedor.setText(productoSeleccionado.getProveedor());
        textFieldUbicacion.setText(productoSeleccionado.getUbicacion());
    }

    private void habilitarBotones(boolean habilitar) {
        botonEditarProducto.setEnabled(habilitar);
        botonEliminarProducto.setEnabled(habilitar);
    }

    private void crearProductoDesdeCampos(ActionEvent e) {
        try {
            Producto producto = obtenerProductoDesdeCampos();
            controladorProducto.insertarProductoEnBaseDeDatos(producto);
            agregarProductoATabla(producto);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese valores válidos en los campos numéricos.");
        }
    }

    private Producto obtenerProductoDesdeCampos() {
        String codigoBarras = textFieldCodigoBarras.getText();
        String nombre = textFieldNombre.getText();
        double precio = Double.parseDouble(textFieldPrecio.getText());
        int existencia = Integer.parseInt(textFieldCantidad.getText());
        String categoria = textFieldCategoria.getText();
        String proveedor = textFieldProveedor.getText();
        String ubicacion = textFieldUbicacion.getText();
        return new Producto(0, codigoBarras, nombre, precio, existencia, categoria, proveedor, ubicacion);
    }

    private void agregarProductoATabla(Producto producto) {
        tableModel.addRow(new Object[] {
            producto.getId(),
            producto.getCodigoBarras(),
            producto.getNombre(),
            producto.getPrecio(),
            producto.getExistencia(),
            producto.getCategoria(),
            producto.getProveedor(),
            producto.getUbicacion()
        });
    }

    private Producto obtenerProductoDesdeTabla(int selectedRow) {
        int id = Integer.parseInt(tableProductos.getValueAt(selectedRow, 0).toString());
        String codigoBarras = (String) tableProductos.getValueAt(selectedRow, 1);
        String nombre = (String) tableProductos.getValueAt(selectedRow, 2);
        double precio = Double.parseDouble(tableProductos.getValueAt(selectedRow, 3).toString());
        int existencia = Integer.parseInt(tableProductos.getValueAt(selectedRow, 4).toString());
        String categoria = (String) tableProductos.getValueAt(selectedRow, 5);
        String proveedor = (String) tableProductos.getValueAt(selectedRow, 6);
        String ubicacion = (String) tableProductos.getValueAt(selectedRow, 7);
        
        return new Producto(id, codigoBarras, nombre, precio, existencia, categoria, proveedor, ubicacion);
    }

    private void editarProductoSeleccionado(ActionEvent e) {
        if (productoSeleccionado != null) {
            controladorProducto.editarProducto(productoSeleccionado.getId(), textFieldNombre.getText(),
                    Double.parseDouble(textFieldPrecio.getText()), Integer.parseInt(textFieldCantidad.getText()),
                    textFieldCategoria.getText(), textFieldProveedor.getText(), textFieldUbicacion.getText());
            actualizarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un producto para editar.");
        }
    }

    private void eliminarProductoSeleccionado(ActionEvent e) {
        if (productoSeleccionado != null) {
            int respuesta = JOptionPane.showConfirmDialog(this, 
                "¿Está seguro de que desea eliminar este producto?", 
                "Confirmar eliminación", 
                JOptionPane.YES_NO_OPTION);

            if (respuesta == JOptionPane.YES_OPTION) {
                controladorProducto.eliminarProducto(productoSeleccionado.getCodigoBarras());
                actualizarTabla();
                JOptionPane.showMessageDialog(this, "Producto eliminado exitosamente.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un producto para eliminar.");
        }
    }

    private void actualizarTabla() {
        tableModel.setRowCount(0);
        cargarProductos();
    }

    private void cargarProductos() {
        List<Producto> productos = controladorProducto.obtenerProductos();

        for (Producto producto : productos) {
            agregarProductoATabla(producto);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaProductos ventana = new VentanaProductos();
            ventana.setVisible(true);
        });
    }
}
