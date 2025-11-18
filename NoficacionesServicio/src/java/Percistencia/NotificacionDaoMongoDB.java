/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Percistencia;

import modelo.Notificacion;
import Percistencia.interfaces.NotificacionDao;
import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.DeleteResult;
import org.bson.Document;
import org.bson.conversions.Bson;

import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author barro
 */
public class NotificacionDaoMongoDB implements NotificacionDao{
    private final MongoCollection<Document> coleccion;

    public NotificacionDaoMongoDB() {
        MongoDatabase db = ConexionMongo.obtenerConexion();
        this.coleccion = db.getCollection("notificaciones");
    }

    // 🔹 Crear una nueva notificación
    @Override
    public boolean crear(Notificacion notificacion) {
        try {
            Document doc = new Document()
                    .append("titulo", notificacion.getTitulo())
                    .append("descripcion", notificacion.getDescripcion())
                    .append("fecha", notificacion.getFecha())
                    .append("idUsuario", notificacion.getIdUsuario());
            coleccion.insertOne(doc);
            
            ObjectId objectId = doc.getObjectId("_id");
            notificacion.setId(objectId.toHexString());
            return true;
        } catch (Exception e) {
            System.err.println("Error al crear la notificación: " + e.getMessage());
            return false;
        }
    }

    // 🔹 Obtener todas las notificaciones de un usuario
    @Override
    public List<Notificacion> obtenerPorUsuario(int idUsuario) {
        List<Notificacion> lista = new ArrayList<>();
        try {
            Bson filtro = Filters.eq("idUsuario", idUsuario);
            FindIterable<Document> resultados = coleccion.find(filtro);
            for (Document doc : resultados) {
                lista.add(convertirADominio(doc));
            }
        } catch (Exception e) {
            System.err.println("Error al obtener notificaciones por usuario: " + e.getMessage());
        }
        return lista;
    }



    // 🔹 Eliminar una notificación por ID
    @Override
    public boolean eliminar(String id) {
        try {
        ObjectId objectId = new ObjectId(id); // Convertir el String al tipo ObjectId
        DeleteResult resultado = coleccion.deleteOne(new Document("_id", objectId));
        return resultado.getDeletedCount() > 0;
    } catch (Exception e) {
        System.err.println("Error al eliminar notificación: " + e.getMessage());
        return false;
    }
    }

    // 🔹 Convertir documento MongoDB → objeto Notificacion
    private Notificacion convertirADominio(Document doc) {
        Notificacion n = new Notificacion(
                doc.getString("titulo"),
                doc.getString("descripcion"),
                doc.getDate("fecha"),
                doc.getInteger("idUsuario", 0)
                
        );
        ObjectId objectId = doc.getObjectId("_id");
        n.setId(objectId.toHexString());
        return n;
    }
}
