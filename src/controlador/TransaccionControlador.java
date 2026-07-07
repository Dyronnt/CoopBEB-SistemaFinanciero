package controlador;

import dao.TransaccionDAO;
import modelo.Transaccion;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Dyron Torres
 */

public class TransaccionControlador {

    private TransaccionDAO transaccionDAO = new TransaccionDAO();

    public String registrarTransaccion(int idTransaccion, String tipo,
                                        double monto, String descripcion, int idCuenta) {
        if (tipo.isEmpty())
            return "Seleccione un tipo de transacción.";
        if (monto <= 0)
            return "El monto debe ser mayor a cero.";
        if (idCuenta == 0)
            return "Seleccione una cuenta válida.";

        Transaccion t = new Transaccion();
        t.setIdTransaccion(idTransaccion);
        t.setTipo(tipo);
        t.setMonto(monto);
        t.setFecha(new Date());
        t.setDescripcion(descripcion);
        t.setIdCuenta(idCuenta);

        return transaccionDAO.insertar(t) ? "OK" : "Error al registrar transacción.";
    }

    public String eliminarTransaccion(int idTransaccion) {
        if (idTransaccion == 0)
            return "Seleccione una transacción válida.";
        return transaccionDAO.eliminar(idTransaccion) ? "OK" : "Error al eliminar transacción.";
    }

    public List<Transaccion> obtenerTodasLasTransacciones() {
        return transaccionDAO.listarTodos();
    }
}