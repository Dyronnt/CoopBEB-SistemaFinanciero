package modelo;

/**
 *
 * @author Dyron Torres
 */

import java.util.Date;

public class Transaccion {

    private int    idTransaccion;
    private String tipo;
    private double monto;
    private Date   fecha;
    private String descripcion;
    private int    idCuenta;

    public Transaccion() {}

    public Transaccion(int idTransaccion, String tipo, double monto,
                       Date fecha, String descripcion, int idCuenta) {
        this.idTransaccion = idTransaccion;
        this.tipo          = tipo;
        this.monto         = monto;
        this.fecha         = fecha;
        this.descripcion   = descripcion;
        this.idCuenta      = idCuenta;
    }

    public int    getIdTransaccion() { return idTransaccion; }
    public String getTipo()          { return tipo; }
    public double getMonto()         { return monto; }
    public Date   getFecha()         { return fecha; }
    public String getDescripcion()   { return descripcion; }
    public int    getIdCuenta()      { return idCuenta; }

    public void setIdTransaccion(int idTransaccion) { this.idTransaccion = idTransaccion; }
    public void setTipo(String tipo)                { this.tipo          = tipo; }
    public void setMonto(double monto)              { this.monto         = monto; }
    public void setFecha(Date fecha)                { this.fecha         = fecha; }
    public void setDescripcion(String descripcion)  { this.descripcion   = descripcion; }
    public void setIdCuenta(int idCuenta)           { this.idCuenta      = idCuenta; }

    @Override
    public String toString() {
        return tipo + " | Monto: " + monto + " | Fecha: " + fecha;
    }
}
