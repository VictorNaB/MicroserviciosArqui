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
        Usuario u = usuarioService.obtenerPorCorreo(correo);

        if (u != null) {
            // Existe → iniciar sesión
            Acceso acc = (Acceso) accesoDAO.obtenerAccesoPorCorreo(correo);

            HttpSession session = request.getSession();
            session.setAttribute("usuario", u);
            session.setAttribute("acceso", acc);

            String msg = URLEncoder.encode("Inicio de sesión con Facebook exitoso", StandardCharsets.UTF_8);
            response.sendRedirect("panelUsuario.jsp?msg=" + msg);
            return;
        }

        Usuario nuevo = new Usuario();


        nuevo.setNombreUsuario(nombre);
        nuevo.setApellidosUsuario("");
        nuevo.setDocumentoUsuario("FB-" + UUID.randomUUID().toString().substring(0, 8));
        nuevo.setIdTipoDocumento(1); // Cédula por defecto (lo puedes cambiar)
        nuevo.setGeneroUsuario("No especificado");
        nuevo.setIdTipoTelefono(1);
        nuevo.setTelefono("0000000000");


        nuevo.setIdRol(3);


        nuevo.setFechaNacimientoUsuario(new Date());

        String claveTemp = UUID.randomUUID().toString().substring(0, 8);

        int idNuevo = usuarioService.registrarUsuario(nuevo, correo, claveTemp);

        if (idNuevo == -1) {
            request.setAttribute("error", "No se pudo crear el usuario con Facebook.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        Usuario creado = usuarioService.obtenerPorCorreo(correo);
        Acceso accCreado = (Acceso) accesoDAO.obtenerAccesoPorCorreo(correo);

        HttpSession session = request.getSession();
        session.setAttribute("usuario", creado);
        session.setAttribute("acceso", accCreado);

        // Redirigir
        String msg = URLEncoder.encode("Registro automático con Facebook exitoso", StandardCharsets.UTF_8);
        response.sendRedirect("panelUsuario.jsp?msg=" + msg);
    }
}
