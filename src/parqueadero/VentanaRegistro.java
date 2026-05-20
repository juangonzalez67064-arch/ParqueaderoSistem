package parqueadero;

import javax.swing.*;
import java.awt.*;

public class VentanaRegistro extends JFrame {

    private JTextField txtNombre, txtCedula, txtTelefono, txtCorreo;
    private JPasswordField txtContrasena;

    public VentanaRegistro() {
        setTitle("Registro de Usuario");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(420, 420);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(30, 40, 60));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(7, 10, 7, 10);
        g.fill   = GridBagConstraints.HORIZONTAL;

        // Titulo
        JLabel titulo = new JLabel("Nuevo Usuario", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(new Color(100, 200, 255));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        panel.add(titulo, g);

        // Campos
        String[] labels = {"Nombre:", "Cedula:", "Telefono:", "Correo:", "Contrasena:"};
        JComponent[] campos = new JComponent[5];
        campos[0] = txtNombre    = new JTextField(15);
        campos[1] = txtCedula    = new JTextField(15);
        campos[2] = txtTelefono  = new JTextField(15);
        campos[3] = txtCorreo    = new JTextField(15);
        campos[4] = txtContrasena = new JPasswordField(15);

        for (int i = 0; i < labels.length; i++) {
            g.gridwidth = 1; g.gridy = i + 1; g.gridx = 0;
            JLabel lbl = new JLabel(labels[i]);
            lbl.setForeground(Color.WHITE);
            panel.add(lbl, g);
            g.gridx = 1;
            panel.add(campos[i], g);
        }

        // Boton registrar
        g.gridy = labels.length + 1; g.gridx = 0; g.gridwidth = 2;
        JButton btnRegistrar = new JButton("Crear cuenta");
        btnRegistrar.setBackground(new Color(0, 150, 200));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFont(new Font("Arial", Font.BOLD, 13));
        btnRegistrar.setFocusPainted(false);
        panel.add(btnRegistrar, g);

        add(panel);

        btnRegistrar.addActionListener(e -> registrar());
    }

    private void registrar() {
        String nombre    = txtNombre.getText().trim();
        String cedulaStr = txtCedula.getText().trim();
        String telefono  = txtTelefono.getText().trim();
        String correo    = txtCorreo.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        if (nombre.isEmpty() || cedulaStr.isEmpty() || telefono.isEmpty()
                || correo.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa todos los campos.",
                    "Campos vacios", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int cedula;
        try {
            cedula = Integer.parseInt(cedulaStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La cedula debe ser un numero entero.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (Parqueadero.Clientes.containsKey(cedula)) {
            JOptionPane.showMessageDialog(this, "Ya existe un usuario con la cedula " + cedula,
                    "Cedula duplicada", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Cliente nuevo = new Cliente(Parqueadero.idUsuarios, Parqueadero.idUsuarios,
                nombre, cedula, telefono, correo, contrasena, "Cliente");
        Parqueadero.Clientes.put(cedula, nuevo);
        Parqueadero.idUsuarios++;

        JOptionPane.showMessageDialog(this,
                "Usuario " + nombre + " registrado exitosamente.\nYa puedes iniciar sesion.",
                "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
        this.dispose();
    }
}
