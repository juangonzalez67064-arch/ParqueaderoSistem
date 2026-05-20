package parqueadero;

import javax.swing.*;
import java.awt.*;

public class VentanaCelador extends JFrame {

    public VentanaCelador() {
        setTitle("Menu Celador - " + Parqueadero.celacho.getNombre());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(30, 40, 60));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 30, 10, 30);
        g.fill   = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Panel Celador", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(new Color(100, 200, 255));
        g.gridx = 0; g.gridy = 0;
        panel.add(titulo, g);

        // Cupos en tiempo real
        JLabel lblCupos = new JLabel("Cupos disponibles: " + Parqueadero.capacidadTotal, SwingConstants.CENTER);
        lblCupos.setForeground(Color.LIGHT_GRAY);
        g.gridy = 1;
        panel.add(lblCupos, g);

        JButton btnEntrada = crearBoton("Registrar entrada de vehiculo", new Color(0, 150, 80));
        g.gridy = 2; panel.add(btnEntrada, g);

        JButton btnSalida = crearBoton("Registrar salida de vehiculo", new Color(180, 100, 0));
        g.gridy = 3; panel.add(btnSalida, g);

        JButton btnBuscar = crearBoton("Buscar vehiculo por placa", new Color(0, 100, 180));
        g.gridy = 4; panel.add(btnBuscar, g);

        JButton btnCerrar = crearBoton("Cerrar sesion", new Color(150, 50, 50));
        g.gridy = 5; panel.add(btnCerrar, g);

        add(panel);

        btnEntrada.addActionListener(e -> {
            registrarEntrada();
            lblCupos.setText("Cupos disponibles: " + Parqueadero.capacidadTotal);
        });

        btnSalida.addActionListener(e -> {
            registrarSalida();
            lblCupos.setText("Cupos disponibles: " + Parqueadero.capacidadTotal);
        });

        btnBuscar.addActionListener(e -> buscarVehiculo());

        btnCerrar.addActionListener(e -> {
            this.dispose();
            new VentanaLogin().setVisible(true);
        });
    }

    private void registrarEntrada() {
        // Pedir datos con dialogos
        String placa = pedir("Placa del vehiculo:");
        if (placa == null) return;
        placa = placa.trim().toUpperCase();

        String tipoStr = (String) JOptionPane.showInputDialog(this,
                "Tipo de vehiculo:", "Tipo",
                JOptionPane.QUESTION_MESSAGE, null,
                new String[]{"Carro", "Moto", "Camioneta"}, "Carro");
        if (tipoStr == null) return;
        int tipo = tipoStr.equals("Carro") ? 1 : tipoStr.equals("Moto") ? 2 : 3;

        String marca = pedir("Marca del vehiculo:");
        if (marca == null) return;

        String modelo = pedir("Modelo del vehiculo:");
        if (modelo == null) return;

        String cedulaStr = pedir("Cedula del propietario:");
        if (cedulaStr == null) return;

        String horaStr = pedir("Hora de entrada (ej: 8.5 para las 8:30):");
        if (horaStr == null) return;

        try {
            int cedula    = Integer.parseInt(cedulaStr.trim());
            double horaE  = Double.parseDouble(horaStr.trim());
            String result = Parqueadero.celacho.registrarEntrada(placa, tipo, marca, modelo, cedula, horaE);
            JOptionPane.showMessageDialog(this, result, "Resultado", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Cedula y hora deben ser numeros.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void registrarSalida() {
        String placa = pedir("Placa del vehiculo que sale:");
        if (placa == null) return;
        placa = placa.trim().toUpperCase();

        String horaStr = pedir("Hora de salida (ej: 10.0 para las 10:00):");
        if (horaStr == null) return;

        try {
            double horaS  = Double.parseDouble(horaStr.trim());
            String result = Parqueadero.celacho.registrarSalida(placa, horaS);
            JOptionPane.showMessageDialog(this, result, "Resultado", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La hora debe ser un numero.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscarVehiculo() {
        String placa = pedir("Placa a buscar:");
        if (placa == null) return;
        String result = Parqueadero.celacho.buscarVehiculo(placa.trim().toUpperCase());
        JOptionPane.showMessageDialog(this, result, "Resultado busqueda", JOptionPane.INFORMATION_MESSAGE);
    }

    /** Helper para pedir un dato con JOptionPane */
    private String pedir(String mensaje) {
        String val = JOptionPane.showInputDialog(this, mensaje);
        if (val != null && val.trim().isEmpty()) return null;
        return val;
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
