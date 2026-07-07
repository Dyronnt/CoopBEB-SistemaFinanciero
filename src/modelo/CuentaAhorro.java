package modelo;

import java.util.Date;

/**
 *
 * @author Dyron Torres
 */

public class CuentaAhorro {

    private int    idCuenta;
    private long   numeroCuenta;
    private double saldo;
    private Date   fechaApertura;
    private String estado;
    private int    idCliente;

    public CuentaAhorro() {}

    public CuentaAhorro(int idCuenta, long numeroCuenta, double saldo,
                        Date fechaApertura, String estado, int idCliente) {
        this.idCuenta     = idCuenta;
        this.numeroCuenta = numeroCuenta;
        this.saldo        = saldo;
        this.fechaApertura = fechaApertura;
        this.estado       = estado;
        this.idCliente    = idCliente;
    }

    public int    getIdCuenta()      { return idCuenta; }
    public long   getNumeroCuenta()  { return numeroCuenta; }
    public double getSaldo()         { return saldo; }
    public Date   getFechaApertura() { return fechaApertura; }
    public String getEstado()        { return estado; }
    public int    getIdCliente()     { return idCliente; }

    public void setIdCuenta(int idCuenta)            { this.idCuenta      = idCuenta; }
    public void setNumeroCuenta(long numeroCuenta)   { this.numeroCuenta  = numeroCuenta; }
    public void setSaldo(double saldo)               { this.saldo         = saldo; }
    public void setFechaApertura(Date fechaApertura) { this.fechaApertura = fechaApertura; }
    public void setEstado(String estado)             { this.estado        = estado; }
    public void setIdCliente(int idCliente)          { this.idCliente     = idCliente; }

    @Override
    public String toString() {
        return "Cuenta N°: " + numeroCuenta + " | Saldo: " + saldo;
    }
}
