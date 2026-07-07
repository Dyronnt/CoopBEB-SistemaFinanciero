package controlador;

import dao.ProductoFinancieroDAO;
import modelo.ProductoFinanciero;
import java.util.List;

/**
 *
 * @author Dyron Torres
 */


public class ProductoFinancieroControlador {

    private ProductoFinancieroDAO productoDAO = new ProductoFinancieroDAO();

    public String registrarProducto(int idProducto, String nombre, String tipo,
                                     String descripcion, double tasaInteres, String requisitos) {
        if (nombre.isEmpty())
            return "El nombre del producto es obligatorio.";
        if (tipo.isEmpty())
            return "El tipo de producto es obligatorio.";
        if (tasaInteres < 0)
            return "La tasa de interés no puede ser negativa.";

        ProductoFinanciero p = new ProductoFinanciero();
        p.setIdProducto(idProducto);
        p.setNombre(nombre);
        p.setTipo(tipo);
        p.setDescripcion(descripcion);
        p.setTasaInteres(tasaInteres);
        p.setRequisitos(requisitos);

        return productoDAO.insertar(p) ? "OK" : "Error al registrar producto.";
    }

    public String actualizarProducto(int idProducto, String nombre, String tipo,
                                      String descripcion, double tasaInteres, String requisitos) {
        if (idProducto == 0)
            return "Seleccione un producto válido.";
        if (nombre.isEmpty())
            return "El nombre del producto es obligatorio.";

        ProductoFinanciero p = new ProductoFinanciero();
        p.setIdProducto(idProducto);
        p.setNombre(nombre);
        p.setTipo(tipo);
        p.setDescripcion(descripcion);
        p.setTasaInteres(tasaInteres);
        p.setRequisitos(requisitos);

        return productoDAO.actualizar(p) ? "OK" : "Error al actualizar producto.";
    }

    public String eliminarProducto(int idProducto) {
        if (idProducto == 0)
            return "Seleccione un producto válido.";
        return productoDAO.eliminar(idProducto) ? "OK" : "Error al eliminar producto.";
    }

    public List<ProductoFinanciero> obtenerTodosLosProductos() {
        return productoDAO.listarTodos();
    }
}