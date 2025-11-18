/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Presentacion;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import Modelo.Usuario;
import Modelo.Acceso;
import Modelo.UsuarioDTO;
import Persistencia.AccesoDaoPosgree;
import Persistencia.UsuarioDAO;
import Servicio.UsuarioService;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.UUID;

@WebServlet(name = "FacebookLoginControl", urlPatterns = {"/FacebookLoginControl"})
public class FacebookLoginControl extends HttpServlet {

    private final UsuarioService usuarioService = new UsuarioService();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final AccesoDaoPosgree accesoDAO = new AccesoDaoPosgree();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String accion = request.getParameter("accion");

        if (!"loginFacebook".equals(accion)) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida");
            return;
        }

        String correo = request.getParameter("correo");
        String nombre = request.getParameter("nombre");

        if (correo == null || correo.trim().isEmpty()) {
            request.setAttribute("error", "Facebook no devolvió un correo válido.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        // 1. ¿El usuario YA existe?
        UsuarioDTO u = usuarioService.obtenerPorCorreo(correo);

        if (u != null) {
            // Existe → iniciar sesión
            Acceso acc = accesoDAO.obtenerAccesoPorCorreo(correo);

            HttpSession session = request.getSession();
            session.setAttribute("usuario", u);
            session.setAttribute("acceso", acc);

            String msg = URLEncoder.encode("Inicio de sesión con Facebook exitoso", StandardCharsets.UTF_8);
            response.sendRedirect("panelUsuario.jsp?msg=" + msg);
            return;
        }

        UsuarioDTO dto = new UsuarioDTO(
                0, // codUsuario (se genera en la BD)
                1, // idTipoDocumento
                "FB-" + UUID.randomUUID().toString().substring(0, 8), // documento autogenerado
                nombre, // nombreUsuario
                "", // apellidosUsuario
                "No especificado", // generoUsuario
                3, // idRol
                new Date(), // fechaNacimientoUsuario
                1, // idTipoTelefono
                "0000000000" // telefono
        );

        String claveTemp = UUID.randomUUID().toString().substring(0, 8);

        int idNuevo = usuarioService.registrarUsuario(dto, correo, claveTemp);

        if (idNuevo == -1) {
            request.setAttribute("error", "No se pudo crear el usuario con Facebook.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        UsuarioDTO creado = usuarioService.obtenerPorCorreo(correo);
        Acceso accCreado = accesoDAO.obtenerAccesoPorCorreo(correo);

        HttpSession session = request.getSession();
        session.setAttribute("usuario", creado);
        session.setAttribute("acceso", accCreado);

        // Redirigir
        String msg = URLEncoder.encode("Registro automático con Facebook exitoso", StandardCharsets.UTF_8);
        response.sendRedirect("panelUsuario.jsp?msg=" + msg);
    }
}
