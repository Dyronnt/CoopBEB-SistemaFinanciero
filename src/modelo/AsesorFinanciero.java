package modelo;

/**
 *
 * @author Dyron Torres
 */

public class AsesorFinanciero {

    private int    idAsesor;
    private String nombre;
    private String apellido;
    private String especialidad;
    private String email;
    private long   telefono;

    public AsesorFinanciero() {}

    public AsesorFinanciero(int idAsesor, String nombre, String apellido,
                            String especialidad, String email, long telefono) {
        this.idAsesor     = idAsesor;
        this.nombre       = nombre;
        this.apellido     = apellido;
        this.especialidad = especialidad;
        this.email        = email;
        this.telefono     = telefono;
    }

    public int    getIdAsesor()     { return idAsesor; }
    public String getNombre()       { return nombre; }
    public String getApellido()     { return apellido; }
    public String getEspecialidad() { return especialidad; }
    public String getEmail()        { return email; }
    public long   getTelefono()     { return telefono; }

    public void setIdAsesor(int idAsesor)         { this.idAsesor     = idAsesor; }
    public void setNombre(String nombre)           { this.nombre       = nombre; }
    public void setApellido(String apellido)       { this.apellido     = apellido; }
    public void setEspecialidad(String esp)        { this.especialidad = esp; }
    public void setEmail(String email)             { this.email        = email; }
    public void setTelefono(long telefono)         { this.telefono     = telefono; }

    @Override
    public String toString() {
        return nombre + " " + apellido + " - " + especialidad;
    }
}
