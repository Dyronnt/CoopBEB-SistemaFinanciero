package dao;

import conexion.Conexion;
import modelo.AsesorFinanciero;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Dyron Torres
 */

public class AsesorFinancieroDAO {

    private Connection con = Conexion.getConexion();

    // INSERT
    public boolean insertar(AsesorFinanciero a) {
        String sql = "INSERT INTO asesor_financiero (id_asesor, nombre, apellido, especialidad, email, telefono) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, a.getIdAsesor());
            ps.setString(2, a.getNombre());
            ps.setString(3, a.getApellido());
            ps.setString(4, a.getEspecialidad());
            ps.setString(5, a.getEmail());
            ps.setLong(6, a.getTelefono());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar asesor: " + e.getMessage());
            return false;
        }
    }

    // UPDATE
    public boolean actualizar(AsesorFinanciero a) {
        String sql = "UPDATE asesor_financiero SET nombre=?, apellido=?, especialidad=?, email=?, telefono=? "
                   + "WHERE id_asesor=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getApellido());
            ps.setString(3, a.getEspecialidad());
            ps.setString(4, a.getEmail());
            ps.setLong(5, a.getTelefono());
            ps.setInt(6, a.getIdAsesor());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar asesor: " + e.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean eliminar(int idAsesor) {
        String sql = "DELETE FROM asesor_financiero WHERE id_asesor=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idAsesor);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar asesor: " + e.getMessage());
            return false;
        }
    }

    // SELECT por ID
    public AsesorFinanciero buscarPorId(int idAsesor) {
        String sql = "SELECT * FROM asesor_financiero WHERE id_asesor=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idAsesor);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapearAsesor(rs);
        } catch (SQLException e) {
            System.out.println("Error al buscar asesor: " + e.getMessage());
        }
        return null;
    }

    // SELECT todos
    public List<AsesorFinanciero> listarTodos() {
        List<AsesorFinanciero> lista = new ArrayList<>();
        String sql = "SELECT * FROM asesor_financiero ORDER BY apellido";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapearAsesor(rs));
        } catch (SQLException e) {
            System.out.println("Error al listar asesores: " + e.getMessage());
        }
        return lista;
    }

    // Mapeo ResultSet -> AsesorFinanciero
    private AsesorFinanciero mapearAsesor(ResultSet rs) throws SQLException {
        AsesorFinanciero a = new AsesorFinanciero();
        a.setIdAsesor(rs.getInt("id_asesor"));
        a.setNombre(rs.getString("nombre"));
        a.setApellido(rs.getString("apellido"));
        a.setEspecialidad(rs.getString("especialidad"));
        a.setEmail(rs.getString("email"));
        a.setTelefono(rs.getLong("telefono"));
        return a;
    }
}
