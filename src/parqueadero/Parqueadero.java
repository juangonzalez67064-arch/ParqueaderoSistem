package parqueadero;

import java.util.SortedMap;
import java.util.TreeMap;

public class Parqueadero {

    static Tarifa carro     = new Tarifa(1, "Carro",     3000, 3000);
    static Tarifa moto      = new Tarifa(2, "Moto",      1000, 1000);
    static Tarifa camioneta = new Tarifa(3, "Camioneta", 4000, 4000);

    static SortedMap<Integer, Usuario>      Clientes     = new TreeMap<>();
    static SortedMap<Integer, Contabilidad> contabilidad = new TreeMap<>();

    private int    idParqueadero;
    private String nombre;
    private String direccion;
    static int capacidadTotal = 10;
    static int idUsuarios     = 3;

    static Celador       celacho;
    static Administrador admin;

    public Parqueadero(int idParqueadero, String nombre, String direccion) {
        this.idParqueadero = idParqueadero;
        this.nombre        = nombre;
        this.direccion     = direccion;

        celacho = new Celador(2, "Javier", 3452, "3123304871", "javier09@park.co", "3452", "Celador");
        admin   = new Administrador(1, "Jacobo", 1055, "3152288821", "admin@park.co", "1055", "admin");

        Clientes.put(3452, celacho);
        Clientes.put(1055, admin);
    }

    public static int getCapacidadTotal(int delta) {
        capacidadTotal += delta;
        return capacidadTotal;
    }

    public String getNombre()    { return nombre; }
    public String getDireccion() { return direccion; }
}
