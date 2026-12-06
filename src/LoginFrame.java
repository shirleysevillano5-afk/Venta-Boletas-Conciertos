
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final JTextField usuarioField = new JTextField(18);
    private final JPasswordField passwordField = new JPasswordField(18);

    public LoginFrame() {
        setTitle("Caliventas - Inicio de sesión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(380, 250);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(7, 7, 7, 7);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("CALIVENTAS", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        panel.add(titulo, c);

        c.gridwidth = 1;
        c.gridy = 1;
        c.gridx = 0;
        panel.add(new JLabel("Usuario:"), c);

        c.gridx = 1;
        panel.add(usuarioField, c);

        c.gridy = 2;
        c.gridx = 0;
        panel.add(new JLabel("Contraseña:"), c);

        c.gridx = 1;
        panel.add(passwordField, c);

        JButton entrarButton = new JButton("Iniciar sesión");
        c.gridx = 0;
        c.gridy = 3;
        c.gridwidth = 2;
        panel.add(entrarButton, c);

        entrarButton.addActionListener(e -> iniciarSesion());
        passwordField.addActionListener(e -> iniciarSesion());

        add(panel);
    }

    private void iniciarSesion() {
        String usuario = usuarioField.getText().trim();
        String contraseña = new String(passwordField.getPassword());

        if (usuario.equals("Operario") && contraseña.equals("Caliventas")) {
            new MainFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Usuario o contraseña incorrectos.",
                    "Error de acceso",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

}
