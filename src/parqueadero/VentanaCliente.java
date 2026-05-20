package parqueadero;

import javax.swing.*;
import java.awt.*;

public class VentanaCliente extends JFrame {

    private Cliente cliente;

    public VentanaCliente(Cliente cliente) {
        this.cliente = cliente;
        setTitle("Menu Cliente - " + cliente.getNombre());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(380, 320);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(30, 40, 60));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 30, 10, 30);
        g.fill   = GridBagConstraints.HORIZONTAL;

        // Bienvenida
        JLabel titulo = new JLabel("Bienvenido, " + cliente.getNombre(), SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setForeground(new Color(100, 200, 255));
        g.gridx = 0; g.gridy = 0;
        panel.add(titulo, g);

        JLabel subTitulo = new JLabel("Panel de Cliente", SwingConstants.CENTER);
        subTitulo.setForeground(Color.LIGHT_GRAY);
        g.gridy = 1;
        panel.add(subTitulo, g);

        // Boton cupos
        JButton btnCupos = crearBoton("Ver cupos disponibles", new Color(0, 130, 180));
        g.gridy = 2;
        panel.add(btnCupos, g);

        // Boton estado vehiculo
        JButton btnEstado = crearBoton("Consultar estado de mi vehiculo", new Color(0, 130, 180));
        g.gridy = 3;
        panel.add(btnEstado, g);

        // Boton cerrar sesion
        JButton btnSalir = crearBoton("Cerrar sesion", new Color(150, 50, 50));
        g.gridy = 4;
        panel.add(btnSalir, g);

        add(panel);

        btnCupos.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Cupos disponibles: " + Parqueadero.capacidadTotal,
                "Cupos", JOptionPane.INFORMATION_MESSAGE)
        );

        btnEstado.addActionListener(e -> consultarVehiculo());

        btnSalir.addActionListener(e -> {
            this.dispose();
            new VentanaLogin().setVisible(true);
        });
    }

    private void consultarVehiculo() {
        String placa = JOptionPane.showInputDialog(this, "Ingrese la placa del vehiculo:");
        if (placa == null || placa.trim().isEmpty()) return;
        placa = placa.trim().toUpperCase();

        if (RegistroParqueo.Registros.containsKey(placa)
                && RegistroParqueo.Registros.get(placa).getuser1().getDocumento() == cliente.getDocumento()) {
            JOptionPane.showMessageDialog(this,
                    "Su vehiculo con placa " + placa + " esta parqueado.",
                    "Estado", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "El vehiculo con placa " + placa + " no esta parqueado actualmente.",
                    "Estado", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        return btn;
    }
}
