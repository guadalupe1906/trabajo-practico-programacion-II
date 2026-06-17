import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame implements ActionListener {

    // Componentes
    private JPanel panel;

    private JLabel labelUsuario;
    private JTextField campoUsuario;

    private JLabel labelPassword;
    private JPasswordField campoPassword;

    private JButton botonAcceder;

    // Contraseña secreta
    private String passwordCorrecta = "1234";

    // Constructor
    public Login() {

        // Configuración ventana
        setTitle("Login");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Crear panel
        panel = new JPanel();

        // Usuario
        labelUsuario = new JLabel("Usuario:");
        campoUsuario = new JTextField(20);

        // Contraseña
        labelPassword = new JLabel("Contraseña:");

        campoPassword = new JPasswordField("", 20);

        // Personalizar símbolo oculto
        campoPassword.setEchoChar('*');

        // Botón
        botonAcceder = new JButton("Acceder");

        // Evento del botón
        botonAcceder.addActionListener(this);

        // Agregar componentes al panel
        panel.add(labelUsuario);
        panel.add(campoUsuario);

        panel.add(labelPassword);
        panel.add(campoPassword);

        panel.add(botonAcceder);

        // Agregar panel al JFrame
        add(panel);

        // Mostrar ventana
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // Obtener contraseña
        char[] passwordIngresada = campoPassword.getPassword();

        // Convertir char[] a String
        String passwordTexto = new String(passwordIngresada);

        // Validar contraseña
        if (passwordTexto.equals(passwordCorrecta)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Acceso correcto"
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Contraseña incorrecta"
            );

        }
    }

    // Main
    public static void main(String[] args) {

        new Login();

    }
}