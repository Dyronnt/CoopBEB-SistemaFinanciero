package modelo;

import java.util.Date;

/**
 *
 * @author Dyron Torres
 */

public class Cliente {

    private int    idCliente;
    private String nombre;
    private String apellido;
    private long   dni;
    private String direccion;
    private long   telefono;
    private String email;
    private Date   fechaRegistro;

    public Cliente() {}

    public Cliente(int idCliente, String nombre, String apellido, long dni,
                   String direccion, long telefono, String email, Date fechaRegistro) {
        this.idCliente     = idCliente;
        this.nombre        = nombre;
        this.apellido      = apellido;
        this.dni           = dni;
        this.direccion     = direccion;
        this.telefono      = telefono;
        this.email         = email;
        this.fechaRegistro = fechaRegistro;
    }

    public int    getIdCliente()     { return idCliente; }
    public String getNombre()        { return nombre; }
    public String getApellido()      { return apellido; }
    public long   getDni()           { return dni; }
    public String getDireccion()     { return direccion; }
    public long   getTelefono()      { return telefono; }
    public String getEmail()         { return email; }
    public Date   getFechaRegistro() { return fechaRegistro; }

    public void setIdCliente(int idCliente)         { this.idCliente     = idCliente; }
    public void setNombre(String nombre)             { this.nombre        = nombre; }
    public void setApellido(String apellido)         { this.apellido      = apellido; }
    public void setDni(long dni)                     { this.dni           = dni; }
    public void setDireccion(String direccion)       { this.direccion     = direccion; }
    public void setTelefono(long telefono)           { this.telefono      = telefono; }
    public void setEmail(String email)               { this.email         = email; }
    public void setFechaRegistro(Date fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    @Override
    public String toString() {
        return nombre + " " + apellido;
    }
}
