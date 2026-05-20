package parqueadero;

// Clase Usuario
public class Usuario {
    private int idUsuario;
    private String nombre;
    private int documento;
    private String telefono;
    private String correo;
    private String contrasena;
    private String rango;

    public Usuario(int idUsuario, String nombre, int documento,
                   String telefono, String correo, String contrasena, String rango) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.correo = correo;
        this.contrasena = contrasena;
        this.rango = rango;
    }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getDocumento() { return documento; }
    public void setDocumento(int documento) { this.documento = documento; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public String getRango() { return rango; }
    public void setRango(String rango) { this.rango = rango; }
}
