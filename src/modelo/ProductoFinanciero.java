package modelo;

/**
 *
 * @author Dyron Torres
 */

public class ProductoFinanciero {

    private int    idProducto;
    private String nombre;
    private String tipo;
    private String descripcion;
    private double tasaInteres;
    private String requisitos;

    public ProductoFinanciero() {}

    public ProductoFinanciero(int idProducto, String nombre, String tipo,
                              String descripcion, double tasaInteres, String requisitos) {
        this.idProducto  = idProducto;
        this.nombre      = nombre;
        this.tipo        = tipo;
        this.descripcion = descripcion;
        this.tasaInteres = tasaInteres;
        this.requisitos  = requisitos;
    }

    public int    getIdProducto()  { return idProducto; }
    public String getNombre()      { return nombre; }
    public String getTipo()        { return tipo; }
    public String getDescripcion() { return descripcion; }
    public double getTasaInteres() { return tasaInteres; }
    public String getRequisitos()  { return requisitos; }

    public void setIdProducto(int idProducto)    { this.idProducto  = idProducto; }
    public void setNombre(String nombre)          { this.nombre      = nombre; }
    public void setTipo(String tipo)              { this.tipo        = tipo; }
    public void setDescripcion(String desc)       { this.descripcion = desc; }
    public void setTasaInteres(double tasa)       { this.tasaInteres = tasa; }
    public void setRequisitos(String requisitos)  { this.requisitos  = requisitos; }

    @Override
    public String toString() {
        return nombre + " | Tipo: " + tipo + " | Tasa: " + tasaInteres + "%";
    }
}
