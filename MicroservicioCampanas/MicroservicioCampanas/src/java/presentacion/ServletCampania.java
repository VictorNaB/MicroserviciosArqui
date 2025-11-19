/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion;

import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Date;
import modelo.CompaniaDTO;
import com.google.gson.JsonObject;
import com.google.gson.Gson;
import servicio.CampaniaService;

/**
 *
 * @author Vector
 */
/**
 * Servlet para crear campañas usando el token del microservicio de
 * autenticación
 */
public class ServletCampania extends HttpServlet {

    private CampaniaService service;
    private Gson gson;

    public void init() {
        service = new CampaniaService();
        gson = new Gson();
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        try {
            // 1️⃣ Token enviado desde el formulario (o guardado en session)
            String token = (String) req.getSession().getAttribute("token");

            if (token == null) {
                req.setAttribute("error", "No hay sesión activa");
                req.getRequestDispatcher("login.jsp").forward(req, resp);
                return;
            }

            // 2️⃣ Llamar al microservicio de usuarios para obtener idUsuario
            Integer idUsuario = obtenerIdUsuarioDesdeAuth(token);

            if (idUsuario == null) {
                req.setAttribute("error", "No se pudo verificar el usuario");
                req.getRequestDispatcher("error.jsp").forward(req, resp);
                return;
            }

            // 3️⃣ Obtener datos del formulario
            String titulo = req.getParameter("titulo");
            String descripcion = req.getParameter("descripcion");

            // 4️⃣ Crear DTO
            java.sql.Date fechaPublicacion
                    = new java.sql.Date(System.currentTimeMillis());

// Crear DTO basado en tu record
            CompaniaDTO dto = new CompaniaDTO(
                    null, // idCampania (LO GENERA TU BD)
                    idUsuario, // viene del microservicio de login
                    fechaPublicacion,
                    titulo,
                    descripcion,
                    1, // estado (puedes usar 0 o 1 según tu lógica)
                    token // token del otro microservicio
            );

            // 5️⃣ Guardar campaña usando tu servicio
            service.registrarCampania(dto);

            // 6️⃣ Redirigir a una vista
            req.setAttribute("mensaje", "Campaña creada correctamente");
            req.getRequestDispatcher("ExitoCampania.jsp").forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Error procesando la campaña: " + e.getMessage());
            req.getRequestDispatcher("error.jsp").forward(req, resp);
        }
    }

    /**
     * Llama al microservicio de autenticación para validar el token
     * y obtener el id del usuario autenticado.
     */
    private Integer obtenerIdUsuarioDesdeAuth(String token) {
        try {
            // URL DEL OTRO MICROSERVICIO
            URL url = new URL("http://localhost:8081/auth/verificar");

            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            con.setRequestProperty("Authorization", "Bearer " + token);
            con.setConnectTimeout(5000);
            con.setReadTimeout(5000);

            int status = con.getResponseCode();

            if (status != 200) return null;

            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = in.readLine()) != null) response.append(line);
            in.close();

            JsonObject json = gson.fromJson(response.toString(), JsonObject.class);

            return json.get("idUsuario").getAsInt();

        } catch (Exception e) {
            System.out.println("Error comunicando con auth: " + e.getMessage());
            return null;
        }
    }
}

