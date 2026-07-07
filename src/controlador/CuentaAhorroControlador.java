package controlador;

import dao.CuentaAhorroDAO;
import modelo.CuentaAhorro;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Dyron Torres
 */

public class CuentaAhorroControlador {

    private CuentaAhorroDAO cuentaDAO = new CuentaAhorroDAO();

    public String registrarCuenta(int idCuenta, long numeroCuenta, double saldo,
                                   String estado, int idCliente) {
        if (numeroCuenta == 0)
            return "El número de cuenta es obligatorio.";
        if (idCliente == 0)
            return "Seleccione un cliente válido.";
        if (saldo < 0)
            return "El saldo no puede ser negativo.";

        CuentaAhorro ca = new CuentaAhorro();
        ca.setIdCuenta(idCuenta);
        ca.setNumeroCuenta(numeroCuenta);
        ca.setSaldo(saldo);
        ca.setFechaApertura(new Date());
        ca.setEstado(estado);
        ca.setIdCliente(idCliente);

        return cuentaDAO.insertar(ca) ? "OK" : "Error al registrar cuenta.";
    }

    public String actualizarCuenta(int idCuenta, double saldo, String estado) {
        if (idCuenta == 0)
            return "Seleccione una cuenta válida.";

        CuentaAhorro ca = new CuentaAhorro();
        ca.setIdCuenta(idCuenta);
        ca.setSaldo(saldo);
        ca.setEstado(estado);

        return cuentaDAO.actualizar(ca) ? "OK" : "Error al actualizar cuenta.";
    }

    public String eliminarCuenta(int idCuenta) {
        if (idCuenta == 0)
            return "Seleccione una cuenta válida.";
        return cuentaDAO.eliminar(idCuenta) ? "OK" : "Error al eliminar cuenta.";
    }

    public List<CuentaAhorro> obtenerTodasLasCuentas() {
        return cuentaDAO.listarTodos();
    }
}