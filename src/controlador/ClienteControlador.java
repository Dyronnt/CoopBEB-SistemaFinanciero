package controlador;

import dao.ClienteDAO;
import modelo.Cliente;
import java.util.List;

/**
 *
 * @author Dyron Torres
 */

public class ClienteControlador {

    private ClienteDAO clienteDAO = new ClienteDAO();

    public String registrarCliente(int id, String nombre, String apellido, long dni, String direccion, long telefono, String email) {
        
        if (nombre.isEmpty() || apellido.isEmpty()) {
            return "El nombre y apellido son obligatorios.";
        }
        if (dni == 0) {
            return "El DNI no puede estar vacío.";
        }

        Cliente c = new Cliente();
        c.setIdCliente(id);
        c.setNombre(nombre);
        c.setApellido(apellido);
        c.setDni(dni);
        c.setDireccion(direccion);
        c.setTelefono(telefono);
        c.setEmail(email);

        boolean resultado = clienteDAO.insertar(c);
        return resultado ? "OK" : "Error al registrar cliente.";
    }

    public String actualizarCliente(int id, String nombre, String apellido,
            long dni, String direccion, long telefono, String email) {
        if (id == 0) {
            return "Seleccione un cliente válido.";
        }
        if (nombre.isEmpty() || apellido.isEmpty()) {
            return "El nombre y apellido son obligatorios.";
        }

        Cliente c = new Cliente();
        c.setIdCliente(id);
        c.setNombre(nombre);
        c.setApellido(apellido);
        c.setDni(dni);
        c.setDireccion(direccion);
        c.setTelefono(telefono);
        c.setEmail(email);

        boolean resultado = clienteDAO.actualizar(c);
        return resultado ? "OK" : "Error al actualizar cliente.";
    }

    public String eliminarCliente(int id) {
        if (id == 0) {
            return "Seleccione un cliente válido.";
        }
        boolean resultado = clienteDAO.eliminar(id);
        return resultado ? "OK" : "Error al eliminar cliente.";
    }

    public List<Cliente> obtenerTodosLosClientes() {
        return clienteDAO.listarTodos();
    }
}
