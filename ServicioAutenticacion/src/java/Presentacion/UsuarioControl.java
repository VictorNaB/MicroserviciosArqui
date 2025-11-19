package Presentacion;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import Modelo.Usuario;
import Modelo.Acceso;
import Modelo.RegistroUsuarioRequest;
import Modelo.UsuarioDTO;

import Persistencia.AccesoDaoPosgree;
import Servicio.AuthService;
import Servicio.UsuarioService;
import com.google.gson.Gson;
import java.io.BufferedReader;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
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

            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("acceso") == null) {
                response.sendRedirect("login.jsp");
                return;
            }

            Acceso acceso = (Acceso) session.getAttribute("acceso");
            String claveIngresada = request.getParameter("clave");

            if (!Seguridad.HashUtil.verificar(claveIngresada, acceso.getContrasenia())) {
                response.sendRedirect("verificarClave.jsp?error="
                        + URLEncoder.encode("La contraseña es incorrecta.", StandardCharsets.UTF_8));
                return;
            }

            response.sendRedirect("actualizarDatos.jsp");
            return;
        } else if ("actualizar".equals(accion)) {

            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("usuario") == null) {
                response.sendRedirect("login.jsp");
                return;
            }

            Usuario u = (Usuario) session.getAttribute("usuario");

            u.setDocumentoUsuario(request.getParameter("documento"));
            u.setNombreUsuario(request.getParameter("nombre"));
            u.setApellidosUsuario(request.getParameter("apellidos"));
            u.setTelefono(request.getParameter("telefono"));

            String nuevoCorreo = request.getParameter("correo");

            boolean ok = usuarioService.actualizarUsuario(u, nuevoCorreo);

            if (!ok) {
                request.setAttribute("error", "No se pudo actualizar (correo en uso).");
                request.getRequestDispatcher("actualizarDatos.jsp").forward(request, response);
                return;
            }

            UsuarioDTO actualizado = usuarioService.obtenerPorCorreo(nuevoCorreo);
            Acceso nuevoAcceso = accesoDAO.obtenerAccesoPorCorreo(nuevoCorreo);
            session.setAttribute("usuario", actualizado);
            session.setAttribute("acceso", nuevoAcceso);

            response.sendRedirect("actualizarDatos.jsp?msg="
                    + URLEncoder.encode("Datos actualizados correctamente.", StandardCharsets.UTF_8));
            return;
        } else if ("cambiarClave".equals(accion)) {

            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("acceso") == null) {
                response.sendRedirect("login.jsp");
                return;
            }

            Acceso acceso = (Acceso) session.getAttribute("acceso");
            Usuario usuario = (Usuario) session.getAttribute("usuario");

            String claveActual = request.getParameter("claveActual");
            String nuevaClave = request.getParameter("nuevaClave");

            if (!Seguridad.HashUtil.verificar(claveActual, acceso.getContrasenia())) {
                request.setAttribute("error", "La contraseña actual no coincide.");
                request.getRequestDispatcher("cambiarClave.jsp").forward(request, response);
                return;
            }

            boolean ok = authService.cambiarClave(acceso.getCorreo(), nuevaClave);

            if (!ok) {
                request.setAttribute("error", "Error al actualizar contraseña.");
                request.getRequestDispatcher("cambiarClave.jsp").forward(request, response);
                return;
            }

            session.setAttribute("acceso", accesoDAO.obtenerAccesoPorCorreo(acceso.getCorreo()));

            int rol = usuario.getIdRol();
            String panelURL;

            switch (rol) {
                case 1:
                    panelURL = "panelAdmin.jsp";
                    break;
                case 2:
                    panelURL = "panelGerente.jsp";
                    break;
                case 3:
                    panelURL = "panelAdulto.jsp";
                    break;
                case 4:
                    panelURL = "panelDonador.jsp";
                    break;
                case 5:
                    panelURL = "panelVerificador.jsp";
                    break;
                case 6:
                    panelURL = "panelConsultor.jsp";
                    break;
                default:
                    panelURL = "login.jsp";
                    break;
            }

            response.sendRedirect(panelURL + "?msg="
                    + URLEncoder.encode("Contraseña actualizada correctamente.", StandardCharsets.UTF_8));
            return;
        } else if ("recuperarClave".equals(accion)) {

            try {
                // ---- Leer JSON ----
                BufferedReader reader = request.getReader();
                StringBuilder sb = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }

                String jsonRecibido = sb.toString();

                // Convertir JSON simple a String normal
                Gson gson = new Gson();
                String correo = gson.fromJson(jsonRecibido, String.class);

                UsuarioDTO u = usuarioService.obtenerPorCorreo(correo);
                if (u == null) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Usuario no encontrado");
                    return;
                }

                String temp = UUID.randomUUID().toString().substring(0, 8);

                boolean ok = authService.recuperarClave(correo, temp);

                if (!ok) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Error al actualizar la clave");
                    return;
                }

                String jsonCorreo = "{"
                        + "\"destinatario\":\"" + correo + "\","
                        + "\"asunto\":\"Recuperación de clave\","
                        + "\"mensaje\":\"Su clave temporal es: " + temp + "\""
                        + "}";

                URL url = new URL("http://localhost:9091/NoficacionesServicio/CorreoServlet");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();

                conn.setDoOutput(true);
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

                try (OutputStream os = conn.getOutputStream()) {
                    os.write(jsonCorreo.getBytes(StandardCharsets.UTF_8));
                }
                 // 🔥 Leer código HTTP del microservicio
                int statusCorreo = conn.getResponseCode();
                System.out.println("STATUS CORREO = " + statusCorreo);

// 🔥 Leer respuesta del microservicio (si la tiene)
                BufferedReader br;
                if (statusCorreo >= 200 && statusCorreo < 300) {
                    br = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8));
                } else {
                    br = new BufferedReader(new InputStreamReader(conn.getErrorStream(), StandardCharsets.UTF_8));
                }

                StringBuilder respuestaCorreo = new StringBuilder();
                String linea;

                while ((linea = br.readLine()) != null) {
                    respuestaCorreo.append(linea);
                }

                System.out.println("RESPUESTA CORREO = " + respuestaCorreo.toString());

// Si falla, regreso error al cliente
                if (statusCorreo != 200) {
                    response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                            "Error al enviar correo: " + respuestaCorreo);
                    return;
                }

                // ---- Respuesta correcta ---
                response.setStatus(HttpServletResponse.SC_OK);
                response.setContentType("application/json");
                response.getWriter().write("{\"mensaje\":\"Clave temporal enviada\"}");
                return;

            } catch (Exception ex) {
                ex.printStackTrace();
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error interno");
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
