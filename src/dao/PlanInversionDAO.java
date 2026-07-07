package dao;

import conexion.Conexion;
import modelo.PlanInversion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Dyron Torres
 */

public class PlanInversionDAO {

    private Connection con = Conexion.getConexion();

    // INSERT
    public boolean insertar(PlanInversion p) {
        String sql = "INSERT INTO plan_inversion (id_plan, nombre_plan, tasa_interes, plazo_meses, monto_minimo, estado, id_cliente) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getIdPlan());
            ps.setString(2, p.getNombrePlan());
            ps.setDouble(3, p.getTasaInteres());
            ps.setInt(4, p.getPlazoMeses());
            ps.setDouble(5, p.getMontoMinimo());
            ps.setString(6, p.getEstado());
            ps.setInt(7, p.getIdCliente());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar plan: " + e.getMessage());
            return false;
        }
    }

    // UPDATE
    public boolean actualizar(PlanInversion p) {
        String sql = "UPDATE plan_inversion SET nombre_plan=?, tasa_interes=?, plazo_meses=?, monto_minimo=?, estado=? "
                   + "WHERE id_plan=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombrePlan());
            ps.setDouble(2, p.getTasaInteres());
            ps.setInt(3, p.getPlazoMeses());
            ps.setDouble(4, p.getMontoMinimo());
            ps.setString(5, p.getEstado());
            ps.setInt(6, p.getIdPlan());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar plan: " + e.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean eliminar(int idPlan) {
        String sql = "DELETE FROM plan_inversion WHERE id_plan=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idPlan);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar plan: " + e.getMessage());
            return false;
        }
    }

    // SELECT por cliente
    public List<PlanInversion> listarPorCliente(int idCliente) {
        List<PlanInversion> lista = new ArrayList<>();
        String sql = "SELECT * FROM plan_inversion WHERE id_cliente=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapearPlan(rs));
        } catch (SQLException e) {
            System.out.println("Error al listar planes: " + e.getMessage());
        }
        return lista;
    }

    // SELECT todos
    public List<PlanInversion> listarTodos() {
        List<PlanInversion> lista = new ArrayList<>();
        String sql = "SELECT * FROM plan_inversion ORDER BY id_plan";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapearPlan(rs));
        } catch (SQLException e) {
            System.out.println("Error al listar planes: " + e.getMessage());
        }
        return lista;
    }

    // Mapeo ResultSet -> PlanInversion
    private PlanInversion mapearPlan(ResultSet rs) throws SQLException {
        PlanInversion p = new PlanInversion();
        p.setIdPlan(rs.getInt("id_plan"));
        p.setNombrePlan(rs.getString("nombre_plan"));
        p.setTasaInteres(rs.getDouble("tasa_interes"));
        p.setPlazoMeses(rs.getInt("plazo_meses"));
        p.setMontoMinimo(rs.getDouble("monto_minimo"));
        p.setEstado(rs.getString("estado"));
        p.setIdCliente(rs.getInt("id_cliente"));
        return p;
    }
}
