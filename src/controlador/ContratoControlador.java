package controlador;

import dao.ContratoDAO;
import modelo.Contrato;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * @author Dyron Torres
 */
public class ContratoControlador {

    private ContratoDAO contratoDAO = new ContratoDAO();
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public String registrarContrato(int idContrato, String fechaInicio, String fechaFin,
                                     String estado, int idCliente, int idProducto) {
        if (fechaInicio.isEmpty() || fechaFin.isEmpty())
            return "Las fechas son obligatorias (dd/MM/yyyy).";
        if (estado.isEmpty())
            return "Seleccione un estado.";
        if (idCliente == 0)
            return "El ID de cliente es obligatorio.";
        if (idProducto == 0)
            return "El ID de producto es obligatorio.";

        try {
            Date dInicio = sdf.parse(fechaInicio);
            Date dFin    = sdf.parse(fechaFin);
            if (dFin.before(dInicio))
                return "La fecha de fin no puede ser anterior a la de inicio.";

            Contrato c = new Contrato();
            c.setIdContrato(idContrato);
            c.setFechaInicio(dInicio);
            c.setFechaFin(dFin);
            c.setEstado(estado);
            c.setIdCliente(idCliente);
            c.setIdProducto(idProducto);

            return contratoDAO.insertar(c) ? "OK" : "Error al registrar contrato.";
        } catch (ParseException e) {
            return "Formato de fecha invalido. Use dd/MM/yyyy.";
        }
    }

    public String actualizarContrato(int idContrato, String fechaFin, String estado) {
        if (idContrato == 0)
            return "Seleccione un contrato valido.";
        if (fechaFin.isEmpty())
            return "La fecha de fin es obligatoria (dd/MM/yyyy).";
        if (estado.isEmpty())
            return "Seleccione un estado.";

        try {
            Contrato c = new Contrato();
            c.setIdContrato(idContrato);
            c.setFechaFin(sdf.parse(fechaFin));
            c.setEstado(estado);

            return contratoDAO.actualizar(c) ? "OK" : "Error al actualizar contrato.";
        } catch (ParseException e) {
            return "Formato de fecha invalido. Use dd/MM/yyyy.";
        }
    }

    public String eliminarContrato(int idContrato) {
        if (idContrato == 0)
            return "Seleccione un contrato valido.";
        return contratoDAO.eliminar(idContrato) ? "OK" : "Error al eliminar contrato.";
    }

    public List<Contrato> obtenerTodosLosContratos() {
        return contratoDAO.listarTodos();
    }
}
