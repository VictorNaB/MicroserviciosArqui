package Presentacion;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import Modelo.Usuario;
import Modelo.Acceso;
import Modelo.AccesoDTO;
import Modelo.RegistroUsuarioRequest;
import Modelo.UsuarioDTO;

import Persistencia.AccesoDaoPosgree;
import Servicio.AccesoService;
import Servicio.AuthService;
import Servicio.UsuarioService;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;

import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.time.LocalDate;
import java.time.Period;

@WebServlet(name = "UsuarioControl", urlPatterns = {"/UsuarioControl"})
public class UsuarioControl extends HttpServlet {

    private final UsuarioService usuarioService = new UsuarioService();
    private final AuthService authService = new AuthService();
    private final AccesoDaoPosgree accesoDAO = new AccesoDaoPosgree();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        System.out.println("ACCION RECIBIDA = " + accion);

        if ("registrar".equals(accion)) {

            try {
                // ====== 1. Leer JSON del body ======
                BufferedReader br = request.getReader();
                StringBuilder json = new StringBuilder();
                String line;

                while ((line = br.readLine()) != null) {
                    json.append(line);
                }

                Gson gson = new Gson();
                RegistroUsuarioRequest data = gson.fromJson(json.toString(), RegistroUsuarioRequest.class);

                UsuarioDTO usuarioDTO = data.usuario();
                String correo = data.correo();
                String contrasenia = data.contrasenia();
                // ====== 3. Enviar DTO al servicio ======
                UsuarioService usuarioService = new UsuarioService();
                int idGenerado = usuarioService.registrarUsuario(usuarioDTO, correo, contrasenia);

                // ====== 4. Responder al cliente ======
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");

                if (idGenerado == -1) {
                    response.getWriter().write("{\"status\":\"error\",\"msg\":\"No se pudo registrar el usuario\"}");
                } else {
                    response.getWriter().write("{\"status\":\"ok\",\"id\":" + idGenerado + "}");
                }

            } catch (Exception e) {
                e.printStackTrace();
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write("{\"status\":\"error\",\"msg\":\"Error al procesar JSON\"}");
            }

        } else if ("verificarClaveActualizar".equals(accion)) {

            try {
                // ====== 1. Leer JSON del body ======
                BufferedReader br = request.getReader();
                StringBuilder sb = new StringBuilder();
                String line;

                while ((line = br.readLine()) != null) {
                    sb.append(line);
                }
                String json = sb.toString();
                JsonObject obj = JsonParser.parseString(json).getAsJsonObject();

                String correo = obj.get("correo").getAsString();
                String clave = obj.get("clave").getAsString();

                System.out.println("correo :" + correo + " clave : " + clave);

                AccesoService ac = new AccesoService();
                AccesoDTO acceso = ac.obtenerPorCorreo(new AccesoDTO(0, correo, null));

                if (!Seguridad.HashUtil.verificar(clave, acceso.contrasenia())) {
                    response.sendRedirect("verificarClave.jsp?error="
                            + URLEncoder.encode("La contraseña es incorrecta.", StandardCharsets.UTF_8));
                    return;
                }

                response.getWriter().write("{\"status\":\"correcto\",\"msg\":\"si es la clave\"}");

            } catch (Exception e) {
                e.printStackTrace();
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write("{\"status\":\"error\",\"msg\":\"Error al procesar JSON\"}");
            }
        } else if ("actualizar".equals(accion)) {
            try {
                // ====== 1. Leer JSON del body ======
                BufferedReader br = request.getReader();
                StringBuilder sb = new StringBuilder();
                String line;

                while ((line = br.readLine()) != null) {
                    sb.append(line);
                }

                String json = sb.toString(); // AQUÍ está el JSON

                Gson gson = new Gson();
                UsuarioDTO data = gson.fromJson(json, UsuarioDTO.class);

                boolean ok = usuarioService.actualizarUsuario(data);

                if (!ok) {
                    request.setAttribute("error", "No se pudo actualizar (correo en uso).");
                    request.getRequestDispatcher("actualizarDatos.jsp").forward(request, response);
                    return;
                }
                
                response.getWriter().write("Usuario actualizado correctamente");

            } catch (Exception e) {
                e.printStackTrace();
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write("{\"status\":\"error\",\"msg\":\"Error al procesar JSON\"}");
            }

            
        } else if ("cambiarClave".equals(accion)) {
            System.out.println("ACCION RECIBIDA = " + accion);
            try {
                // ========== 1. LEER JSON DEL CLIENTE ==========
                BufferedReader br = request.getReader();
                StringBuilder sb = new StringBuilder();
                String linea;
                while ((linea = br.readLine()) != null) {
                    sb.append(linea);
                }

                String json = sb.toString();
                System.out.println("JSON RECIBIDO cambiarClave = " + json);

                JsonObject obj = JsonParser.parseString(json).getAsJsonObject();

                String correo = obj.get("correo").getAsString();
                String claveActual = obj.get("claveActual").getAsString();
                String nuevaClave = obj.get("nuevaClave").getAsString();

                // ========== 2. OBTENER ACCESO ==========
                Acceso acceso = accesoDAO.obtenerAccesoPorCorreo(correo);
                System.out.println("acceso: " + acceso.getContrasenia() + "correo" + acceso.getCorreo());
                if (acceso == null) {
                    response.setStatus(404);
                    response.getWriter().write("Usuario no encontrado");
                    return;
                }

                // ========== 3. VERIFICAR CONTRASEÑA ACTUAL ==========
                boolean coincide = Seguridad.HashUtil.verificar(claveActual, acceso.getContrasenia());
                if (!coincide) {
                    response.setStatus(400);
                    response.getWriter().write("Clave actual incorrecta");
                    return;
                }

                // ========== 4. ACTUALIZAR CONTRASEÑA ==========
                boolean ok = accesoDAO.actualizarContraseniaPorCorreo(correo, nuevaClave);

                if (!ok) {
                    response.setStatus(500);
                    response.getWriter().write("Error al actualizar contraseña");
                    return;
                }

                // ========== 5. RESPUESTA EXITOSA ==========
                response.setStatus(200);
                response.getWriter().write("Contraseña actualizada correctamente");

            } catch (Exception e) {
                e.printStackTrace();
                response.setStatus(500);
                response.getWriter().write("Error de servidor");
            }
        } else if ("logout".equals(accion)) {

            HttpSession session = request.getSession(false);
            if (session != null) {
                session.invalidate();
            }

            response.sendRedirect("login.jsp");
            return;
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida");
        }
    }
}
