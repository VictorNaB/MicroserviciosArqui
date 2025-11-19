package Presentacion;

import Servicio.NotificacionServicio;
import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

//@WebServlet(name = "CorreoServlet", urlPatterns = {"/Correo"})
public class CorreoServlet extends HttpServlet {

    private static final Gson gson = new Gson();
    private static final NotificacionServicio servicioCorreo = new NotificacionServicio();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Leer cuerpo JSON de la petición
        String body = leerBody(request);

        // Convertir JSON a DTO
        CorreoDto data = gson.fromJson(body, CorreoDto.class);

        // Llamar el servicio que envía el correo
        servicioCorreo.enviarCorreo(data.destinatario(), data.asunto(), data.mensaje());

        // Enviar respuesta JSON
        enviarRespuesta(response, 200, "{\"msg\":\"Correo enviado correctamente\"}");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        enviarRespuesta(response, 405, "{\"error\":\"Método no permitido\"}");
    }

    private String leerBody(HttpServletRequest request) throws IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader reader = request.getReader();

        String linea;
        while ((linea = reader.readLine()) != null) {
            sb.append(linea);
        }
        return sb.toString();
    }

    private void enviarRespuesta(HttpServletResponse response, int codigo, String cuerpo) throws IOException {
        response.setContentType("application/json; charset=UTF-8");
        response.setStatus(codigo);
        response.getOutputStream().write(cuerpo.getBytes(StandardCharsets.UTF_8));
    }
}
