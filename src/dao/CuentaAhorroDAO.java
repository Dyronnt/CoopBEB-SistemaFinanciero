package dao;

import conexion.Conexion;
import modelo.CuentaAhorro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Dyron Torres
 */

public class CuentaAhorroDAO {

    private Connection con = Conexion.getConexion();

    // INSERT
    public boolean insertar(CuentaAhorro ca) {
        String sql = "INSERT INTO cuenta_ahorro (id_cuenta, numero_cuenta, saldo, fecha_apertura, estado, id_cliente) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, ca.getIdCuenta());
            ps.setLong(2, ca.getNumeroCuenta());
            ps.setDouble(3, ca.getSaldo());
            ps.setDate(4, new java.sql.Date(ca.getFechaApertura().getTime()));
            ps.setString(5, ca.getEstado());
            ps.setInt(6, ca.getIdCliente());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar cuenta: " + e.getMessage());
            return false;
        }
    }

    // UPDATE
    public boolean actualizar(CuentaAhorro ca) {
        String sql = "UPDATE cuenta_ahorro SET saldo=?, estado=? WHERE id_cuenta=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, ca.getSaldo());
            ps.setString(2, ca.getEstado());
            ps.setInt(3, ca.getIdCuenta());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar cuenta: " + e.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean eliminar(int idCuenta) {
        String sql = "DELETE FROM cuenta_ahorro WHERE id_cuenta=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCuenta);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar cuenta: " + e.getMessage());
            return false;
        }
    }

    // SELECT por ID
    public CuentaAhorro buscarPorId(int idCuenta) {
        String sql = "SELECT * FROM cuenta_ahorro WHERE id_cuenta=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCuenta);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapearCuenta(rs);
        } catch (SQLException e) {
            System.out.println("Error al buscar cuenta: " + e.getMessage());
        }
        return null;
    }

    // SELECT por cliente
    public List<CuentaAhorro> listarPorCliente(int idCliente) {
        List<CuentaAhorro> lista = new ArrayList<>();
        String sql = "SELECT * FROM cuenta_ahorro WHERE id_cliente=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapearCuenta(rs));
        } catch (SQLException e) {
            System.out.println("Error al listar cuentas: " + e.getMessage());
        }
        return lista;
    }

    // SELECT todos
    public List<CuentaAhorro> listarTodos() {
        List<CuentaAhorro> lista = new ArrayList<>();
        String sql = "SELECT * FROM cuenta_ahorro ORDER BY id_cuenta";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapearCuenta(rs));
        } catch (SQLException e) {
            System.out.println("Error al listar cuentas: " + e.getMessage());
        }
        return lista;
    }

    // Mapeo ResultSet -> CuentaAhorro
    private CuentaAhorro mapearCuenta(ResultSet rs) throws SQLException {
        CuentaAhorro ca = new CuentaAhorro();
        ca.setIdCuenta(rs.getInt("id_cuenta"));
        ca.setNumeroCuenta(rs.getLong("numero_cuenta"));
        ca.setSaldo(rs.getDouble("saldo"));
        ca.setFechaApertura(rs.getDate("fecha_apertura"));
        ca.setEstado(rs.getString("estado"));
        ca.setIdCliente(rs.getInt("id_cliente"));
        return ca;
    }
}
