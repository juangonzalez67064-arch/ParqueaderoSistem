package parqueadero;

import javax.swing.*;
import java.awt.*;

public class VentanaAdmin extends JFrame {

    public VentanaAdmin() {
        setTitle("Menu Administrador - " + Parqueadero.admin.getNombre());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(440, 460);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(30, 40, 60));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 30, 10, 30);
        g.fill   = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Panel Administrador", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(new Color(255, 180, 50));
        g.gridx = 0; g.gridy = 0;
        panel.add(titulo, g);

        JButton btnReporte  = crearBoton("Ver reporte contable",            new Color(0, 120, 80));
        JButton btnUsuarios = crearBoton("Gestionar usuarios (cambiar rango)", new Color(0, 100, 180));
        JButton btnTarifas  = crearBoton("Gestionar tarifas",                new Color(150, 100, 0));
        JButton btnFactura  = crearBoton("Generar factura de pago",          new Color(100, 0, 150));
        JButton btnCerrar   = crearBoton("Cerrar sesion",                    new Color(150, 50, 50));

        g.gridy = 1; panel.add(btnReporte,  g);
        g.gridy = 2; panel.add(btnUsuarios, g);
        g.gridy = 3; panel.add(btnTarifas,  g);
        g.gridy = 4; panel.add(btnFactura,  g);
        g.gridy = 5; panel.add(btnCerrar,   g);

        add(panel);

        btnReporte.addActionListener(e -> {
            String reporte = Parqueadero.admin.getReporteContable();
            JTextArea area = new JTextArea(reporte);
            area.setEditable(false);
            area.setFont(new Font("Monospaced", Font.PLAIN, 12));
            JOptionPane.showMessageDialog(this,
                    new JScrollPane(area), "Reporte Contable",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        btnUsuarios.addActionListener(e -> gestionarUsuarios());
        btnTarifas.addActionListener(e -> gestionarTarifas());
        btnFactura.addActionListener(e -> generarFactura());

        btnCerrar.addActionListener(e -> {
            this.dispose();
            new VentanaLogin().setVisible(true);
        });
    }

    private void gestionarUsuarios() {
        String cedulaStr = JOptionPane.showInputDialog(this,
                "Cedula del usuario al que desea cambiar el rango:");
        if (cedulaStr == null || cedulaStr.trim().isEmpty()) return;

        try {
            int cedula = Integer.parseInt(cedulaStr.trim());
            String nuevoRango = (String) JOptionPane.showInputDialog(this,
                    "Nuevo rango para el usuario:", "Cambiar Rango",
                    JOptionPane.QUESTION_MESSAGE, null,
                    new String[]{"Cliente", "Celador", "admin"}, "Cliente");
            if (nuevoRango == null) return;

            String resultado = Parqueadero.admin.cambiarRango(cedula, nuevoRango);
            JOptionPane.showMessageDialog(this, resultado, "Gestion de usuarios",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La cedula debe ser un numero.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void gestionarTarifas() {
        // Mostrar tarifas actuales
        String actuales = "Tarifas actuales:\n"
                + "  Carro     : $" + Parqueadero.carro.getValorPorHora()     + "/hora\n"
                + "  Moto      : $" + Parqueadero.moto.getValorPorHora()      + "/hora\n"
                + "  Camioneta : $" + Parqueadero.camioneta.getValorPorHora() + "/hora";

        String tipoStr = (String) JOptionPane.showInputDialog(this,
                actuales + "\n\nSeleccione el vehiculo a modificar:",
                "Gestionar Tarifas", JOptionPane.QUESTION_MESSAGE, null,
                new String[]{"Carro", "Moto", "Camioneta"}, "Carro");
        if (tipoStr == null) return;

        String precioStr = JOptionPane.showInputDialog(this,
                "Nuevo precio por hora para " + tipoStr + ":");
        if (precioStr == null || precioStr.trim().isEmpty()) return;

        try {
            double precio = Double.parseDouble(precioStr.trim());
            int tipo = tipoStr.equals("Carro") ? 1 : tipoStr.equals("Moto") ? 2 : 3;
            String resultado = Parqueadero.admin.cambiarTarifa(tipo, precio);
            JOptionPane.showMessageDialog(this, resultado, "Tarifas",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El precio debe ser un numero.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void generarFactura() {
        String cedulaStr = JOptionPane.showInputDialog(this,
                "Cedula del propietario para generar factura:");
        if (cedulaStr == null || cedulaStr.trim().isEmpty()) return;

        try {
            int cedula    = Integer.parseInt(cedulaStr.trim());
            String result = Parqueadero.admin.generarFactura(cedula);
            JOptionPane.showMessageDialog(this, result, "Factura generada",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La cedula debe ser un numero.",
                    "Error", JOptionPane.ERROR_MESSAGE);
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
