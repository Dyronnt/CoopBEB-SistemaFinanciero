package controlador;

import dao.PlanInversionDAO;
import modelo.PlanInversion;

import java.util.List;

/**
 * @author Dyron Torres
 */
public class PlanInversionControlador {

    private PlanInversionDAO planDAO = new PlanInversionDAO();

    public String registrarPlan(int idPlan, String nombrePlan, double tasaInteres,
                                 int plazoMeses, double montoMinimo, String estado, int idCliente) {
        if (nombrePlan.isEmpty())
            return "El nombre del plan es obligatorio.";
        if (tasaInteres <= 0)
            return "La tasa de interes debe ser mayor a cero.";
        if (plazoMeses <= 0)
            return "El plazo en meses debe ser mayor a cero.";
        if (montoMinimo <= 0)
            return "El monto minimo debe ser mayor a cero.";
        if (idCliente == 0)
            return "El ID de cliente es obligatorio.";

        PlanInversion p = new PlanInversion();
        p.setIdPlan(idPlan);
        p.setNombrePlan(nombrePlan);
        p.setTasaInteres(tasaInteres);
        p.setPlazoMeses(plazoMeses);
        p.setMontoMinimo(montoMinimo);
        p.setEstado(estado);
        p.setIdCliente(idCliente);

        return planDAO.insertar(p) ? "OK" : "Error al registrar plan.";
    }

    public String actualizarPlan(int idPlan, String nombrePlan, double tasaInteres,
                                  int plazoMeses, double montoMinimo, String estado) {
        if (idPlan == 0)
            return "Seleccione un plan valido.";
        if (nombrePlan.isEmpty())
            return "El nombre del plan es obligatorio.";

        PlanInversion p = new PlanInversion();
        p.setIdPlan(idPlan);
        p.setNombrePlan(nombrePlan);
        p.setTasaInteres(tasaInteres);
        p.setPlazoMeses(plazoMeses);
        p.setMontoMinimo(montoMinimo);
        p.setEstado(estado);

        return planDAO.actualizar(p) ? "OK" : "Error al actualizar plan.";
    }

    public String eliminarPlan(int idPlan) {
        if (idPlan == 0)
            return "Seleccione un plan valido.";
        return planDAO.eliminar(idPlan) ? "OK" : "Error al eliminar plan.";
    }

    public List<PlanInversion> obtenerTodosLosPlanes() {
        return planDAO.listarTodos();
    }
}
