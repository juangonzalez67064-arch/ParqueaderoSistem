package parqueadero;

import javax.swing.*;
import java.awt.*;

public class VentanaLogin extends JFrame {

    private JTextField     txtCedula;
    private JPasswordField txtContrasena;

    public VentanaLogin() {
        setTitle("CARPARKING - Inicio de Sesion");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 340);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal con color de fondo
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(30, 40, 60));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 10, 8, 10);
        g.fill   = GridBagConstraints.HORIZONTAL;

        // Titulo
        JLabel titulo = new JLabel("CARPARKING", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setForeground(new Color(100, 200, 255));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        panel.add(titulo, g);

        JLabel subtitulo = new JLabel("Sistema de Parqueadero", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitulo.setForeground(Color.LIGHT_GRAY);
        g.gridy = 1;
        panel.add(subtitulo, g);

        // Cedula
        g.gridwidth = 1; g.gridy = 2; g.gridx = 0;
        JLabel lblCedula = new JLabel("Cedula:");
        lblCedula.setForeground(Color.WHITE);
        panel.add(lblCedula, g);

        g.gridx = 1;
        txtCedula = new JTextField(15);
        panel.add(txtCedula, g);

        // Contrasena
        g.gridy = 3; g.gridx = 0;
        JLabel lblPass = new JLabel("Contrasena:");
        lblPass.setForeground(Color.WHITE);
        panel.add(lblPass, g);

        g.gridx = 1;
        txtContrasena = new JPasswordField(15);
        panel.add(txtContrasena, g);

        // Boton Ingresar
        g.gridy = 4; g.gridx = 0; g.gridwidth = 2;
        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.setBackground(new Color(0, 150, 200));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFont(new Font("Arial", Font.BOLD, 14));
        btnIngresar.setFocusPainted(false);
        panel.add(btnIngresar, g);

        // Boton Registrarse
        g.gridy = 5;
        JButton btnRegistrar = new JButton("Registrarse");
        btnRegistrar.setBackground(new Color(50, 50, 80));
        btnRegistrar.setForeground(Color.LIGHT_GRAY);
        btnRegistrar.setFocusPainted(false);
        panel.add(btnRegistrar, g);

        add(panel);

        // --- Acciones ---
        btnIngresar.addActionListener(e -> login());
        txtContrasena.addActionListener(e -> login()); // Enter en contrasena tambien loguea

        btnRegistrar.addActionListener(e -> {
            new VentanaRegistro().setVisible(true);
        });
    }

    private void login() {
        String cedulaStr = txtCedula.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        if (cedulaStr.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor completa todos los campos.",
                    "Campos vacios", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int cedula;
        try {
            cedula = Integer.parseInt(cedulaStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La cedula debe ser un numero.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!Parqueadero.Clientes.containsKey(cedula)) {
            JOptionPane.showMessageDialog(this, "No existe un usuario con esa cedula.",
                    "Usuario no encontrado", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Usuario u = Parqueadero.Clientes.get(cedula);
        if (!u.getContrasena().equals(contrasena)) {
            JOptionPane.showMessageDialog(this, "Contrasena incorrecta.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtContrasena.setText("");
            return;
        }

        // Login exitoso - abrir ventana segun rol
        this.dispose();
        switch (u.getRango()) {
            case "Cliente":
                new VentanaCliente((Cliente) u).setVisible(true);
                break;
            case "Celador":
                new VentanaCelador().setVisible(true);
                break;
            case "admin":
                new VentanaAdmin().setVisible(true);
                break;
            default:
                JOptionPane.showMessageDialog(null, "Rol desconocido: " + u.getRango());
        }
    }
}
