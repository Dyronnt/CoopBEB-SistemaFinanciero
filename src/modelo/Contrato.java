package modelo;

import java.util.Date;

/**
 *
 * @author Dyron Torres
 */

public class Contrato {

    private int    idContrato;
    private Date   fechaInicio;
    private Date   fechaFin;
    private String estado;
    private int    idCliente;
    private int    idProducto;

    public Contrato() {}

    public Contrato(int idContrato, Date fechaInicio, Date fechaFin,
                    String estado, int idCliente, int idProducto) {
        this.idContrato  = idContrato;
        this.fechaInicio = fechaInicio;
        this.fechaFin    = fechaFin;
        this.estado      = estado;
        this.idCliente   = idCliente;
        this.idProducto  = idProducto;
    }

    public int    getIdContrato()  { return idContrato; }
    public Date   getFechaInicio() { return fechaInicio; }
    public Date   getFechaFin()    { return fechaFin; }
    public String getEstado()      { return estado; }
    public int    getIdCliente()   { return idCliente; }
    public int    getIdProducto()  { return idProducto; }

    public void setIdContrato(int idContrato)    { this.idContrato  = idContrato; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }
    public void setFechaFin(Date fechaFin)       { this.fechaFin    = fechaFin; }
    public void setEstado(String estado)         { this.estado      = estado; }
    public void setIdCliente(int idCliente)      { this.idCliente   = idCliente; }
    public void setIdProducto(int idProducto)    { this.idProducto  = idProducto; }

    @Override
    public String toString() {
        return "Contrato #" + idContrato + " | Estado: " + estado;
    }
}
