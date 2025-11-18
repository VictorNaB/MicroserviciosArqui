/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package presentacion;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.Period;
import modelo.AccesoDTO;
import modelo.RegistroUsuarioRequest;
import modelo.UsuarioDTO;

/**
 *
 * @author barro
 */
public class usuarioServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");

        if ("registrar".equals(accion)) {

            try {
                // ========= 1. OBTENER PARÁMETROS =========
                String tipoUsuario = request.getParameter("tipoUsuario");

                int idTipoDocumento = Integer.parseInt(request.getParameter("idTipoDocumento"));
                String documento = request.getParameter("documento");
                String nombre = request.getParameter("nombre");
                String apellidos = request.getParameter("apellidos");
                String genero = request.getParameter("genero");

                String fechaStr = request.getParameter("fechaNacimiento");
                if (fechaStr == null || fechaStr.isEmpty()) {
                    request.setAttribute("error", "Debe ingresar la fecha de nacimiento.");
                    request.getRequestDispatcher("registro.jsp").forward(request, response);
                    return;
                }

                LocalDate fechaNacimiento = LocalDate.parse(fechaStr);
                int edad = Period.between(fechaNacimiento, LocalDate.now()).getYears();

                int idTipoTelefono = Integer.parseInt(request.getParameter("idTipoTelefono"));
                String telefono = request.getParameter("telefono");

                String correo = request.getParameter("correo");
                if (correo == null || correo.isEmpty()) {
                    request.setAttribute("error", "Debe ingresar un correo válido.");
                    request.getRequestDispatcher("registro.jsp").forward(request, response);
                    return;
                }

                String contrasenia = request.getParameter("clave");
                if (contrasenia == null) {
                    contrasenia = request.getParameter("contrasena");
                }

                // ========= 2. VALIDACIONES POR TIPO =========
                if ("adulto".equalsIgnoreCase(tipoUsuario) && edad < 60) {
                    request.setAttribute("error", "Para registrarte como adulto debes tener 60 años o más.");
                    request.getRequestDispatcher("registro.jsp").forward(request, response);
                    return;
                }

                if ("donador".equalsIgnoreCase(tipoUsuario) && edad < 15) {
                    request.setAttribute("error", "Para registrarte como donador debes tener 15 años o más.");
                    request.getRequestDispatcher("registroDonador.jsp").forward(request, response);
                    return;
                }

                int idRol = ("donador".equalsIgnoreCase(tipoUsuario)) ? 4 : 3;

                // ========= 3. CREAR EL DTO USANDO RECORD =========
                UsuarioDTO dto = new UsuarioDTO(
                        0,
                        idTipoDocumento,
                        documento,
                        nombre,
                        apellidos,
                        genero,
                        idRol,
                        java.sql.Date.valueOf(fechaNacimiento),
                        idTipoTelefono,
                        telefono
                );

// Crear payload completo
                RegistroUsuarioRequest payload = new RegistroUsuarioRequest(
                        dto,
                        correo,
                        contrasenia
                );

// ========= 4. CONVERTIR DTO A JSON =========
                Gson gson = new GsonBuilder()
                        .setDateFormat("yyyy-MM-dd")
                        .create();
                String jsonDTO = gson.toJson(payload);

                System.out.println("DEBUG JSON ENVIADO: " + jsonDTO);

// ========= 5. ENVIAR POR POST AL MICRO =========
                URL url = new URL("http://localhost:9092/ServicioAutenticacion/UsuarioControl?accion=registrar");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();

                conn.setDoOutput(true);
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

// Enviar JSON
                try (OutputStream os = conn.getOutputStream()) {
                    os.write(jsonDTO.getBytes(StandardCharsets.UTF_8));
                }

                int status = conn.getResponseCode();
                System.out.println("STATUS MICRO: " + status);

                if (status != 200 && status != 201) {
                    request.setAttribute("error", "Error en micro de usuarios. Código: " + status);
                    request.getRequestDispatcher("registro.jsp").forward(request, response);
                    return;
                }

                // ========= 6. SI TODO SALE BIEN → REDIRIGIR =========
                response.sendRedirect("registroExitoso.jsp?msg="
                        + URLEncoder.encode("Registro exitoso. Puedes iniciar sesión.", StandardCharsets.UTF_8));

            } catch (Exception e) {
                e.printStackTrace();
                throw new ServletException("Error procesando registro", e);
            }
        } else if ("recuperarClave".equals(accion)) {
            String correo = request.getParameter("correo");

            String json = "\"" + correo + "\"";

            URL url = new URL("http://localhost:9092/ServicioAutenticacion/UsuarioControl?accion=recuperarClave");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes(StandardCharsets.UTF_8));
            }

            int status = conn.getResponseCode();
            System.out.println("STATUS = " + status);

            if (status == 200) {
                // RESPUESTA AL NAVEGADOR
                request.setAttribute("msg", "Se envió una clave temporal a su correo.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            } else {
                request.setAttribute("msg", "Error al enviar la clave temporal.");
                request.getRequestDispatcher("recuperarClave.jsp").forward(request, response);
            }
        } else if ("cambiarClave".equals(accion)) {

            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("correo") == null) {
                response.sendRedirect("login.jsp");
                return;
            }

            String correo = (String) session.getAttribute("correo");
            UsuarioDTO usuario = (UsuarioDTO) session.getAttribute("usuario");

            String claveActual = request.getParameter("claveActual");
            String nuevaClave = request.getParameter("nuevaClave");

            // Construimos JSON manualmente
            String json = "{"
                    + "\"correo\":\"" + correo + "\","
                    + "\"claveActual\":\"" + claveActual + "\","
                    + "\"nuevaClave\":\"" + nuevaClave + "\""
                    + "}";

            URL url = new URL("http://localhost:9092/ServicioAutenticacion/UsuarioControl?accion=cambiarClave");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes(StandardCharsets.UTF_8));
            }

            int status = conn.getResponseCode();
            System.out.println("STATUS = " + status);

            if (status == 200) {

                int rol = usuario.idRol();
                String panelURL;

                switch (rol) {
                    case 3:
                        panelURL = request.getContextPath() + "/campaniaServlet?accion=campaniasDeUsuario&idUsuario=" + usuario.codUsuario();
                        break;
                    case 4:
                        panelURL = request.getContextPath() + "/campaniaServlet?accion=listar2";
                        break;
                    default:
                        panelURL = "login.jsp";
                        break;
                }

                response.sendRedirect(panelURL + "?msg="
                        + URLEncoder.encode("Contraseña actualizada correctamente.", StandardCharsets.UTF_8));
                return;

            } else {
                request.setAttribute("error", "Error al actualizar contraseña.");
                request.getRequestDispatcher("cambiarClave.jsp").forward(request, response);
                return;
            }
        } else if ("verificarClaveActualizar".equals(accion)) {
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("correo") == null) {
                response.sendRedirect("login.jsp");
                return;
            }
            String clave = request.getParameter("clave");
            String correo = (String) session.getAttribute("correo");

            String json = "{"
                    + "\"correo\":\"" + correo + "\","
                    + "\"clave\":\"" + clave + "\""
                    + "}";

            URL url = new URL("http://localhost:9092/ServicioAutenticacion/UsuarioControl?accion=verificarClaveActualizar");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes(StandardCharsets.UTF_8));
            }

            int status = conn.getResponseCode();
            System.out.println("STATUS = " + status);

            if (status == 200) {
                // RESPUESTA AL NAVEGADOR
                request.setAttribute("msg", "clave correcta.");
                request.getRequestDispatcher("actualizarDatos.jsp").forward(request, response);
            } else {
                request.setAttribute("msg", "Error.");
                request.getRequestDispatcher("verificarClave.jsp").forward(request, response);
            }

        } else if ("actualizar".equals(accion)) {
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("usuario") == null) {
                response.sendRedirect("login.jsp");
                return;
            }

            String documento = request.getParameter("documento");
            String nombre = request.getParameter("nombre");
            String apellido = request.getParameter("apellidos");
            String telefono = request.getParameter("telefono");

            UsuarioDTO usu = (UsuarioDTO) session.getAttribute("usuario");

            UsuarioDTO dto = new UsuarioDTO(usu.codUsuario(), usu.idTipoDocumento(), documento, nombre, apellido, usu.generoUsuario(), usu.idRol(), usu.fechaNacimientoUsuario(), usu.idTipoTelefono(), telefono);

            System.out.println(
                    "UsuarioDTO creado:\n"
                    + "  codUsuario: " + usu.codUsuario() + "\n"
                    + "  idTipoDocumento: " + usu.idTipoDocumento() + "\n"
                    + "  documento: " + documento + "\n"
                    + "  nombre: " + nombre + "\n"
                    + "  apellido: " + apellido + "\n"
                    + "  generoUsuario: " + usu.generoUsuario() + "\n"
                    + "  idRol: " + usu.idRol() + "\n"
                    + "  fechaNacimientoUsuario: " + usu.fechaNacimientoUsuario() + "\n"
                    + "  idTipoTelefono: " + usu.idTipoTelefono() + "\n"
                    + "  telefono: " + telefono
            );

            Gson gson = new GsonBuilder()
                    .setDateFormat("yyyy-MM-dd")
                    .create();
            String jsonDTO = gson.toJson(dto);

            URL url = new URL("http://localhost:9092/ServicioAutenticacion/UsuarioControl?accion=actualizar");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

            try (OutputStream os = conn.getOutputStream()) {
                os.write(jsonDTO.getBytes(StandardCharsets.UTF_8));
            }

            int status = conn.getResponseCode();
            System.out.println("STATUS = " + status);

            if (status == 200) {
                // RESPUESTA AL NAVEGADOR
                session.setAttribute("usuario", dto);
                request.setAttribute("msg", "datos actualizados correctamente.");
                switch (dto.idRol()) {
                    case 3:
                        response.sendRedirect(
                                request.getContextPath()
                                + "/campaniaServlet?accion=campaniasDeUsuario&idUsuario=" + dto.codUsuario());
                        break;

                    case 4:
                        response.sendRedirect(
                                request.getContextPath()
                                + "/campaniaServlet?accion=listar2");
                        break;

                    default:
                        response.sendRedirect("home.jsp");
                        break;
                }
            } else {
                request.setAttribute("msg", "hubo un error en el micro.");
                request.getRequestDispatcher(".jsp").forward(request, response);
            }

        }

    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet usuarioServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet usuarioServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
