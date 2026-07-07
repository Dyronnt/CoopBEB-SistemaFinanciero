package dao;

import conexion.Conexion;
import modelo.ProductoFinanciero;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Dyron Torres
 */

public class ProductoFinancieroDAO {

    private Connection con = Conexion.getConexion();

    // INSERT
    public boolean insertar(ProductoFinanciero p) {
        String sql = "INSERT INTO producto_financiero (id_producto, nombre, tipo, descripcion, tasa_interes, requisitos) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getIdProducto());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getTipo());
            ps.setString(4, p.getDescripcion());
            ps.setDouble(5, p.getTasaInteres());
            ps.setString(6, p.getRequisitos());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar producto: " + e.getMessage());
            return false;
        }
    }

    // UPDATE
    public boolean actualizar(ProductoFinanciero p) {
        String sql = "UPDATE producto_financiero SET nombre=?, tipo=?, descripcion=?, tasa_interes=?, requisitos=? "
                   + "WHERE id_producto=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getTipo());
            ps.setString(3, p.getDescripcion());
            ps.setDouble(4, p.getTasaInteres());
            ps.setString(5, p.getRequisitos());
            ps.setInt(6, p.getIdProducto());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean eliminar(int idProducto) {
        String sql = "DELETE FROM producto_financiero WHERE id_producto=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }

    // SELECT todos
    public List<ProductoFinanciero> listarTodos() {
        List<ProductoFinanciero> lista = new ArrayList<>();
        String sql = "SELECT * FROM producto_financiero ORDER BY nombre";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapearProducto(rs));
        } catch (SQLException e) {
            System.out.println("Error al listar productos: " + e.getMessage());
        }
        return lista;
    }

    // Mapeo ResultSet -> ProductoFinanciero
    private ProductoFinanciero mapearProducto(ResultSet rs) throws SQLException {
        ProductoFinanciero p = new ProductoFinanciero();
        p.setIdProducto(rs.getInt("id_producto"));
        p.setNombre(rs.getString("nombre"));
        p.setTipo(rs.getString("tipo"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setTasaInteres(rs.getDouble("tasa_interes"));
        p.setRequisitos(rs.getString("requisitos"));
        return p;
    }
}
