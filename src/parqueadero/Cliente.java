package parqueadero;

public class Cliente extends Usuario {
    private int idCliente;

    public Cliente(int idCliente, int idUsuario, String nombre,
                   int documento, String telefono,
                   String correo, String contrasena, String rango) {
        super(idUsuario, nombre, documento, telefono, correo, contrasena, "Cliente");
        this.idCliente = idCliente;
    }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
}
