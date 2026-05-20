package parqueadero;

public class FacturaPago {
    private int    idFactura;
    private String fechaPago;
    private double montoTotal;

    public FacturaPago(int idFactura, String fechaPago, double montoTotal) {
        this.idFactura  = idFactura;
        this.fechaPago  = fechaPago;
        this.montoTotal = montoTotal;
    }

    public int    getIdFactura()  { return idFactura; }
    public String getFechaPago()  { return fechaPago; }
    public double getMontoTotal() { return montoTotal; }
    public void   setMontoTotal(double m) { this.montoTotal = m; }
}
