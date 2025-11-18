/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Presentacion;

import Servicio.NotificacionServicio;
import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/**
 *
 * @author barro
 */
public class CorreoHandler implements HttpHandler {
    
     private static final Gson gson = new Gson();
    private static final  NotificacionServicio servicioCorreo = new NotificacionServicio();

    public CorreoHandler() {
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (!exchange.getRequestMethod().equalsIgnoreCase("POST")) {
            enviarRespuesta(exchange, 405, "{\"error\":\"Método no permitido\"}");
            return;
        }

        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        var data = gson.fromJson(body, CorreoDto.class);

    servicioCorreo.enviarCorreo(data.destinatario(), data.asunto(), data.mensaje());

    enviarRespuesta(exchange, 200, "{\"msg\":\"Correo enviado correctamente\"}");
    }

    private static void enviarRespuesta(HttpExchange exchange, int codigo, String cuerpo) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        byte[] bytes = cuerpo.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(codigo, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
    
}
