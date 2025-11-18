package Presentacion;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import Modelo.Usuario;
import Modelo.UsuarioDTO;
import Modelo.Acceso;
import Modelo.AccesoDTO;
import Servicio.AuthService;
import Servicio.AccesoService;
import com.google.gson.Gson;
import java.io.BufferedReader;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "AccesoControl", urlPatterns = {"/AccesoControl"})
public class AccesoControl extends HttpServlet {

    private final AuthService authService = new AuthService();
    private final AccesoService accesoService = new AccesoService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        // ------------------ LOGIN ---------------------
        if ("login".equals(accion)) {

            BufferedReader br = request.getReader();
            StringBuilder sb = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                sb.append(line);
            }

            String json = sb.toString();
            System.out.println("JSON RECIBIDO = " + json);

            // ==================== PARSEAR CON GSON ====================
            Gson gson = new GsonBuilder()
                        .setDateFormat("yyyy-MM-dd")
                        .create();
            JsonObject jsonObj = gson.fromJson(json, JsonObject.class);

            String correo = jsonObj.get("correo").getAsString();
            String clave = jsonObj.get("clave").getAsString();

            // Procesar login
            UsuarioDTO usuario = authService.login(correo, clave);

            if (usuario != null) {
                response.setStatus(200);
                response.setContentType("application/json; charset=UTF-8");

                String jsonResp = gson.toJson(usuario);

                try (PrintWriter out = response.getWriter()) {
                    out.print(jsonResp);
                }

            } else {
                response.setStatus(401);
                response.setContentType("application/json; charset=UTF-8");
                response.getWriter().write("{\"error\":\"Credenciales incorrectas\"}");
            }

        } // ------------------ LOGOUT ---------------------
        else if ("logout".equals(accion)) {
            request.getSession().invalidate();
            response.sendRedirect("login.jsp");
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no soportada");
        }
    }
}
