package controlador;

import dao.AsesorFinancieroDAO;
import modelo.AsesorFinanciero;
import java.util.List;

/**
 *
 * @author Dyron Torres
 */

public class AsesorControlador {

    private AsesorFinancieroDAO asesorDAO = new AsesorFinancieroDAO();

    public String registrarAsesor(int idAsesor, String nombre, String apellido,
                                   String especialidad, String email, long telefono) {
        if (nombre.isEmpty() || apellido.isEmpty())
            return "El nombre y apellido son obligatorios.";
        if (especialidad.isEmpty())
            return "La especialidad es obligatoria.";
        if (email.isEmpty())
            return "El email es obligatorio.";

        AsesorFinanciero a = new AsesorFinanciero();
        a.setIdAsesor(idAsesor);
        a.setNombre(nombre);
        a.setApellido(apellido);
        a.setEspecialidad(especialidad);
        a.setEmail(email);
        a.setTelefono(telefono);

        return asesorDAO.insertar(a) ? "OK" : "Error al registrar asesor.";
    }

    public String actualizarAsesor(int idAsesor, String nombre, String apellido,
                                    String especialidad, String email, long telefono) {
        if (idAsesor == 0)
            return "Seleccione un asesor válido.";
        if (nombre.isEmpty() || apellido.isEmpty())
            return "El nombre y apellido son obligatorios.";

        AsesorFinanciero a = new AsesorFinanciero();
        a.setIdAsesor(idAsesor);
        a.setNombre(nombre);
        a.setApellido(apellido);
        a.setEspecialidad(especialidad);
        a.setEmail(email);
        a.setTelefono(telefono);

        return asesorDAO.actualizar(a) ? "OK" : "Error al actualizar asesor.";
    }

    public String eliminarAsesor(int idAsesor) {
        if (idAsesor == 0)
            return "Seleccione un asesor válido.";
        return asesorDAO.eliminar(idAsesor) ? "OK" : "Error al eliminar asesor.";
    }

    public List<AsesorFinanciero> obtenerTodosLosAsesores() {
        return asesorDAO.listarTodos();
    }
}