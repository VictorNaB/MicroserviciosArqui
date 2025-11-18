package Presentacion;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import Modelo.Usuario;
import Modelo.Acceso;
import Persistencia.AccesoDaoPosgree;
import Servicio.AuthService;
import Servicio.UsuarioService;

import java.io.IOException;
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

            String tipoUsuario = request.getParameter("tipoUsuario");
            Usuario usuario = new Usuario();

            usuario.setIdTipoDocumento(Integer.parseInt(request.getParameter("idTipoDocumento")));
            usuario.setDocumentoUsuario(request.getParameter("documento"));
            usuario.setNombreUsuario(request.getParameter("nombre"));
            usuario.setApellidosUsuario(request.getParameter("apellidos"));
            usuario.setGeneroUsuario(request.getParameter("genero"));

            String fechaStr = request.getParameter("fechaNacimiento");
            if (fechaStr == null || fechaStr.isEmpty()) {
                request.setAttribute("error", "Debe ingresar la fecha de nacimiento.");
                request.getRequestDispatcher("registro.jsp").forward(request, response);
                return;
            }

            LocalDate fechaNacimiento = LocalDate.parse(fechaStr);
            int edad = Period.between(fechaNacimiento, LocalDate.now()).getYears();
            usuario.setFechaNacimientoUsuario(java.sql.Date.valueOf(fechaNacimiento));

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

            usuario.setIdTipoTelefono(Integer.parseInt(request.getParameter("idTipoTelefono")));
            usuario.setTelefono(request.getParameter("telefono"));

            String correo = request.getParameter("correo");
            if (correo == null || correo.isEmpty()) {
                request.setAttribute("error", "Debe ingresar un correo válido.");
                request.getRequestDispatcher("registro.jsp").forward(request, response);
                return;
            }

            
            if ("donador".equalsIgnoreCase(tipoUsuario)) usuario.setIdRol(4);
            else usuario.setIdRol(3);

            String contrasenia = request.getParameter("clave");
            if (contrasenia == null) contrasenia = request.getParameter("contrasena");

            int id = usuarioService.registrarUsuario(usuario, correo, contrasenia);

            if (id == -1) {
                request.setAttribute("error", "Error al registrar. Correo o documento ya existen.");

                if ("donador".equalsIgnoreCase(tipoUsuario))
                    request.getRequestDispatcher("registroDonador.jsp").forward(request, response);
                else
                    request.getRequestDispatcher("registro.jsp").forward(request, response);

                return;
            }

            response.sendRedirect("registroExitoso.jsp?msg=" +
                    URLEncoder.encode("Registro exitoso. Puedes iniciar sesión.", StandardCharsets.UTF_8));
            return;
        }

        else if ("verificarClaveActualizar".equals(accion)) {

            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("acceso") == null) {
                response.sendRedirect("login.jsp");
                return;
            }

            Acceso acceso = (Acceso) session.getAttribute("acceso");
            String claveIngresada = request.getParameter("clave");

            if (!Seguridad.HashUtil.verificar(claveIngresada, acceso.getContrasenia())) {
                response.sendRedirect("verificarClave.jsp?error=" +
                        URLEncoder.encode("La contraseña es incorrecta.", StandardCharsets.UTF_8));
                return;
            }

            response.sendRedirect("actualizarDatos.jsp");
            return;
        }


        else if ("actualizar".equals(accion)) {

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

            Usuario actualizado = usuarioService.obtenerPorCorreo(nuevoCorreo);
            Acceso nuevoAcceso = (Acceso) accesoDAO.obtenerAccesoPorCorreo(nuevoCorreo);
            session.setAttribute("usuario", actualizado);
            session.setAttribute("acceso", nuevoAcceso);

            response.sendRedirect("actualizarDatos.jsp?msg=" +
                    URLEncoder.encode("Datos actualizados correctamente.", StandardCharsets.UTF_8));
            return;
        }

        else if ("cambiarClave".equals(accion)) {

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
                case 1: panelURL = "panelAdmin.jsp"; break;
                case 2: panelURL = "panelGerente.jsp"; break;
                case 3: panelURL = "panelAdulto.jsp"; break;
                case 4: panelURL = "panelDonador.jsp"; break;
                case 5: panelURL = "panelVerificador.jsp"; break;
                case 6: panelURL = "panelConsultor.jsp"; break;
                default: panelURL = "login.jsp"; break;
            }

            response.sendRedirect(panelURL + "?msg=" +
                    URLEncoder.encode("Contraseña actualizada correctamente.", StandardCharsets.UTF_8));
            return;
        }

     
        else if ("recuperarClave".equals(accion)) {

            String correo = request.getParameter("correo");

            Usuario u = usuarioService.obtenerPorCorreo(correo);
            if (u == null) {
                request.setAttribute("error", "No existe usuario con ese correo.");
                request.getRequestDispatcher("recuperarClave.jsp").forward(request, response);
                return;
            }

            String temp = UUID.randomUUID().toString().substring(0, 8);

            boolean ok = authService.recuperarClave(correo, temp);

            if (!ok) {
                request.setAttribute("error", "No fue posible restablecer la clave.");
                request.getRequestDispatcher("recuperarClave.jsp").forward(request, response);
                return;
            }

            response.sendRedirect("recuperarClave.jsp?msg=" +
                    URLEncoder.encode("Se ha enviado una contraseña temporal a su correo.", StandardCharsets.UTF_8));
            return;
        }

   
        else if ("logout".equals(accion)) {

            HttpSession session = request.getSession(false);
            if (session != null) session.invalidate();

            response.sendRedirect("login.jsp");
            return;
        }

        else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida");
        }
    }
}
