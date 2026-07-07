package dao;

import conexion.Conexion;
import modelo.Contrato;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Dyron Torres
 */

public class ContratoDAO {

    private Connection con = Conexion.getConexion();

    // INSERT
    public boolean insertar(Contrato c) {
        String sql = "INSERT INTO contrato (id_contrato, fecha_inicio, fecha_fin, estado, id_cliente, id_producto) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, c.getIdContrato());
            ps.setDate(2, new java.sql.Date(c.getFechaInicio().getTime()));
            ps.setDate(3, new java.sql.Date(c.getFechaFin().getTime()));
            ps.setString(4, c.getEstado());
            ps.setInt(5, c.getIdCliente());
            ps.setInt(6, c.getIdProducto());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar contrato: " + e.getMessage());
            return false;
        }
    }

    // UPDATE
    public boolean actualizar(Contrato c) {
        String sql = "UPDATE contrato SET fecha_fin=?, estado=? WHERE id_contrato=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, new java.sql.Date(c.getFechaFin().getTime()));
            ps.setString(2, c.getEstado());
            ps.setInt(3, c.getIdContrato());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar contrato: " + e.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean eliminar(int idContrato) {
        String sql = "DELETE FROM contrato WHERE id_contrato=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idContrato);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar contrato: " + e.getMessage());
            return false;
        }
    }

    // SELECT por cliente
    public List<Contrato> listarPorCliente(int idCliente) {
        List<Contrato> lista = new ArrayList<>();
        String sql = "SELECT * FROM contrato WHERE id_cliente=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapearContrato(rs));
        } catch (SQLException e) {
            System.out.println("Error al listar contratos: " + e.getMessage());
        }
        return lista;
    }

    // SELECT todos
    public List<Contrato> listarTodos() {
        List<Contrato> lista = new ArrayList<>();
        String sql = "SELECT * FROM contrato ORDER BY fecha_inicio DESC";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapearContrato(rs));
        } catch (SQLException e) {
            System.out.println("Error al listar contratos: " + e.getMessage());
        }
        return lista;
    }

    // Mapeo ResultSet -> Contrato
    private Contrato mapearContrato(ResultSet rs) throws SQLException {
        Contrato c = new Contrato();
        c.setIdContrato(rs.getInt("id_contrato"));
        c.setFechaInicio(rs.getDate("fecha_inicio"));
        c.setFechaFin(rs.getDate("fecha_fin"));
        c.setEstado(rs.getString("estado"));
        c.setIdCliente(rs.getInt("id_cliente"));
        c.setIdProducto(rs.getInt("id_producto"));
        return c;
    }
}
