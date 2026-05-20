package parqueadero;

// Clase Vehiculo
public class Vehiculo {

    private String placa;
    private int tipo;   // 1=Carro, 2=Moto, 3=Camioneta
    private String marca;
    private String modelo;
    private int cedula;

    public Vehiculo(String placa, int tipo, String marca, String modelo, int cedula) {
        this.placa = placa;
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
        this.cedula = cedula;
    }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public int getTipo() { return tipo; }
    public void setTipo(int tipo) { this.tipo = tipo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getCedula() { return cedula; }
    public void setCedula(int cedula) { this.cedula = cedula; }
}
