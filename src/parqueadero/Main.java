package parqueadero;

public class Main {
    public static void main(String[] args) {
        // Inicializar el parqueadero con datos predefinidos
        new Parqueadero(1, "CARPARKING", "Cra 6 7-12");

        // Abrir ventana de login en el hilo de eventos de Swing
        java.awt.EventQueue.invokeLater(() -> {
            new VentanaLogin().setVisible(true);
        });
    }
}
