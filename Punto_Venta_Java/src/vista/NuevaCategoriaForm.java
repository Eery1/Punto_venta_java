package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;
import controlador.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;

public class NuevaCategoriaForm extends JFrame {

    private JTextField txtNombre, txtDescripcion, txtCodigo;
    private JLabel lblImagen;
    private String imagenSeleccionada;
    private JTable tableCategorias;
    private DefaultTableModel model;
    private Lista_Categorias listaCategorias;  // Referencia a Lista_Categorias

    public NuevaCategoriaForm(Lista_Categorias listaCategorias) {
    	
        this.listaCategorias = listaCategorias;  // Recibir la instancia de Lista_Categorias
        setTitle("Gestión de Categorías");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);  // Cambiar a DISPOSE_ON_CLOSE para cerrar solo esta ventana
        getContentPane().setLayout(new BorderLayout());

        // Panel de formulario para ingresar datos
        JPanel panelFormulario = new JPanel();
        panelFormulario.setLayout(new GridBagLayout());

        // Etiquetas y campos de texto
        JLabel lblNombre = new JLabel("Nombre de la categoría:");
        txtNombre = new JTextField(20);
        JLabel lblDescripcion = new JLabel("Descripción:");
        txtDescripcion = new JTextField(20);
        JLabel lblCodigo = new JLabel("Código:");
        txtCodigo = new JTextField(20);
        JLabel lblImagenLabel = new JLabel("Imagen:");
        lblImagen = new JLabel("No seleccionada");

        JButton btnSeleccionarImagen = new JButton("Seleccionar Imagen");
        btnSeleccionarImagen.addActionListener(e -> seleccionarImagen());

        // Diseño con GridBagConstraints
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Agregar componentes al formulario
        gbc.gridx = 0; gbc.gridy = 0; panelFormulario.add(lblNombre, gbc);
        gbc.gridx = 1; gbc.gridy = 0; panelFormulario.add(txtNombre, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panelFormulario.add(lblDescripcion, gbc);
        gbc.gridx = 1; gbc.gridy = 1; panelFormulario.add(txtDescripcion, gbc);
        gbc.gridx = 0; gbc.gridy = 2; panelFormulario.add(lblCodigo, gbc);
        gbc.gridx = 1; gbc.gridy = 2; panelFormulario.add(txtCodigo, gbc);
        gbc.gridx = 0; gbc.gridy = 3; panelFormulario.add(lblImagenLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 3; panelFormulario.add(lblImagen, gbc);
        gbc.gridx = 2; gbc.gridy = 3; panelFormulario.add(btnSeleccionarImagen, gbc);

        // Panel para la tabla
        JPanel panelTabla = new JPanel();
        panelTabla.setLayout(new BorderLayout());
        model = new DefaultTableModel();
        model.addColumn("Código");
        model.addColumn("Nombre");
        model.addColumn("Descripción");
        model.addColumn("Imagen");

        tableCategorias = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(tableCategorias);
        panelTabla.add(scrollPane, BorderLayout.CENTER);

        // Panel para botones
        JPanel panelOperaciones = new JPanel();
        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> guardarCategoria());
        JButton btnEditar = new JButton("Editar");
        btnEditar.addActionListener(e -> editarCategoria());
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> eliminarCategoria());
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> cancelarFormulario());

        panelOperaciones.add(btnGuardar);
        panelOperaciones.add(btnEditar);
        panelOperaciones.add(btnEliminar);
        panelOperaciones.add(btnCancelar);

        getContentPane().add(panelFormulario, BorderLayout.NORTH);
        getContentPane().add(panelTabla, BorderLayout.CENTER);
        getContentPane().add(panelOperaciones, BorderLayout.SOUTH);

        // Cargar datos al iniciar
        CargarTablaCategorias();
    }

    private void seleccionarImagen() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Seleccionar Imagen");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Imágenes", "jpg", "jpeg", "png", "gif"));

        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File archivo = fileChooser.getSelectedFile();
            imagenSeleccionada = archivo.getAbsolutePath();
            lblImagen.setText(archivo.getName());
        }
    }

    private boolean categoriaExiste(String nombre) {
        Connection con = Conexion.conectar();
        String sql = "SELECT COUNT(*) FROM categoria WHERE nombre = ?";

        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, nombre);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al verificar la categoría: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        return false;
    }

    private void guardarCategoria() {
        String nombre = txtNombre.getText();
        String descripcion = txtDescripcion.getText();
        String codigo = txtCodigo.getText();

        if (categoriaExiste(nombre)) {
            JOptionPane.showMessageDialog(this, "La categoría '" + nombre + "' ya existe.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Insertar la nueva categoría en la base de datos
        Connection con = Conexion.conectar();
        String sql = "INSERT INTO categoria (codigo, nombre, descripcion, imagen) VALUES (?, ?, ?, ?)";

        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, codigo);
            pst.setString(2, nombre);
            pst.setString(3, descripcion);
            pst.setString(4, imagenSeleccionada); // Asumiendo que imagenSeleccionada es la ruta completa de la imagen
            pst.executeUpdate();
            
            // Agregar a la tabla en la interfaz
            model.addRow(new Object[]{codigo, nombre, descripcion, imagenSeleccionada});

            // Actualizar la tabla en Lista_Categorias
            listaCategorias.CargarCategorias(model);

            // Limpiar los campos
            txtNombre.setText("");
            txtDescripcion.setText("");
            txtCodigo.setText("");
            lblImagen.setText("No seleccionada");

            JOptionPane.showMessageDialog(this, "Categoría guardada exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar la categoría: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editarCategoria() {
        int selectedRow = tableCategorias.getSelectedRow();
        if (selectedRow != -1) {
            txtCodigo.setText(model.getValueAt(selectedRow, 0).toString());
            txtNombre.setText(model.getValueAt(selectedRow, 1).toString());
            txtDescripcion.setText(model.getValueAt(selectedRow, 2).toString());
            lblImagen.setText(model.getValueAt(selectedRow, 3).toString());
        }
    }

    private void eliminarCategoria() {
        int selectedRow = tableCategorias.getSelectedRow();
        if (selectedRow != -1) {
            model.removeRow(selectedRow);
        }
    }

    private void cancelarFormulario() {
        int confirm = JOptionPane.showConfirmDialog(this, "¿Seguro que quieres cancelar?", "Cancelar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
        }
    }

    private void CargarTablaCategorias() {
        Connection con = Conexion.conectar();
        String sql = "SELECT codigo, nombre, descripcion, imagen FROM categoria";

        model.setRowCount(0);

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                model.addRow(new Object[] {
                    rs.getString("codigo"),
                    rs.getString("nombre"),
                    rs.getString("descripcion"),
                    rs.getString("imagen")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar categoría: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Lista_Categorias listaCategorias = new Lista_Categorias();
                NuevaCategoriaForm frame = new NuevaCategoriaForm(listaCategorias);
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
