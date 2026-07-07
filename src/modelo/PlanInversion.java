package modelo;

/**
 *
 * @author Dyron Torres
 */

public class PlanInversion {

    private int    idPlan;
    private String nombrePlan;
    private double tasaInteres;
    private int    plazoMeses;
    private double montoMinimo;
    private String estado;
    private int    idCliente;

    public PlanInversion() {}

    public PlanInversion(int idPlan, String nombrePlan, double tasaInteres,
                         int plazoMeses, double montoMinimo, String estado, int idCliente) {
        this.idPlan      = idPlan;
        this.nombrePlan  = nombrePlan;
        this.tasaInteres = tasaInteres;
        this.plazoMeses  = plazoMeses;
        this.montoMinimo = montoMinimo;
        this.estado      = estado;
        this.idCliente   = idCliente;
    }

    public int    getIdPlan()      { return idPlan; }
    public String getNombrePlan()  { return nombrePlan; }
    public double getTasaInteres() { return tasaInteres; }
    public int    getPlazoMeses()  { return plazoMeses; }
    public double getMontoMinimo() { return montoMinimo; }
    public String getEstado()      { return estado; }
    public int    getIdCliente()   { return idCliente; }

    public void setIdPlan(int idPlan)           { this.idPlan      = idPlan; }
    public void setNombrePlan(String nombrePlan){ this.nombrePlan  = nombrePlan; }
    public void setTasaInteres(double tasa)     { this.tasaInteres = tasa; }
    public void setPlazoMeses(int plazoMeses)   { this.plazoMeses  = plazoMeses; }
    public void setMontoMinimo(double monto)    { this.montoMinimo = monto; }
    public void setEstado(String estado)        { this.estado      = estado; }
    public void setIdCliente(int idCliente)     { this.idCliente   = idCliente; }

    @Override
    public String toString() {
        return nombrePlan + " | Tasa: " + tasaInteres + "% | Plazo: " + plazoMeses + " meses";
    }
}
