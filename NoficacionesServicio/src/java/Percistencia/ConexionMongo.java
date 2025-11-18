/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Percistencia;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

/**
 *
 * @author barro
 */
public class ConexionMongo {
    private static MongoClient cliente;
    private static MongoDatabase baseDatos;

    public static MongoDatabase obtenerConexion() {
        if (baseDatos == null) {
            // Si usas Mongo local
            String uri = "mongodb://localhost:27017";

            // Si usas MongoDB Atlas, reemplaza por tu cadena:
            // String uri = "mongodb+srv://usuario:clave@cluster.mongodb.net/";

            cliente = MongoClients.create(uri);
            baseDatos = cliente.getDatabase("notificacionesDB");
            System.out.println("✅ Conectado a MongoDB correctamente.");
        }
        return baseDatos;
    }

    public static void cerrar() {
        if (cliente != null) {
            cliente.close();
            System.out.println("🔒 Conexión a MongoDB cerrada.");
        }
    }
}

