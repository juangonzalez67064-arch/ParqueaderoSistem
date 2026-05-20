package parqueadero;

// Clase Contabilidad
public class Contabilidad {

    FacturaPago factura;
    RegistroParqueo registro;

    public Contabilidad(FacturaPago factura, RegistroParqueo registro) {
        this.factura = factura;
        this.registro = registro;
    }

    @Override
    public String toString() {
        return "Nombre: " + registro.getuser1().getNombre()
                + " | Pago: $" + factura.getMontoTotal()
                + "\n------------------";
    }
}
