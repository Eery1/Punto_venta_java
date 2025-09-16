package vista;

import java.awt.EventQueue;
import modelo.Usuario;
import controlador.Ctrl_Usuario;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.SystemColor;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Ventanainicio_sesion extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField text_usuario;
    private JPasswordField password;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Ventanainicio_sesion frame = new Ventanainicio_sesion();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public Ventanainicio_sesion() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 624, 384);
        contentPane = new JPanel();
        contentPane.setBackground(SystemColor.scrollbar);
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        GridBagLayout gbl_contentPane = new GridBagLayout();
        gbl_contentPane.columnWidths = new int[]{0, 0};
        gbl_contentPane.rowHeights = new int[]{0, 0};
        gbl_contentPane.columnWeights = new double[]{1.0, Double.MIN_VALUE};
        gbl_contentPane.rowWeights = new double[]{1.0, Double.MIN_VALUE};
        contentPane.setLayout(gbl_contentPane);

        JPanel panel = new JPanel();
        panel.setBackground(SystemColor.scrollbar);
        panel.setForeground(new Color(192, 192, 192));
        panel.setLayout(null);
        GridBagConstraints gbc_panel = new GridBagConstraints();
        gbc_panel.fill = GridBagConstraints.BOTH;
        gbc_panel.gridx = 0;
        gbc_panel.gridy = 0;
        contentPane.add(panel, gbc_panel);

        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setBackground(SystemColor.scrollbar);
        lblNewLabel.setForeground(new Color(255, 255, 255));
        lblNewLabel.setIcon(new ImageIcon(Ventanainicio_sesion.class.getResource("/imagen/logo de la tienda.jpg")));
        lblNewLabel.setBounds(10, 82, 257, 193);
        panel.add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("Sistema punto de venta ");
        lblNewLabel_1.setForeground(new Color(255, 255, 255));
        lblNewLabel_1.setFont(new Font("Times New Roman", Font.PLAIN, 17));
        lblNewLabel_1.setBounds(29, 22, 214, 23);
        panel.add(lblNewLabel_1);

        JLabel lblNewLabel_2 = new JLabel("Inicio sesion ");
        lblNewLabel_2.setForeground(new Color(255, 255, 255));
        lblNewLabel_2.setFont(new Font("Vladimir Script", Font.PLAIN, 27));
        lblNewLabel_2.setBounds(377, 23, 154, 34);
        panel.add(lblNewLabel_2);

        JLabel lblNewLabel_3 = new JLabel("Usuario");
        lblNewLabel_3.setForeground(new Color(255, 255, 255));
        lblNewLabel_3.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblNewLabel_3.setBounds(277, 102, 79, 13);
        panel.add(lblNewLabel_3);

        JLabel lblNewLabel_4 = new JLabel("Contrase\u00F1a ");
        lblNewLabel_4.setForeground(new Color(255, 255, 255));
        lblNewLabel_4.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblNewLabel_4.setBounds(277, 164, 99, 17);
        panel.add(lblNewLabel_4);

        text_usuario = new JTextField();
        text_usuario.setBounds(400, 100, 148, 23);
        panel.add(text_usuario);
        text_usuario.setColumns(10);

        password = new JPasswordField();
        password.setBounds(400, 162, 148, 19);
        panel.add(password);

        JButton btn_iniciarsecion = new JButton("Ingresar ");
        btn_iniciarsecion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Logi(); // Llamada correcta al método Logi
            }
        });
        btn_iniciarsecion.setBackground(new Color(255, 255, 255));
        btn_iniciarsecion.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btn_iniciarsecion.setBounds(400, 266, 124, 34);
        panel.add(btn_iniciarsecion);
    }

    private void Logi() {
        String usuarioTexto = text_usuario.getText().trim();
        String passwordTexto = new String(password.getPassword()).trim();

        // Imprimir los valores de usuario y contraseña para verificar que se están capturando correctamente
        System.out.println("Usuario: " + usuarioTexto);
        System.out.println("Contraseña: " + passwordTexto);

        // Validar si los campos están vacíos
        if (usuarioTexto.isEmpty() || passwordTexto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese su usuario y contraseña");
            return;  // Salir de la función si hay campos vacíos
        }

        Ctrl_Usuario controlUsuario = new Ctrl_Usuario();
        Usuario usuario = new Usuario();
        usuario.setUsuario(usuarioTexto);
        usuario.setPassword(passwordTexto);

        // Llamar a logiUser y verificar el resultado
        if (controlUsuario.logiUser(usuario)) {
        	
           // JOptionPane.showMessageDialog(null, "Contraseña correcta");
        	Sistema menu = new Sistema();
        	menu.setVisible(true);
        	this.dispose();
        			
        } else {
            JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrecta");
        }
    }


}
