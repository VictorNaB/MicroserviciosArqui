/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package presentacion;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import modelo.CompaniaDTO;

/**
 *
 * @author barro
 */


@MultipartConfig
public class campaniaServlet extends HttpServlet {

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
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Recibir parámetro "accion" desde el JSP
        String accion = request.getParameter("accion");

        if (accion == null) {
            accion = "";
        }

        switch (accion) {
            case "listar" -> {
                try {
                    // URL del microservicio de campañas
                    String endpoint = "http://localhost:9091/MicroservicioCampanas/CampaniaControl?accion=listar2";
                    URL url = new URL(endpoint);

                    // Abrir conexión
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");
                    conn.setRequestProperty("Accept", "application/json");
                    conn.setConnectTimeout(5000);
                    conn.setReadTimeout(5000);

                    System.out.println("DEBUG Cliente -> Petición enviada a: " + endpoint);
                    System.out.println("DEBUG Cliente -> HTTP Code: " + conn.getResponseCode());

                    // Leer respuesta
                    BufferedReader br = new BufferedReader(
                            new InputStreamReader(conn.getInputStream(), "UTF-8")
                    );

                    StringBuilder respuesta = new StringBuilder();
                    String linea;

                    while ((linea = br.readLine()) != null) {
                        respuesta.append(linea);
                    }

                    br.close();
                    conn.disconnect();

                    System.out.println("DEBUG Cliente -> JSON recibido: " + respuesta);

                    // Convertir JSON a lista de DTOs
                    Gson gson = new Gson();

                    java.lang.reflect.Type tipoLista
                            = new com.google.gson.reflect.TypeToken<List<CompaniaDTO>>() {
                            }.getType();

                    List<CompaniaDTO> listaCampanias
                            = gson.fromJson(respuesta.toString(), tipoLista);

                    System.out.println("DEBUG Cliente -> Campañas parseadas: " + listaCampanias.size());

                    // Pasar la lista al JSP
                    request.setAttribute("campanias", listaCampanias);

                    // Redirigir al JSP
                    request.getRequestDispatcher("ListarCampañasinlogin.jsp")
                            .forward(request, response);

                } catch (Exception e) {
                    System.out.println("ERROR Cliente -> Error consumiendo microservicio");
                    e.printStackTrace();
                    
                    
                    throw new ServletException("Error al consumir microservicio de campañas", e);
                }
            }

            case "listar2" -> {
                try {
                    // URL del microservicio de campañas
                    String endpoint = "http://localhost:9091/MicroservicioCampanas/CampaniaControl?accion=listar2";
                    URL url = new URL(endpoint);

                    // Abrir conexión
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");
                    conn.setRequestProperty("Accept", "application/json");
                    conn.setConnectTimeout(5000);
                    conn.setReadTimeout(5000);

                    System.out.println("DEBUG Cliente -> Petición enviada a: " + endpoint);
                    System.out.println("DEBUG Cliente -> HTTP Code: " + conn.getResponseCode());

                    // Leer respuesta
                    BufferedReader br = new BufferedReader(
                            new InputStreamReader(conn.getInputStream(), "UTF-8")
                    );

                    StringBuilder respuesta = new StringBuilder();
                    String linea;

                    while ((linea = br.readLine()) != null) {
                        respuesta.append(linea);
                    }

                    br.close();
                    conn.disconnect();

                    System.out.println("DEBUG Cliente -> JSON recibido: " + respuesta);

                    // Convertir JSON a lista de DTOs
                    Gson gson = new Gson();

                    java.lang.reflect.Type tipoLista
                            = new com.google.gson.reflect.TypeToken<List<CompaniaDTO>>() {
                            }.getType();

                    List<CompaniaDTO> listaCampanias
                            = gson.fromJson(respuesta.toString(), tipoLista);

                    System.out.println("DEBUG Cliente -> Campañas parseadas: " + listaCampanias.size());

                    // Pasar la lista al JSP
                    request.setAttribute("campanias", listaCampanias);

                    // Redirigir al JSP
                    request.getRequestDispatcher("ListarCampañas.jsp")
                            .forward(request, response);

                } catch (Exception e) {
                    System.out.println("ERROR Cliente -> Error consumiendo microservicio");
                    e.printStackTrace();
                    throw new ServletException("Error al consumir microservicio de campañas", e);
                }
            }

            case "campaniasDeUsuario" -> {
                try {

                    String idUsuarioOriginal = request.getParameter("idUsuario");
                    System.out.println("ORIGINAL DEL JSP → [" + idUsuarioOriginal + "]");
                    String idUsuario = idUsuarioOriginal;

                    if (idUsuario != null) {
                        idUsuario = idUsuario.trim().replaceAll("[^0-9]", "");
                    }
                    System.out.println("LIMPIO → [" + idUsuario + "]");
                    // VALIDACIÓN CRÍTICA
                    if (idUsuario == null || idUsuario.isEmpty()) {
                        throw new ServletException("ID de usuario inválido: " + idUsuario);
                    }

                    String endpoint
                            = "http://localhost:9091/MicroservicioCampanas/CampaniaControl"
                            + "?accion=campaniasDeUsuario&idUsuario=" + idUsuario;
                    System.out.println("ENDPOINT FINAL → " + endpoint);
                    URL url = new URL(endpoint);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");
                    conn.setRequestProperty("Accept", "application/json");
                    conn.setConnectTimeout(5000);
                    conn.setReadTimeout(5000);

                    BufferedReader br = new BufferedReader(
                            new InputStreamReader(conn.getInputStream(), "UTF-8")
                    );

                    StringBuilder respuesta = new StringBuilder();
                    String linea;

                    while ((linea = br.readLine()) != null) {
                        respuesta.append(linea);
                    }

                    br.close();
                    conn.disconnect();

                    System.out.println("JSON recibido: " + respuesta);

                    // Convertir JSON en Lista de DTOs
                    Gson gson = new Gson();
                    java.lang.reflect.Type tipoLista = new TypeToken<List<CompaniaDTO>>() {
                    }.getType();

                    List<CompaniaDTO> listaCampaniasUsuario
                            = gson.fromJson(respuesta.toString(), tipoLista);

                    request.setAttribute("campanias", listaCampaniasUsuario);

                    request.getRequestDispatcher("Companias.jsp")
                            .forward(request, response);

                } catch (Exception ex) {
                    throw new ServletException("Error consumiendo microservicio de campañas", ex);
                }
            }
                
            case "campaniasDeUsuario2" -> {
                try {

                    String idUsuarioOriginal = request.getParameter("idUsuario");
                    System.out.println("ORIGINAL DEL JSP → [" + idUsuarioOriginal + "]");
                    String idUsuario = idUsuarioOriginal;

                    if (idUsuario != null) {
                        idUsuario = idUsuario.trim().replaceAll("[^0-9]", "");
                    }
                    System.out.println("LIMPIO → [" + idUsuario + "]");
                    // VALIDACIÓN CRÍTICA
                    if (idUsuario == null || idUsuario.isEmpty()) {
                        throw new ServletException("ID de usuario inválido: " + idUsuario);
                    }

                    String endpoint
                            = "http://localhost:9091/MicroservicioCampanas/CampaniaControl"
                            + "?accion=campaniasDeUsuario"
                            + "&idUsuario=" + idUsuario;

                    System.out.println("ENDPOINT FINAL → " + endpoint);
                    URL url = new URL(endpoint);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");
                    conn.setRequestProperty("Accept", "application/json");
                    conn.setConnectTimeout(5000);
                    conn.setReadTimeout(5000);

                    BufferedReader br = new BufferedReader(
                            new InputStreamReader(conn.getInputStream(), "UTF-8")
                    );

                    StringBuilder respuesta = new StringBuilder();
                    String linea;

                    while ((linea = br.readLine()) != null) {
                        respuesta.append(linea);
                    }

                    br.close();
                    conn.disconnect();

                    System.out.println("JSON recibido: " + respuesta);

                    // Convertir JSON en Lista de DTOs
                    Gson gson = new Gson();
                    java.lang.reflect.Type tipoLista = new TypeToken<List<CompaniaDTO>>() {
                    }.getType();

                    List<CompaniaDTO> listaCampaniasUsuario
                            = gson.fromJson(respuesta.toString(), tipoLista);

                    request.setAttribute("campanias", listaCampaniasUsuario);

                    request.getRequestDispatcher("HomeCompanias.jsp")
                            .forward(request, response);

                } catch (Exception ex) {
                    throw new ServletException("Error consumiendo microservicio de campañas", ex);
                }
            }
            case "Eliminar" -> {
                try {

                    String idUsuarioOriginal = request.getParameter("idUsuario");
                    System.out.println("ORIGINAL DEL JSP → [" + idUsuarioOriginal + "]");
                    String idUsuario = idUsuarioOriginal;

                    if (idUsuario != null) {
                        idUsuario = idUsuario.trim().replaceAll("[^0-9]", "");
                    }
                    System.out.println("LIMPIO → [" + idUsuario + "]");
                    // VALIDACIÓN CRÍTICA
                    if (idUsuario == null || idUsuario.isEmpty()) {
                        throw new ServletException("ID de usuario inválido: " + idUsuario);
                    }

                    String endpoint
                            = "http://localhost:9091/MicroservicioCampanas/CampaniaControl"
                            + "?accion=campaniasDeUsuario"
                            + "&idUsuario=" + idUsuario;

                    System.out.println("ENDPOINT FINAL → " + endpoint);
                    URL url = new URL(endpoint);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");
                    conn.setRequestProperty("Accept", "application/json");
                    conn.setConnectTimeout(5000);
                    conn.setReadTimeout(5000);

                    BufferedReader br = new BufferedReader(
                            new InputStreamReader(conn.getInputStream(), "UTF-8")
                    );

                    StringBuilder respuesta = new StringBuilder();
                    String linea;

                    while ((linea = br.readLine()) != null) {
                        respuesta.append(linea);
                    }

                    br.close();
                    conn.disconnect();

                    System.out.println("JSON recibido: " + respuesta);

                    // Convertir JSON en Lista de DTOs
                    Gson gson = new Gson();
                    java.lang.reflect.Type tipoLista = new TypeToken<List<CompaniaDTO>>() {
                    }.getType();

                    List<CompaniaDTO> listaCampaniasUsuario
                            = gson.fromJson(respuesta.toString(), tipoLista);

                    request.setAttribute("campanias", listaCampaniasUsuario);

                    request.getRequestDispatcher("EliminarCampanias.jsp")
                            .forward(request, response);

                } catch (Exception ex) {
                    throw new ServletException("Error consumiendo microservicio de campañas", ex);
                }
            }
            case "buscar" -> {
                try {
                    // Leer parámetro del GET
                    String titulo = request.getParameter("titulo");
                    if (titulo == null) {
                        titulo = "";
                    }

                    // Construir endpoint para el microservicio
                    String endpoint = "http://localhost:9091/MicroservicioCampanas/CampaniaControl"
                            + "?accion=buscar"
                            + "&titulo=" + URLEncoder.encode(titulo, StandardCharsets.UTF_8);

                    URL url = new URL(endpoint);
                    HttpURLConnection con = (HttpURLConnection) url.openConnection();
                    con.setRequestMethod("GET");
                    con.setRequestProperty("Accept", "application/json");

                    // Leer respuesta JSON
                    BufferedReader brResp = new BufferedReader(
                            new InputStreamReader(con.getInputStream(), "UTF-8")
                    );

                    StringBuilder respuesta = new StringBuilder();
                    String line;
                    while ((line = brResp.readLine()) != null) {
                        respuesta.append(line);
                    }
                    brResp.close();
                    con.disconnect();

                    // Gson sin formato de fecha forzado (evita errores 500)
                    Gson gson = new Gson();

                    java.lang.reflect.Type tipoLista
                            = new com.google.gson.reflect.TypeToken<List<CompaniaDTO>>() {
                            }.getType();

                    List<CompaniaDTO> listaCampanias
                            = gson.fromJson(respuesta.toString(), tipoLista);

                    // Asegurar que nunca sea null
                    if (listaCampanias == null) {
                        listaCampanias = new ArrayList<>();
                    }

                    // Pasar al JSP
                    request.setAttribute("campanias", listaCampanias);

                    if (listaCampanias.isEmpty()) {
                        request.setAttribute("mensaje", "No se encontraron campañas con ese título");
                    } else {
                        request.setAttribute("mensaje", "Resultados de búsqueda");
                    }

                    // Forward a JSP
                    request.getRequestDispatcher("/ListarCampañas.jsp")
                            .forward(request, response);

                } catch (Exception e) {
                    e.printStackTrace();
                    response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                            "Error buscando campañas");
                }
            }

            // ...existing code...
case "verPorId" -> {
    try {
        int idCampania = Integer.parseInt(request.getParameter("idCampania"));

        // Construir endpoint del microservicio
        String endpoint = "http://localhost:9091/MicroservicioCampanas/CampaniaControl"
                + "?accion=verPorId&idCampania=" + idCampania;

        System.out.println("DEBUG Cliente -> ENDPOINT verPorId: " + endpoint);

        URL url = new URL(endpoint);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        con.setRequestProperty("Accept", "application/json");
        con.setConnectTimeout(5000);
        con.setReadTimeout(5000);

        int status = con.getResponseCode();
        System.out.println("DEBUG Cliente -> verPorId HTTP code: " + status);

        BufferedReader br;
        if (status == 200) {
            br = new BufferedReader(new InputStreamReader(con.getInputStream(), "UTF-8"));
        } else {
            // leer error stream si existe para depurar
            if (con.getErrorStream() != null) {
                br = new BufferedReader(new InputStreamReader(con.getErrorStream(), "UTF-8"));
            } else {
                br = new BufferedReader(new InputStreamReader(con.getInputStream(), "UTF-8"));
            }
        }

        StringBuilder jsonBuilder = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            jsonBuilder.append(line);
        }
        br.close();
        con.disconnect();

        if (status != 200) {
            System.out.println("DEBUG Cliente -> verPorId body: " + jsonBuilder.toString());
            response.sendError(status, "Microservicio respondió " + status);
            return;
        }

        // Gson compatible con yyyy-MM-dd
        Gson gson = new GsonBuilder()
                .setDateFormat("yyyy-MM-dd")
                .create();

        // Convertir JSON a DTO
        CompaniaDTO campania = gson.fromJson(jsonBuilder.toString(), CompaniaDTO.class);

        // Pasarlo al JSP
        request.setAttribute("campania", campania);
        request.getRequestDispatcher("/VerCampania.jsp").forward(request, response);

    } catch (Exception e) {
        e.printStackTrace();
        response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Error obteniendo la campaña por ID");
    }
}
// ...existing code...

            default -> // Si no coincide con ninguna
                System.out.println("Acción no reconocida o vacía");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String accion = req.getParameter("accion");

        if (accion == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta acción");
            return;
        }

        try {

            switch (accion) {

                // ======================================================
                //               REGISTRAR CAMPAÑA
                // ======================================================
                case "registrar" -> {

                    int idUsuario = obtenerIdUsuario(req);
                    String titulo = req.getParameter("titulo");
                    String descripcion = req.getParameter("descripcion");

                    Part archivo = req.getPart("imagen");
                    String imagenBase64 = null;

                    if (archivo != null && archivo.getSize() > 0) {
                        byte[] bytes = archivo.getInputStream().readAllBytes();
                        imagenBase64 = Base64.getEncoder().encodeToString(bytes);
                    }

                    Gson gson = new Gson();

                    // Se envía el mismo DTO que usa el microservicio
                    CompaniaDTO dto = new CompaniaDTO(
                            null,
                            idUsuario,
                            null, // fecha la pone el microservicio
                            titulo,
                            descripcion,
                            0,
                            imagenBase64
                    );

                    String json = gson.toJson(dto);

                    // ---- Consumir microservicio ----
                    URL url = new URL("http://localhost:9091/MicroservicioCampanas/CampaniaControl?accion=registrar");
                    HttpURLConnection con = (HttpURLConnection) url.openConnection();
                    con.setRequestMethod("POST");
                    con.setRequestProperty("Content-Type", "application/json");
                    con.setDoOutput(true);

                    try (OutputStream os = con.getOutputStream()) {
                        os.write(json.getBytes(StandardCharsets.UTF_8));
                    }

                    int code = con.getResponseCode();

                    if (code == 200) {
                        resp.sendRedirect(req.getContextPath()
                                + "/campaniaServlet?accion=campaniasDeUsuario&idUsuario=" + idUsuario);
                        
                    } else {
                        req.setAttribute("error", "Error comunicando con el microservicio (registrar).");
                        req.getRequestDispatcher("Error.jsp").forward(req, resp);
                    }
                }

                // ======================================================
                //               ACTUALIZAR CAMPAÑA
                // ======================================================
                case "actualizar" -> {

                    int idCampania = Integer.parseInt(req.getParameter("idCampania"));
                    int idUsuario = Integer.parseInt(req.getParameter("idUsuario"));
                    String titulo = req.getParameter("titulo");
                    String descripcion = req.getParameter("descripcion");

                    Part archivo = req.getPart("imagen");
                    String imagenBase64 = null;

                    if (archivo != null && archivo.getSize() > 0) {
                        byte[] bytes = archivo.getInputStream().readAllBytes();
                        imagenBase64 = Base64.getEncoder().encodeToString(bytes);
                    }

                    Gson gson = new Gson();

                    CompaniaDTO dto = new CompaniaDTO(
                            idCampania,
                            idUsuario,
                            null, // fecha la asigna el microservicio
                            titulo,
                            descripcion,
                            0,
                            imagenBase64
                    );

                    String json = gson.toJson(dto);

                    URL url = new URL("http://localhost:9091/MicroservicioCampanas/CampaniaControl?accion=actualizar");
                    HttpURLConnection con = (HttpURLConnection) url.openConnection();
                    con.setRequestMethod("POST");
                    con.setRequestProperty("Content-Type", "application/json");
                    con.setDoOutput(true);

                    try (OutputStream os = con.getOutputStream()) {
                        os.write(json.getBytes(StandardCharsets.UTF_8));
                    }

                    int code = con.getResponseCode();

                    if (code == 200) {
                        resp.sendRedirect(req.getContextPath()
                                + "/campaniaServlet?accion=campaniasDeUsuario&idUsuario=" + idUsuario);
                    } else {
                        req.setAttribute("error", "Error comunicando con el microservicio (actualizar).");
                        req.getRequestDispatcher("Error.jsp").forward(req, resp);
                    }
                }

                // ======================================================
                //               ELIMINAR CAMPAÑA
                // ======================================================
                case "eliminar" -> {

                    int idCampania = Integer.parseInt(req.getParameter("idCampania"));
                    int idUsuario = Integer.parseInt(req.getParameter("idUsuario"));

                    // Solo enviamos el ID necesario
                    String json = "{\"idcompania\":" + idCampania + "}";

                    URL url = new URL("http://localhost:9091/MicroservicioCampanas/CampaniaControl?accion=eliminar");
                    HttpURLConnection con = (HttpURLConnection) url.openConnection();
                    con.setRequestMethod("POST");
                    con.setRequestProperty("Content-Type", "application/json");
                    con.setDoOutput(true);

                    try (OutputStream os = con.getOutputStream()) {
                        os.write(json.getBytes(StandardCharsets.UTF_8));
                    }

                    int code = con.getResponseCode();

                    if (code == 200) {
                        resp.sendRedirect(
                                req.getContextPath()
                                + "/campaniaServlet?accion=Eliminar&idUsuario=" + idUsuario
                        );
                    } else {
                        req.setAttribute("error", "Error comunicando con el microservicio (eliminar).");
                        req.getRequestDispatcher("Error.jsp").forward(req, resp);
                    }
                }

                // ======================================================
                //               ACCIÓN INVALIDA
                // ======================================================
                default -> {
                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Error interno del cliente: " + e.getMessage());
            req.getRequestDispatcher("Error.jsp").forward(req, resp);
        }
    }

    private int obtenerIdUsuario(HttpServletRequest request) {

        HttpSession session = request.getSession(); // <-- usar getSession()

        if (session != null) {
            Object codUsuario = session.getAttribute("cod_usuario"); // <-- coincide con lo que guardas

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

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet campaniaServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet campaniaServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    
}
