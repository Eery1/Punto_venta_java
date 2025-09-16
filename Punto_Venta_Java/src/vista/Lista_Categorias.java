package vista;
import controlador.Conexion;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import javax.swing.table.TableRowSorter;

public class Lista_Categorias extends JFrame {

    public Lista_Categorias() {
        setTitle("Reporte de Categorías");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        String[] columnas = {"ID", "Nombre de la Categoría", "Descripción", "Estado"};
        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(columnas);

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel botonPanel = new JPanel();
        botonPanel.setLayout(new FlowLayout());

        JButton btnCancelar = new JButton("Cancelar");
        JButton btnImprimir = new JButton("Imprimir");
        JButton btnBuscar = new JButton("Buscar");

        JTextField txtBuscar = new JTextField(20);

        botonPanel.add(txtBuscar);
        botonPanel.add(btnBuscar);
        botonPanel.add(btnCancelar);
        botonPanel.add(btnImprimir);

        panel.add(botonPanel, BorderLayout.SOUTH);

        add(panel);

        CargarCategorias(model);

        btnBuscar.addActionListener(e -> {
            String searchText = txtBuscar.getText().trim();
            if (!searchText.isEmpty()) {
                buscarCategoria(searchText, model);
            } else {
                CargarCategorias(model);
            }
        });
    }

    public void CargarCategorias(DefaultTableModel model) {
        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM categoria")) {

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("codigo"),
                    rs.getString("nombre"),
                    rs.getString("descripcion"),
                    rs.getString("estado")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void buscarCategoria(String nombre, DefaultTableModel model) {
        String sql = "SELECT * FROM categoria WHERE nombre LIKE ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, "%" + nombre + "%");
            ResultSet rs = pst.executeQuery();
            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("codigo"),
                    rs.getString("nombre"),
                    rs.getString("descripcion"),
                    rs.getString("estado")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Lista_Categorias frame = new Lista_Categorias();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
