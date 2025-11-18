package Persistencia;

import Modelo.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Modelo.Acceso;

public class UsuarioDAO {

    public int registrarUsuario(Usuario usuario, String correo, String contrasenia) {
    String sql = "INSERT INTO usuarios (id_tipo_documento, documento_usuario, nombre_usuario, apellidos_usuario, genero_usuario, idRol, fecha_nacimiento_usuario, id_tipo_telefono, telefono) "
               + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING cod_usuario";
    try (Connection conn = ConexionPostgres.getConexion();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, usuario.getIdTipoDocumento());
        ps.setString(2, usuario.getDocumentoUsuario());
        ps.setString(3, usuario.getNombreUsuario());
        ps.setString(4, usuario.getApellidosUsuario());
        ps.setString(5, usuario.getGeneroUsuario());
        ps.setInt(6, usuario.getIdRol());

        ps.setDate(7, new java.sql.Date(usuario.getFechaNacimientoUsuario().getTime()));
        ps.setInt(8, usuario.getIdTipoTelefono());
        ps.setString(9, usuario.getTelefono());

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            int codUsuario = rs.getInt("cod_usuario");

            // registrar acceso correctamente
            AccesoDaoPosgree accesoDAO = new AccesoDaoPosgree();
            Acceso acceso = new Acceso(codUsuario, correo, contrasenia);

            boolean ok = accesoDAO.registrarAcceso(acceso);

            if (ok) return codUsuario;
            else {
                try (PreparedStatement del = conn.prepareStatement("DELETE FROM usuarios WHERE cod_usuario = ?")) {
                    del.setInt(1, codUsuario);
                    del.executeUpdate();
                }
                return -1;
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return -1;
}



    public Usuario obtenerUsuarioPorCorreo(String correo) {
        String sql = "SELECT u.cod_usuario, u.id_tipo_documento, u.documento_usuario, u.nombre_usuario, u.apellidos_usuario, u.genero_usuario, u.idRol, u.fecha_nacimiento_usuario, u.id_tipo_telefono, u.telefono "
                   + "FROM usuarios u INNER JOIN accesos a ON u.cod_usuario = a.id_usuario WHERE a.correo = ?";
        try (Connection conn = ConexionPostgres.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, correo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Usuario u = new Usuario();
                u.setCodUsuario(rs.getInt("cod_usuario"));
                u.setIdTipoDocumento(rs.getInt("id_tipo_documento"));
                u.setDocumentoUsuario(rs.getString("documento_usuario"));
                u.setNombreUsuario(rs.getString("nombre_usuario"));
                u.setApellidosUsuario(rs.getString("apellidos_usuario"));
                u.setGeneroUsuario(rs.getString("genero_usuario"));
                u.setIdRol(rs.getInt("idRol"));
                u.setFechaNacimientoUsuario(rs.getDate("fecha_nacimiento_usuario"));
                u.setIdTipoTelefono(rs.getInt("id_tipo_telefono"));
                u.setTelefono(rs.getString("telefono"));
                return u;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private boolean correoExisteEnOtroUsuario(Connection conn, String correo, int codUsuario) throws SQLException {
        String sql = "SELECT id_usuario FROM accesos WHERE correo = ? AND id_usuario <> ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setInt(2, codUsuario);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        }
    }

    public boolean actualizarUsuario(Usuario usuario, String nuevoCorreo) {
        String sqlUpdateUsuario = "UPDATE usuarios SET id_tipo_documento = ?, documento_usuario = ?, nombre_usuario = ?, apellidos_usuario = ?, genero_usuario = ?, idRol = ?, fecha_nacimiento_usuario = ?, id_tipo_telefono = ?, telefono = ? WHERE cod_usuario = ?";
        String sqlUpdateAccesoCorreo = "UPDATE accesos SET correo = ? WHERE id_usuario = ?";
        Connection conn = null;
        try {
            conn = ConexionPostgres.getConexion();
            conn.setAutoCommit(false);

            if (correoExisteEnOtroUsuario(conn, nuevoCorreo, usuario.getCodUsuario())) {
                conn.rollback();
                return false; 
            }

            try (PreparedStatement ps = conn.prepareStatement(sqlUpdateUsuario)) {
                ps.setInt(1, usuario.getIdTipoDocumento());
                ps.setString(2, usuario.getDocumentoUsuario());
                ps.setString(3, usuario.getNombreUsuario());
                ps.setString(4, usuario.getApellidosUsuario());
                ps.setString(5, usuario.getGeneroUsuario());
                ps.setInt(6, usuario.getIdRol());
                if (usuario.getFechaNacimientoUsuario() != null) {
                    ps.setDate(7, new java.sql.Date(usuario.getFechaNacimientoUsuario().getTime()));
                } else {
                    ps.setNull(7, Types.DATE);
                }
                ps.setInt(8, usuario.getIdTipoTelefono());
                ps.setString(9, usuario.getTelefono());
                ps.setInt(10, usuario.getCodUsuario());
                ps.executeUpdate();
            }

            try (PreparedStatement ps2 = conn.prepareStatement(sqlUpdateAccesoCorreo)) {
                ps2.setString(1, nuevoCorreo);
                ps2.setInt(2, usuario.getCodUsuario());
                ps2.executeUpdate();
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            try { if (conn != null) conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
        } finally {
            try { if (conn != null) conn.setAutoCommit(true); } catch (SQLException ex) { ex.printStackTrace(); }
        }
        return false;
    }

    public boolean actualizarClave(String correo, String nuevaClave) {
        AccesoDaoPosgree aDao = new AccesoDaoPosgree();
        return aDao.actualizarContraseniaPorCorreo(correo, nuevaClave);
    }

    public List<Usuario> listarUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT u.cod_usuario, u.nombre_usuario, a.correo FROM usuarios u LEFT JOIN accesos a ON u.cod_usuario = a.id_usuario";
        try (Connection conn = ConexionPostgres.getConexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setCodUsuario(rs.getInt("cod_usuario"));
                u.setNombreUsuario(rs.getString("nombre_usuario"));
                lista.add(u);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    public boolean actualizarSoloDatosUsuario(Usuario usuario) {
    String sqlUpdateUsuario = 
        "UPDATE usuarios SET id_tipo_documento = ?, documento_usuario = ?, nombre_usuario = ?, " +
        "apellidos_usuario = ?, genero_usuario = ?, idRol = ?, fecha_nacimiento_usuario = ?, " +
        "id_tipo_telefono = ?, telefono = ? WHERE cod_usuario = ?";

    Connection conn = null;

    try {
        conn = ConexionPostgres.getConexion();
        conn.setAutoCommit(false);

        try (PreparedStatement ps = conn.prepareStatement(sqlUpdateUsuario)) {
            ps.setInt(1, usuario.getIdTipoDocumento());
            ps.setString(2, usuario.getDocumentoUsuario());
            ps.setString(3, usuario.getNombreUsuario());
            ps.setString(4, usuario.getApellidosUsuario());
            ps.setString(5, usuario.getGeneroUsuario());
            ps.setInt(6, usuario.getIdRol());

            if (usuario.getFechaNacimientoUsuario() != null) {
                ps.setDate(7, new java.sql.Date(usuario.getFechaNacimientoUsuario().getTime()));
            } else {
                ps.setNull(7, Types.DATE);
            }

            ps.setInt(8, usuario.getIdTipoTelefono());
            ps.setString(9, usuario.getTelefono());
            ps.setInt(10, usuario.getCodUsuario());

            ps.executeUpdate();
        }

        conn.commit();
        return true;

    } catch (SQLException e) {
        e.printStackTrace();
        try { 
            if (conn != null) conn.rollback();
        } catch (SQLException ex) { ex.printStackTrace(); }
    } finally {
        try { 
            if (conn != null) conn.setAutoCommit(true); 
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    return false;
}
}
