package parqueadero;

// Clase RegistroParqueo
import java.util.SortedMap;
import java.util.TreeMap;

public class RegistroParqueo {

    // Registros activos (vehiculos que estan dentro): clave = placa
    static SortedMap<String, RegistroParqueo> Registros = new TreeMap<>();
    // Registros finalizados (vehiculos que ya salieron): clave = cedula propietario
    static SortedMap<Integer, RegistroParqueo> RegistrosTotales = new TreeMap<>();

    static int contadorRegistros = 0;

    private int idRegistro;
    private double horaEntrada;
    private double horaSalida;
    private double costoAcumulado;
    private boolean estadoPago;
    private Usuario user1;
    private Vehiculo vehiculo1;

    public RegistroParqueo(int idRegistro, double horaEntrada,
                           double horaSalida, double costoAcumulado,
                           boolean estadoPago, Usuario user1, Vehiculo vehiculo1) {
        this.idRegistro = idRegistro;
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
        this.costoAcumulado = costoAcumulado;
        this.estadoPago = estadoPago;
        this.user1 = user1;
        this.vehiculo1 = vehiculo1;
    }

    public int getIdRegistro() { return idRegistro; }
    public void setIdRegistro(int idRegistro) { this.idRegistro = idRegistro; }

    public Vehiculo getVehiculo() { return vehiculo1; }
    public void setVehiculo(Vehiculo vehiculo1) { this.vehiculo1 = vehiculo1; }

    public double getHoraEntrada() { return horaEntrada; }
    public void setHoraEntrada(double horaEntrada) { this.horaEntrada = horaEntrada; }

    public double getHoraSalida() { return horaSalida; }
    public void setHoraSalida(double horaSalida) { this.horaSalida = horaSalida; }

    public double getCostoAcumulado() { return costoAcumulado; }
    public void setCostoAcumulado(double costoAcumulado) { this.costoAcumulado = costoAcumulado; }

    public Usuario getuser1() { return user1; }
    public void setUser1(Usuario user1) { this.user1 = user1; }

    public boolean getEstadoPago() { return estadoPago; }
    public void setEstadoPago(boolean estadoPago) { this.estadoPago = estadoPago; }

    public double calcularCosto() { return costoAcumulado; }

    public void validarSalida() {
        System.out.println("Salida validada");
    }

    public void generarRegistro(RegistroParqueo registro1) {
        Registros.put(registro1.getVehiculo().getPlaca(), registro1);
    }
}
