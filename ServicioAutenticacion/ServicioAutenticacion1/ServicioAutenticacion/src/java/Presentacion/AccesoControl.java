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

import java.io.IOException;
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

            String correo = request.getParameter("correo");
            String contrasenia = request.getParameter("contrasena");
            if (contrasenia == null) contrasenia = request.getParameter("clave");

            // Validar autenticación
            Usuario u = authService.login(correo, contrasenia);

            if (u != null) {

                // Obtener acceso mediante DTO
                AccesoDTO dtoCorreo = new AccesoDTO(0, correo, null);
                List<AccesoDTO> accesoDTO = accesoService.obtenerPorCorreo(dtoCorreo);

                HttpSession session = request.getSession();
                session.setAttribute("usuario", u);
                session.setAttribute("acceso", accesoDTO);

                switch (u.getIdRol()) {
                    case 1 -> response.sendRedirect("panelAdmin.jsp");
                    case 2 -> response.sendRedirect("panelGerente.jsp");
                    case 3 -> response.sendRedirect("panelAdulto.jsp");
                    case 4 -> response.sendRedirect("panelDonador.jsp");
                    case 5 -> response.sendRedirect("panelVerificador.jsp");
                    case 6 -> response.sendRedirect("panelConsultor.jsp");
                    default -> response.sendRedirect("panelUsuario.jsp");
                }
                return;

            } else {
                request.setAttribute("error", "Correo o contraseña incorrectos");
                request.getRequestDispatcher("login.jsp").forward(request, response);
                return;
            }
        }

        // ------------------ LOGOUT ---------------------
        else if ("logout".equals(accion)) {
            request.getSession().invalidate();
            response.sendRedirect("login.jsp");
        }

        else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no soportada");
        }
    }
}
