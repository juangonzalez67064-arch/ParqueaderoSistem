package parqueadero;

public class Administrador extends Usuario {

    public Administrador(int idUsuario, String nombre, int documento,
                         String telefono, String correo, String contrasena, String rango) {
        super(idUsuario, nombre, documento, telefono, correo, contrasena, "admin");
    }

    public String getReporteContable() {
        if (Parqueadero.contabilidad.isEmpty()) {
            return "No hay registros contables aun.";
        }
        StringBuilder sb = new StringBuilder();
        for (Contabilidad c : Parqueadero.contabilidad.values()) {
            sb.append(c.toString()).append("\n");
        }
        return sb.toString();
    }

    /** Cambia rango del usuario con esa cedula. Retorna mensaje. */
    public String cambiarRango(int cedula, String nuevoRango) {
        if (!Parqueadero.Clientes.containsKey(cedula)) {
            return "No se encontro usuario con cedula " + cedula;
        }
        Parqueadero.Clientes.get(cedula).setRango(nuevoRango);
        return "Rango de " + Parqueadero.Clientes.get(cedula).getNombre()
             + " actualizado a: " + nuevoRango;
    }

    /** Cambia tarifa. tipo: 1=Carro 2=Moto 3=Camioneta. Retorna mensaje. */
    public String cambiarTarifa(int tipo, double nuevoPrecio) {
        switch (tipo) {
            case 1:
                Parqueadero.carro.setValorPorHora(nuevoPrecio);
                Parqueadero.carro.setFraccionMinima(nuevoPrecio);
                return "Tarifa de Carro actualizada a $" + nuevoPrecio;
            case 2:
                Parqueadero.moto.setValorPorHora(nuevoPrecio);
                Parqueadero.moto.setFraccionMinima(nuevoPrecio);
                return "Tarifa de Moto actualizada a $" + nuevoPrecio;
            case 3:
                Parqueadero.camioneta.setValorPorHora(nuevoPrecio);
                Parqueadero.camioneta.setFraccionMinima(nuevoPrecio);
                return "Tarifa de Camioneta actualizada a $" + nuevoPrecio;
            default:
                return "Tipo de vehiculo invalido.";
        }
    }

    /** Genera factura para la cedula dada. Retorna mensaje con el monto. */
    public String generarFactura(int cedula) {
        if (!RegistroParqueo.RegistrosTotales.containsKey(cedula)) {
            return "No se encontro salida registrada para la cedula " + cedula;
        }
        RegistroParqueo reg = RegistroParqueo.RegistrosTotales.get(cedula);
        double tarifa;
        switch (reg.getVehiculo().getTipo()) {
            case 1: tarifa = Parqueadero.carro.getValorPorHora();     break;
            case 2: tarifa = Parqueadero.moto.getValorPorHora();      break;
            case 3: tarifa = Parqueadero.camioneta.getValorPorHora(); break;
            default: return "Tipo de vehiculo desconocido en el registro.";
        }
        double monto = (reg.getHoraSalida() - reg.getHoraEntrada()) * tarifa;
        FacturaPago factura = new FacturaPago(RegistroParqueo.contadorRegistros, "Hoy", monto);
        Contabilidad c = new Contabilidad(factura, reg);
        Parqueadero.contabilidad.put(reg.getIdRegistro(), c);
        RegistroParqueo.RegistrosTotales.remove(cedula);
        return "Factura generada para " + reg.getuser1().getNombre()
             + "\nVehiculo: " + reg.getVehiculo().getPlaca()
             + "\nHoras: " + (reg.getHoraSalida() - reg.getHoraEntrada())
             + "\nTotal a pagar: $" + monto;
    }
}
