package Persistencia;

import Modelo.Acceso;
import Persistencia.AccesoDao;

import Persistencia.ConexionPostgres;
import java.sql.*;
import Seguridad.HashUtil;
import java.util.ArrayList;
import java.util.List;

public class AccesoDaoPosgree implements  AccesoDao   {

    public Acceso obtenerAccesoPorCorreo(String correo) {
        String sql = "SELECT id_usuario, correo, \"contraseña\" FROM accesos WHERE correo = ?";

        try (Connection conn = ConexionPostgres.getConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, correo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Acceso a = new Acceso();
                a.setIdUsuario(rs.getInt("id_usuario"));
                a.setCorreo(rs.getString("correo"));
                a.setContrasenia(rs.getString("contraseña")); 
                return a; 
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null; 
    }

    public boolean registrarAcceso(Acceso acceso) {
        String sql = "INSERT INTO accesos (id_usuario, correo, \"contraseña\") VALUES (?, ?, ?)";
        try (Connection conn = ConexionPostgres.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, acceso.getIdUsuario());
            ps.setString(2, acceso.getCorreo());
            
            ps.setString(3, HashUtil.hash(acceso.getContrasenia()));
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean actualizarContraseniaPorCorreo(String correo, String nuevaContrasenia) {
        String sql = "UPDATE accesos SET \"contraseña\" = ? WHERE correo = ?";
        try (Connection conn = ConexionPostgres.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
          
            ps.setString(1, HashUtil.hash(nuevaContrasenia));
            ps.setString(2, correo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean actualizarCorreoPorIdUsuario(int idUsuario, String nuevoCorreo) {
        String sql = "UPDATE accesos SET correo = ? WHERE id_usuario = ?";
        try (Connection conn = ConexionPostgres.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevoCorreo);
            ps.setInt(2, idUsuario);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean actualizarContraseniaPorIdUsuario(int idUsuario, String nuevaContrasenia) {
        String sql = "UPDATE accesos SET \"contraseña\" = ? WHERE id_usuario = ?";
        try (Connection conn = ConexionPostgres.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, HashUtil.hash(nuevaContrasenia));
            ps.setInt(2, idUsuario);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
