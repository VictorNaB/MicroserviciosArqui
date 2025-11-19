/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package presentacion;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import modelo.Campania;
import modelo.CompaniaDTO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Date;
import java.util.List;
import servicio.CampaniaService;

@MultipartConfig
@WebServlet(name = "CampaniaControl", urlPatterns = {"/CampaniaControl"})
public class CampaniaControl extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final CampaniaService campaniaService = new CampaniaService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String accion = req.getParameter("accion");
        if (accion == null) {
            accion = "listar"; // valor por defecto
        }

        switch (accion) {

            case "listar" -> {
                List<CompaniaDTO> lista = campaniaService.listarEntidades();
                System.out.println("DEBUG listarEntidades -> size=" + lista.size());
                req.setAttribute("campanias", lista);
                req.getRequestDispatcher("ListarCampañas.jsp").forward(req, resp);
            }

            case "listar2" -> {
                List<CompaniaDTO> lista = campaniaService.listarEntidades();
                System.out.println("DEBUG listarEntidades -> size=" + lista.size());

                // Convertir lista a JSON
                Gson gson = new GsonBuilder()
                        .setDateFormat("yyyy-MM-dd")
                        .create();
                String json = gson.toJson(lista);

                // Preparar la respuesta
                resp.setContentType("application/json");
                resp.setCharacterEncoding("UTF-8");

                // Enviar JSON al cliente
                resp.getWriter().write(json);

            }

            case "campaniasDeUsuario" -> {

                try {
                    int id = Integer.parseInt(req.getParameter("idUsuario"));

                    // Obtener lista desde la capa de servicio
                    CampaniaService service = new CampaniaService();
                    List<CompaniaDTO> lista = service.Companiasporusuario(id);

                    // Preparar respuesta JSON
                    resp.setContentType("application/json");
                    resp.setCharacterEncoding("UTF-8");

                    Gson gson = new GsonBuilder()
                        .setDateFormat("yyyy-MM-dd")
                        .create();
                    String json = gson.toJson(lista);

                    resp.getWriter().write(json);

                } catch (Exception e) {
                    resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                    resp.getWriter().write("{\"error\":\"No se pudieron listar las campañas\"}");
                }

            }
            case "verPorId" -> {

                int idCampania;

                try {
                    idCampania = Integer.parseInt(req.getParameter("idCampania"));
                } catch (Exception e) {
                    req.setAttribute("error", "ID de campaña inválido");
                    req.getRequestDispatcher("/error.jsp").forward(req, resp);
                    return;
                }

                // Llamar al servicio
                List<CompaniaDTO> lista = campaniaService.CompaniasPorId(idCampania);

                if (lista == null || lista.isEmpty()) {
                    req.setAttribute("error", "No se encontró la campaña solicitada");
                    req.getRequestDispatcher("/NoEncontrado.jsp").forward(req, resp);
                    return;
                }

                // Tomar la campaña (primer registro)
                CompaniaDTO campania = lista.get(0);

                // Pasar campaña al JSP
                req.setAttribute("campania", campania);

                // VISTA a mostrar
                req.getRequestDispatcher("/VerCampania.jsp").forward(req, resp);
            }

            case "buscar" -> {
                String titulo = req.getParameter("titulo");
                List<CompaniaDTO> campanias = campaniaService.buscarCampaniasPorTitulo(titulo);

                req.setAttribute("campanias", campanias);
                if (campanias.isEmpty()) {
                    req.setAttribute("mensaje", "No se encontraron campañas con ese título");
                } else {
                    req.setAttribute("mensaje", "Resultados de búsqueda");
                }

                String vista = req.getParameter("vista");

                if ("buscarSinSesion".equals(vista)) {
                    req.getRequestDispatcher("/ListarCampañasinlogin.jsp").forward(req, resp);
                } else if ("buscarCampaña".equalsIgnoreCase(vista)) {
                    req.getRequestDispatcher("/ListarCampañas.jsp").forward(req, resp);
                }

            }

            default -> {
                req.setAttribute("error", "Acción no válida");
                resp.sendRedirect(req.getContextPath() + "/CampaniaControl?accion=campaniasDeUsuario");
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        System.out.println("ACCION RECIBIDA ---> " + req.getParameter("accion"));

        String accion = req.getParameter("accion");
        if (accion == null) {
            System.out.println("POST SIN ACCION → CANCELANDO");
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta el parámetro 'accion'");
            return;
        }

        try {
            switch (accion) {
                case "registrar" -> {
                    int idUsuario = obtenerIdUsuario(req);
                    String titulo = req.getParameter("titulo");
                    String descripcion = req.getParameter("descripcion");
                    Date fechaPublicacion = new Date();
                    Part archivo = req.getPart("imagen");
                    String nombreArchivo = null;

                    if (archivo != null && archivo.getSize() > 0) {

                        String nombreOriginal = Paths.get(archivo.getSubmittedFileName())
                                .getFileName().toString();

                        // Crear nombre único
                        nombreArchivo = System.currentTimeMillis() + "_" + nombreOriginal;

                        // Ruta para guardar la imagen
                        String pathUploads = getServletContext().getRealPath("") + "uploads/campanias/";

                        File directorio = new File(pathUploads);
                        if (!directorio.exists()) {
                            directorio.mkdirs();
                        }

                        // Guardar archivo físicamente
                        archivo.write(pathUploads + nombreArchivo);
                    }

                    String imagen = (nombreArchivo != null)
                            ? "uploads/campanias/" + nombreArchivo
                            : null;

                    CompaniaDTO dto = new CompaniaDTO(null, idUsuario, fechaPublicacion, titulo, descripcion, 0, imagen);
                    campaniaService.registrarCampania(dto);

                    // Post/Redirect/Get + pasar idUsuario por query
                    resp.sendRedirect(req.getContextPath()
                            + "/CampaniaControl?accion=campaniasDeUsuario&idUsuario=" + idUsuario + "&vista=homeCompanias");
                }

                case "actualizar" -> {
                    int idCampania = Integer.parseInt(req.getParameter("idCampania"));
                    int idUsuario = Integer.parseInt(req.getParameter("idUsuario"));
                    String titulo = req.getParameter("titulo");
                    String descripcion = req.getParameter("descripcion");
                    Date fechaPublicacion = new Date();
                    Part archivo = req.getPart("imagen");
                    String nombreArchivo = null;

                    if (archivo != null && archivo.getSize() > 0) {

                        String nombreOriginal = Paths.get(archivo.getSubmittedFileName())
                                .getFileName().toString();

                        // Crear nombre único
                        nombreArchivo = System.currentTimeMillis() + "_" + nombreOriginal;

                        // Ruta para guardar la imagen
                        String pathUploads = getServletContext().getRealPath("") + "uploads/campanias/";

                        File directorio = new File(pathUploads);
                        if (!directorio.exists()) {
                            directorio.mkdirs();
                        }

                        // Guardar archivo físicamente
                        archivo.write(pathUploads + nombreArchivo);
                    }

                    String imagen = (nombreArchivo != null)
                            ? "uploads/campanias/" + nombreArchivo
                            : null;

                    CompaniaDTO dto = new CompaniaDTO(idCampania, idUsuario, fechaPublicacion, titulo, descripcion, 0, imagen);
                    boolean actualizado = campaniaService.ActualizarCampania(dto);

                    if (actualizado) {
                        req.setAttribute("mensaje", "Campaña actualizada correctamente");
                    } else {
                        req.setAttribute("error", "No se pudo actualizar la campaña (posiblemente ya tiene donaciones)");
                    }

                    resp.sendRedirect(req.getContextPath()
                            + "/CampaniaControl?accion=campaniasDeUsuario&idUsuario=" + idUsuario + "&vista=homeCompanias");

                }

                case "eliminar" -> {
                    int idCampania = Integer.parseInt(req.getParameter("idCampania"));
                    int idUsuario = Integer.parseInt(req.getParameter("idUsuario"));
                    boolean eliminado = campaniaService.eliminarCampania(idCampania);

                    if (eliminado) {
                        req.setAttribute("mensaje", "Campaña eliminada correctamente");
                    } else {
                        req.setAttribute("error", "No se pudo eliminar la campaña (posiblemente tiene donaciones)");
                    }

                    resp.sendRedirect(
                            req.getContextPath()
                            + "/CampaniaControl?accion=listarParaEliminar&idUsuario=" + idUsuario
                    );

                }

                default -> {
                    req.setAttribute("error", "Acción no válida o no especificada");
                    req.getRequestDispatcher("/ListarCampañas.jsp").forward(req, resp);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Error: " + e.getMessage());
            req.getRequestDispatcher("/ListarCampañas.jsp").forward(req, resp);
        }
    }

    private int obtenerIdUsuario(HttpServletRequest request) {
        String idUsuarioParam = request.getParameter("idUsuario");
        if (idUsuarioParam != null && !idUsuarioParam.isEmpty()) {
            try {
                return Integer.parseInt(idUsuarioParam);
            } catch (NumberFormatException e) {
                // Ignorar y continuar con la sesión
            }
        }

        HttpSession session = request.getSession(false);
        if (session != null) {
            Object codUsuario = session.getAttribute("cod_usuario");
            if (codUsuario instanceof Integer) {
                return (Integer) codUsuario;
            }
            if (codUsuario instanceof String) {
                try {
                    return Integer.parseInt((String) codUsuario);
                } catch (NumberFormatException e) {
                    return -1;
                }
            }
        }

        return -1;
    }
}
