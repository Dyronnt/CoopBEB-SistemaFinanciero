package dao;

import conexion.Conexion;
import modelo.Transaccion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Dyron Torres
 */

public class TransaccionDAO {

    private Connection con = Conexion.getConexion();

    // INSERT
    public boolean insertar(Transaccion t) {
        String sql = "INSERT INTO transaccion (id_transaccion, tipo, monto, fecha, descripcion, id_cuenta) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, t.getIdTransaccion());
            ps.setString(2, t.getTipo());
            ps.setDouble(3, t.getMonto());
            ps.setDate(4, new java.sql.Date(t.getFecha().getTime()));
            ps.setString(5, t.getDescripcion());
            ps.setInt(6, t.getIdCuenta());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar transacción: " + e.getMessage());
            return false;
        }
    }

    // UPDATE
    public boolean actualizar(Transaccion t) {
        String sql = "UPDATE transaccion SET tipo=?, monto=?, descripcion=? WHERE id_transaccion=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, t.getTipo());
            ps.setDouble(2, t.getMonto());
            ps.setString(3, t.getDescripcion());
            ps.setInt(4, t.getIdTransaccion());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar transacción: " + e.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean eliminar(int idTransaccion) {
        String sql = "DELETE FROM transaccion WHERE id_transaccion=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idTransaccion);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar transacción: " + e.getMessage());
            return false;
        }
    }

    // SELECT por cuenta
    public List<Transaccion> listarPorCuenta(int idCuenta) {
        List<Transaccion> lista = new ArrayList<>();
        String sql = "SELECT * FROM transaccion WHERE id_cuenta=? ORDER BY fecha DESC";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCuenta);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapearTransaccion(rs));
        } catch (SQLException e) {
            System.out.println("Error al listar transacciones: " + e.getMessage());
        }
        return lista;
    }

    // SELECT todos
    public List<Transaccion> listarTodos() {
        List<Transaccion> lista = new ArrayList<>();
        String sql = "SELECT * FROM transaccion ORDER BY fecha DESC";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapearTransaccion(rs));
        } catch (SQLException e) {
            System.out.println("Error al listar transacciones: " + e.getMessage());
        }
        return lista;
    }

    // Mapeo ResultSet -> Transaccion
    private Transaccion mapearTransaccion(ResultSet rs) throws SQLException {
        Transaccion t = new Transaccion();
        t.setIdTransaccion(rs.getInt("id_transaccion"));
        t.setTipo(rs.getString("tipo"));
        t.setMonto(rs.getDouble("monto"));
        t.setFecha(rs.getDate("fecha"));
        t.setDescripcion(rs.getString("descripcion"));
        t.setIdCuenta(rs.getInt("id_cuenta"));
        return t;
    }
}
