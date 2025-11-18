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
import com.google.gson.JsonObject;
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
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Map;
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
                    String idUsuario = req.getParameter("idUsuario");

                    if (idUsuario == null || idUsuario.trim().isEmpty()) {
                        resp.setStatus(400);
                        resp.getWriter().write("{\"error\":\"idUsuario no enviado\"}");
                        return;
                    }

                    int id = Integer.parseInt(idUsuario.trim());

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
                    e.printStackTrace(); // ← MOSTRARÁ EL ERROR REAL EN CONSOLA
                    resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                    resp.getWriter().write("{\"error\":\"No se pudieron listar las campañas\"}");
                }

            }
                
            case "buscar" -> {
                try {
                    String titulo = req.getParameter("titulo");
                    if (titulo == null) {
                        titulo = "";
                    }

                    // Obtener lista desde el servicio
                    List<CompaniaDTO> resultados = campaniaService.buscarCampaniasPorTitulo(titulo);

                    // Gson con formato ISO (FUNCIONA con el cliente)
                    Gson gson = new GsonBuilder()
                            .setDateFormat("yyyy-MM-dd")
                            .create();

                    // Enviar respuesta JSON
                    resp.setContentType("application/json");
                    resp.getWriter().write(gson.toJson(resultados));

                } catch (Exception e) {
                    resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                    resp.setContentType("application/json");
                    resp.getWriter().write("{\"error\":\"Error al buscar campañas\"}");
                    e.printStackTrace();
                }
            }

            case "verPorId" -> {
                System.out.println("PARAM REAL QUE LLEGA → [" + req.getParameter("idCampania") + "]");

                try {
                    // Leer parámetro y limpiar cualquier carácter que no sea número
                    String paramId = req.getParameter("idCampania");
                    if (paramId != null) {
                        paramId = paramId.replaceAll("[^0-9]", ""); // elimina corchetes, espacios, saltos de línea
                    }
                    System.out.println("ID después de limpiar → " + paramId);


                    if (paramId == null || paramId.isEmpty()) {
                        resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                        resp.setContentType("application/json");
                        resp.getWriter().write("{\"error\":\"ID de campaña inválido\"}");
                        return;
                    }

                    int idCampania;
                    try {
                        idCampania = Integer.parseInt(paramId);
                    } catch (NumberFormatException e) {
                        resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                        resp.setContentType("application/json");
                        resp.getWriter().write("{\"error\":\"ID de campaña inválido\"}");
                        return;
                    }

                    // Obtener campaña por ID
                    List<CompaniaDTO> lista = campaniaService.CompaniasPorId(idCampania);

                    if (lista == null || lista.isEmpty()) {
                        resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                        resp.setContentType("application/json");
                        resp.getWriter().write("{\"error\":\"Campaña no encontrada\"}");
                        return;
                    }

                    CompaniaDTO campania = lista.get(0);

                    Gson gson = new GsonBuilder()
                            .setDateFormat("yyyy-MM-dd") // formato de fecha consistente
                            .create();

                    resp.setContentType("application/json");
                    resp.getWriter().write(gson.toJson(campania));

                } catch (Exception e) {
                    resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                    resp.setContentType("application/json");
                    resp.getWriter().write("{\"error\":\"Error buscando campaña por ID\"}");
                    e.printStackTrace();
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

        req.setCharacterEncoding("UTF-8");
        String accion = req.getParameter("accion");

        if (accion == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta accion");
            return;
        }

        try {

            switch (accion) {

                // ======================================================
                //               REGISTRAR CAMPAÑA
                // ======================================================
                case "registrar" -> {

                    // ---- Leer JSON ----
                    BufferedReader br = req.getReader();
                    StringBuilder json = new StringBuilder();
                    String line;

                    while ((line = br.readLine()) != null) {
                        json.append(line);
                    }

                    Gson gson = new Gson();
                    CompaniaDTO data = gson.fromJson(json.toString(), CompaniaDTO.class);

                    // === Guardar imagen desde base64 ===
                    String rutaImagen = null;

                    if (data.imagenBase64() != null && !data.imagenBase64().isEmpty()) {

                        byte[] bytes = Base64.getDecoder().decode(data.imagenBase64());

                        String nombreArchivo = System.currentTimeMillis() + "_imagen.png";
                        String pathUploads = getServletContext().getRealPath("") + "uploads/campanias/";

                        File dir = new File(pathUploads);
                        if (!dir.exists()) {
                            dir.mkdirs();
                        }

                        Path ruta = Paths.get(pathUploads + nombreArchivo);
                        Files.write(ruta, bytes);

                        rutaImagen = "uploads/campanias/" + nombreArchivo;
                    }

                    // Crear DTO para guardar
                    CompaniaDTO dto = new CompaniaDTO(
                            null,
                            data.idUsuario(),
                            new Date(),
                            data.titulo(),
                            data.descripcion(),
                            0,
                            rutaImagen
                    );

                    campaniaService.registrarCampania(dto);

                    resp.setContentType("application/json");
                    resp.getWriter().write("{\"status\":\"ok\"}");
                }

                // ======================================================
                //               ACTUALIZAR CAMPAÑA
                // ======================================================
                case "actualizar" -> {

                    // ---- Leer JSON ----
                    BufferedReader br = req.getReader();
                    StringBuilder json = new StringBuilder();
                    String line;

                    while ((line = br.readLine()) != null) {
                        json.append(line);
                    }

                    Gson gson = new Gson();
                    CompaniaDTO data = gson.fromJson(json.toString(), CompaniaDTO.class);

                    String rutaImagen = null;

                    if (data.imagenBase64() != null && !data.imagenBase64().isEmpty()) {

                        byte[] bytes = Base64.getDecoder().decode(data.imagenBase64());

                        String nombreArchivo = System.currentTimeMillis() + "_imagen.png";
                        String pathUploads = getServletContext().getRealPath("") + "uploads/campanias/";

                        File dir = new File(pathUploads);
                        if (!dir.exists()) {
                            dir.mkdirs();
                        }

                        Path ruta = Paths.get(pathUploads + nombreArchivo);
                        Files.write(ruta, bytes);

                        rutaImagen = "uploads/campanias/" + nombreArchivo;
                    }

                    CompaniaDTO dto = new CompaniaDTO(
                            data.idcompania(),
                            data.idUsuario(),
                            new Date(),
                            data.titulo(),
                            data.descripcion(),
                            0,
                            rutaImagen
                    );

                    boolean ok = campaniaService.ActualizarCampania(dto);

                    resp.setContentType("application/json");
                    if (!ok) {
                        resp.getWriter().write("{\"status\":\"error\"}");
                    } else {
                        resp.getWriter().write("{\"status\":\"ok\"}");
                    }
                }
                case "eliminar" -> {
                    BufferedReader br = req.getReader();
                    StringBuilder json = new StringBuilder();
                    String line;

                    while ((line = br.readLine()) != null) {
                        json.append(line);
                    }

                    Gson gson = new Gson();
                    CompaniaDTO data = gson.fromJson(json.toString(), CompaniaDTO.class);

                    // CAMPO EXACTO DE TU RECORD
                    int idCampania = data.idcompania();

                    boolean eliminado = campaniaService.eliminarCampania(idCampania);

                    resp.setContentType("application/json");

                    if (!eliminado) {
                        resp.getWriter().write("{\"status\":\"error\"}");
                    } else {
                        resp.getWriter().write("{\"status\":\"ok\"}");
                    }
                }
                


                default ->
                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida");
            }
            
            

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(500, "Error interno: " + e.getMessage());
        }
    }
    
    
    
    
}
