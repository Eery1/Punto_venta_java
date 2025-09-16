package vista;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controlador.ProveedorControlador;
import modelo.Proveedor;

public class RegistroProveedorFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField nombreField;
    private JTextField idField;
    private JTextField telefonoField;
    private JTextField direccionField;
    private JTextField contactoField;
    private JButton registrarButton;  // Aseguramos que se declara la variable del botón

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                RegistroProveedorFrame frame = new RegistroProveedorFrame();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public RegistroProveedorFrame() {
        setTitle("Registro de Proveedor");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 680, 434);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(0, 0, 0));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Título
        JLabel tituloLabel = new JLabel("Registro de Proveedor");
        tituloLabel.setForeground(new Color(255, 255, 255));
        tituloLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
        tituloLabel.setBounds(180, 25, 200, 30);
        contentPane.add(tituloLabel);

        // Nombre
        JLabel nombreLabel = new JLabel("Nombre:");
        nombreLabel.setForeground(new Color(255, 255, 255));
        nombreLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
        nombreLabel.setBounds(10, 100, 85, 18);
        contentPane.add(nombreLabel);

        nombreField = new JTextField();
        nombreField.setBounds(100, 100, 150, 25);
        contentPane.add(nombreField);

        // ID
        JLabel idLabel = new JLabel("ID:");
        idLabel.setForeground(new Color(255, 255, 255));
        idLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
        idLabel.setBounds(10, 150, 85, 18);
        contentPane.add(idLabel);

        idField = new JTextField();
        idField.setBounds(100, 150, 150, 25);
        contentPane.add(idField);

        // Teléfono
        JLabel telefonoLabel = new JLabel("Teléfono:");
        telefonoLabel.setForeground(new Color(255, 255, 255));
        telefonoLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
        telefonoLabel.setBounds(10, 200, 85, 18);
        contentPane.add(telefonoLabel);

        telefonoField = new JTextField();
        telefonoField.setBounds(100, 200, 150, 25);
        contentPane.add(telefonoField);

        // Dirección
        JLabel direccionLabel = new JLabel("Dirección:");
        direccionLabel.setForeground(new Color(255, 255, 255));
        direccionLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
        direccionLabel.setBounds(10, 250, 85, 18);
        contentPane.add(direccionLabel);

        direccionField = new JTextField();
        direccionField.setBounds(100, 250, 150, 25);
        contentPane.add(direccionField);

        // Contacto
        JLabel contactoLabel = new JLabel("Contacto:");
        contactoLabel.setForeground(new Color(255, 255, 255));
        contactoLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
        contactoLabel.setBounds(10, 300, 85, 18);
        contentPane.add(contactoLabel);

        contactoField = new JTextField();
        contactoField.setBounds(100, 300, 150, 25);
        contentPane.add(contactoField);

        // Botón Registrar
        registrarButton = new JButton("Registrar");
        registrarButton.setBackground(new Color(255, 0, 0));
        registrarButton.setBounds(160, 350, 100, 30);
     // Acciones de los botones
        registrarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Capturar datos desde los campos de texto
                String nombre = nombreField.getText();
                String contacto = contactoField.getText();
                String telefono = telefonoField.getText();
                String direccion = direccionField.getText();

                // Llamar al controlador
                ProveedorControlador controlador = new ProveedorControlador();
                boolean resultado = controlador.registrarProveedor(nombre, contacto, telefono, direccion);

                // Mostrar mensaje según el resultado
                if (resultado) {
                    JOptionPane.showMessageDialog(RegistroProveedorFrame.this, "Proveedor registrado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                } else {
                    JOptionPane.showMessageDialog(RegistroProveedorFrame.this, "Hubo un error al registrar el proveedor", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });


        contentPane.add(registrarButton);

        // Botón Salir
        JButton salirButton = new JButton("Salir");
        salirButton.setBackground(new Color(0, 128, 255));
        salirButton.setBounds(270, 350, 100, 30);
        contentPane.add(salirButton);

        // Imagen
        JLabel imagenLabel = new JLabel("");
        imagenLabel.setIcon(new ImageIcon(RegistroProveedorFrame.class.getResource("/imagen/Us.jpg")));
        imagenLabel.setBounds(344, 112, 142, 113);
        contentPane.add(imagenLabel);

        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setBounds(310, 94, 271, 157);
        contentPane.add(lblNewLabel);

        // Acciones de los botones
        registrarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (validarCampos()) {
                    JOptionPane.showMessageDialog(RegistroProveedorFrame.this, "Proveedor registrado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                }
            }
        });

        salirButton.addActionListener(e -> dispose());
    }

    private boolean validarCampos() {
        String nombre = nombreField.getText();
        String id = idField.getText();
        String telefono = telefonoField.getText();
        String direccion = direccionField.getText();
        String contacto = contactoField.getText();

        // Verificar si hay campos vacíos
        if (nombre.isEmpty() || id.isEmpty() || telefono.isEmpty() || direccion.isEmpty() || contacto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Validación de teléfono: debe tener al menos 10 dígitos
        if (telefono.length() < 10) {
            JOptionPane.showMessageDialog(this, "El teléfono debe tener al menos 10 dígitos", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Puedes agregar más validaciones si es necesario, como verificar el formato del teléfono

        return true; // Si todos los campos son válidos
    }

    // Métodos para obtener los JTextField correspondientes
    public JTextField getTextFieldNombre() {
        return nombreField;
    }

    public JTextField getTextFieldId() {
        return idField;
    }

    public JTextField getTextFieldTelefono() {
        return telefonoField;
    }

    public JTextField getTextFieldDireccion() {
        return direccionField;
    }

    public JTextField getTextFieldContacto() {
        return contactoField;
    }

    public void limpiarCampos() {
        nombreField.setText("");
        idField.setText("");
        telefonoField.setText("");
        direccionField.setText("");
        contactoField.setText("");
    }

    // Método corregido para obtener el botón Registrar
    public JButton getBtnRegistrar() {
        return registrarButton; // Devolvemos el botón 'registrarButton'
    }
}

