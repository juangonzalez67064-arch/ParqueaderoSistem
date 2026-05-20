package parqueadero;

// Clase Tarifa
public class Tarifa {

    private int idTarifa;
    private String tipoVehiculo;
    private double valorPorHora;
    private double fraccionMinima;

    public Tarifa(int idTarifa, String tipoVehiculo,
                  double valorPorHora, double fraccionMinima) {
        this.idTarifa = idTarifa;
        this.tipoVehiculo = tipoVehiculo;
        this.valorPorHora = valorPorHora;
        this.fraccionMinima = fraccionMinima;
    }

    public int getIdTarifa() { return idTarifa; }
    public void setIdTarifa(int idTarifa) { this.idTarifa = idTarifa; }

    public String getTipoVehiculo() { return tipoVehiculo; }
    public void setTipoVehiculo(String tipoVehiculo) { this.tipoVehiculo = tipoVehiculo; }

    public double getValorPorHora() { return valorPorHora; }
    public void setValorPorHora(double valorPorHora) { this.valorPorHora = valorPorHora; }

    public double getFraccionMinima() { return fraccionMinima; }
    public void setFraccionMinima(double fraccionMinima) { this.fraccionMinima = fraccionMinima; }
}
