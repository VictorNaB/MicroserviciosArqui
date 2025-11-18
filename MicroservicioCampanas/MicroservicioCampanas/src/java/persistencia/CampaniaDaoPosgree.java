/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import persistencia.CampaniaDao;
import modelo.Campania;
import modelo.CompaniaDTO;
import persistencia.Bd;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;


/**
 *
 * @author Vector
 */
public class CampaniaDaoPosgree implements CampaniaDao {

    static final String DB_URL = "jdbc:postgresql://localhost:5432/Prueba2";
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "salchipapa123";

    public CampaniaDaoPosgree() {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public int save(Campania c) {
        String sql = "INSERT INTO \"campañas\" (id_usuario, fecha_publicacion, titulo, descripcion,imagen) "
                + "VALUES (?, ?, ?, ?,?) RETURNING \"id_campaña\"";

        int idCampania = -1;

        try {
            Bd bd = new Bd(DB_URL, DB_USER, DB_PASSWORD);
            try (Connection conn = bd.getConn()) {

                try (PreparedStatement stmt = conn.prepareStatement(sql)) {

                    Date fecha = c.getFechaPublicacion();
                    if (fecha == null) {
                        fecha = new Date();
                    }

                    stmt.setInt(1, c.getIdUsuario());
                    stmt.setDate(2, new java.sql.Date(fecha.getTime()));
                    stmt.setString(3, c.getTitulo());
                    stmt.setString(4, c.getDescripcion());
                    stmt.setString(5, c.getUrlImagen());

                    try (ResultSet rs = stmt.executeQuery()) {
                        if (rs.next()) {
                            idCampania = rs.getInt("id_campaña");
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error al registrar la campaña: " + e.getMessage());
        }

        return idCampania;
    }

    public List<Campania> getAll() {
        List<Campania> lista = new ArrayList<>();

        String sql = "SELECT * FROM campañas";

        try {
            Bd bd = new Bd(DB_URL, DB_USER, DB_PASSWORD);
            try (Connection conn = bd.getConn(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    Campania c = new Campania();
                    c.setIdCampania(rs.getInt("id_campaña"));
                    c.setIdUsuario(rs.getInt("id_usuario"));
                    c.setFechaPublicacion(rs.getDate("fecha_publicacion"));
                    c.setTitulo(rs.getString("titulo"));
                    c.setDescripcion(rs.getString("descripcion"));
                    c.setMonto(rs.getInt("monto_recaudado"));
                    c.setUrlImagen(rs.getString("imagen"));
                    

                    lista.add(c);
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error al obtener las campañas: " + e.getMessage());
        }

        return lista;
    }

    public boolean ActualizarCampanias(Campania c) {
        String sql = """
        UPDATE campañas x
        SET titulo = ?, descripcion = ?, fecha_publicacion = ?, imagen = ?
        WHERE x.id_campaña = ?
        AND NOT EXISTS (
            SELECT 1 FROM donaciones d WHERE d.id_campaña = x.id_campaña
        )
    """;

        try (Connection conn = new Bd(DB_URL, DB_USER, DB_PASSWORD).getConn(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            Date fecha = c.getFechaPublicacion() != null ? c.getFechaPublicacion() : new Date();

            stmt.setString(1, c.getTitulo());
            stmt.setString(2, c.getDescripcion());
            stmt.setDate(3, new java.sql.Date(fecha.getTime()));
             stmt.setString(4,c.getUrlImagen());
            stmt.setInt(5, c.getIdCampania());
            
            int filas = stmt.executeUpdate();
            return filas > 0;

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error al actualizar campaña: " + e.getMessage());
            return false;
        }
    }

    public boolean EliminarCampañas(int idCampania) {
        final String sql
                = "DELETE FROM campañas x WHERE x.id_campaña = ? AND NOT EXISTS (SELECT 1 FROM donaciones d WHERE d.id_campaña = x.id_campaña)";
        try (Connection conn = new Bd(DB_URL, DB_USER, DB_PASSWORD).getConn(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idCampania);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error al eliminar (RF20) la campaña: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Campania> buscar(String nombre) {
        List<Campania> lista = new ArrayList<>();
        String sql = "SELECT id_campaña, id_usuario, fecha_publicacion, titulo, descripcion, monto_recaudado, imagen " +
                 "FROM campañas WHERE titulo ILIKE ?";
        try (Connection conn = new Bd(DB_URL, DB_USER, DB_PASSWORD).getConn(); 
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + nombre + "%");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {

                Campania c = new Campania();
                c.setIdCampania(rs.getInt("id_campaña"));
                c.setIdUsuario(rs.getInt("id_usuario"));
                c.setFechaPublicacion(rs.getDate("fecha_publicacion"));
                c.setTitulo(rs.getString("titulo"));
                c.setDescripcion(rs.getString("descripcion"));
                c.setMonto(rs.getInt("monto_recaudado"));
                c.setUrlImagen(rs.getString("imagen"));
                lista.add(c);

            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error al buscar campañas: " + e.getMessage());
        }
        return lista;
    }

    public List<Campania> CampañasdeUsuarios(int idUsuario) {
        List<Campania> lista = new ArrayList<>();
        final String sql
                = "SELECT id_campaña, id_usuario, fecha_publicacion,titulo,descripcion,monto_recaudado,imagen FROM campañas WHERE id_usuario = ? ORDER BY id_campaña DESC";

        try (Connection conn = new Bd(DB_URL, DB_USER, DB_PASSWORD).getConn(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idUsuario);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Campania c = new Campania();
                    c.setIdCampania(rs.getInt("id_campaña"));
                    c.setIdUsuario(rs.getInt("id_usuario"));
                    c.setFechaPublicacion(rs.getDate("fecha_publicacion"));
                    c.setTitulo(rs.getString("titulo"));
                    c.setDescripcion(rs.getString("descripcion"));
                    c.setMonto(rs.getInt("monto_recaudado"));
                    c.setUrlImagen(rs.getString("imagen"));
                    lista.add(c);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar campañas por usuario: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("DEBUG CampaniasdeUsuarios(id=" + idUsuario + ") -> size=" + lista.size());
        return lista;
    }
    
    public List<Campania> obtenerCampaniaPorId(int idCampania) {
         List<Campania> lista = new ArrayList<>();

        final String sql
                = "SELECT id_campaña, id_usuario, fecha_publicacion, titulo, descripcion, "
                + "monto_recaudado, imagen "
                + "FROM campañas WHERE id_campaña = ?";

        try (Connection conn = new Bd(DB_URL, DB_USER, DB_PASSWORD).getConn(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idCampania);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    
                    Campania campania = new Campania();
                    campania.setIdCampania(rs.getInt("id_campaña"));
                    campania.setIdUsuario(rs.getInt("id_usuario"));
                    campania.setFechaPublicacion(rs.getDate("fecha_publicacion"));
                    campania.setTitulo(rs.getString("titulo"));
                    campania.setDescripcion(rs.getString("descripcion"));
                    campania.setMonto(rs.getInt("monto_recaudado"));
                    campania.setUrlImagen(rs.getString("imagen"));
                    lista.add(campania);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener campaña por ID: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("DEBUG obtenerCampaniaPorId(" + idCampania + ") -> "
                + (lista != null ? "ENCONTRADA" : "NO ENCONTRADA"));

        return lista;
    }

}
