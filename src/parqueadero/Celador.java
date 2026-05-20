package parqueadero;

public class Celador extends Usuario {
    static int registros = 0;

    public Celador(int idUsuario, String nombre, int documento,
                   String telefono, String correo, String contrasena, String rango) {
        super(idUsuario, nombre, documento, telefono, correo, contrasena, "Celador");
    }

    /** Retorna mensaje de resultado */
    public String registrarEntrada(String placa, int tipo, String marca,
                                   String modelo, int cedula, double horaEntrada) {
        if (!Parqueadero.Clientes.containsKey(cedula)) {
            return "No existe un cliente con cedula " + cedula + ". Registrelo primero.";
        }
        if (RegistroParqueo.Registros.containsKey(placa)) {
            return "Ya hay un vehiculo con la placa " + placa + " en el parqueadero.";
        }
        if (Parqueadero.capacidadTotal <= 0) {
            return "No hay cupos disponibles en este momento.";
        }
        Usuario propietario = Parqueadero.Clientes.get(cedula);
        Vehiculo v = new Vehiculo(placa, tipo, marca, modelo, cedula);
        RegistroParqueo reg = new RegistroParqueo(registros, horaEntrada, 0, 0, false, propietario, v);
        reg.generarRegistro(reg);
        Parqueadero.getCapacidadTotal(-1);
        registros++;
        return "Entrada de " + placa + " registrada. Cupos restantes: " + Parqueadero.capacidadTotal;
    }

    /** Retorna mensaje de resultado */
    public String registrarSalida(String placa, double horaSalida) {
        if (!RegistroParqueo.Registros.containsKey(placa)) {
            return "No se encontro ningun vehiculo con la placa: " + placa;
        }
        RegistroParqueo reg = RegistroParqueo.Registros.get(placa);
        reg.setHoraSalida(horaSalida);
        RegistroParqueo.contadorRegistros = reg.getIdRegistro();
        RegistroParqueo.RegistrosTotales.put(reg.getuser1().getDocumento(), reg);
        RegistroParqueo.Registros.remove(placa);
        Parqueadero.getCapacidadTotal(1);
        return "Salida de " + placa + " registrada correctamente.";
    }

    /** Retorna info del vehiculo o mensaje de error */
    public String buscarVehiculo(String placa) {
        if (!RegistroParqueo.Registros.containsKey(placa)) {
            return "El vehiculo con placa " + placa + " no esta parqueado actualmente.";
        }
        RegistroParqueo reg = RegistroParqueo.Registros.get(placa);
        return "Placa: " + placa
             + "\nMarca: " + reg.getVehiculo().getMarca()
             + "\nModelo: " + reg.getVehiculo().getModelo()
             + "\nHora entrada: " + reg.getHoraEntrada()
             + "\nPropietario: " + reg.getuser1().getNombre();
    }
}
