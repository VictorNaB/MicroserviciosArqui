package presentacion;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Locale;
import modelo.DonacionDTO;

public class donacionServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion.equals("registrar")) {
            String idCampaña = request.getParameter("idCampania");
            System.out.println(idCampaña);
        }
        /*System.out.println("=== DOPOST DONACION SERVLET INICIADO ===");

        String accion = request.getParameter("accion");
        if (accion == null || !accion.equals("registrar")) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción inválida");
            return;
        }

        try {
            System.out.println("idcompania = " + request.getParameter("idcompania"));
            System.out.println("idUsuario = " + request.getParameter("idUsuario"));
            System.out.println("monto = " + request.getParameter("monto"));
            System.out.println("idTipoDonacion = " + request.getParameter("idTipoDonacion"));
            System.out.println("valor = " + request.getParameter("valor"));
            System.out.println("metodoPago = " + request.getParameter("metodoPago"));
            System.out.println("esAnonimo = " + request.getParameter("esAnonimo"));
            // --- capturar parámetros (asegúrate de que el form envíe idUsuario) ---
            Integer idUsuario = Integer.valueOf(request.getParameter("idUsuario"));
            Integer idCampania = Integer.valueOf(request.getParameter("idCampania"));
            Integer idTipoDonacion = Integer.valueOf(request.getParameter("idTipoDonacion"));
            Integer valor = Integer.valueOf(request.getParameter("valor"));

            String metodoPago = request.getParameter("metodoPago");
            if (metodoPago != null && metodoPago.isBlank()) metodoPago = null;

            String descripcion = request.getParameter("descripcion");
            Boolean esAnonimo = request.getParameter("esAnonimo") != null;
            
            


            // --- crear DTO ---
            DonacionDTO dto = new DonacionDTO(
                    null,
                    idUsuario,
                    idCampania,
                    idTipoDonacion,
                    new Date(),
                    descripcion,
                    valor,
                    metodoPago,
                    esAnonimo
            );

            // --- serializar a JSON ---
            Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
            String json = gson.toJson(dto);
            System.out.println("DEBUG JSON ENVIADO: " + json);

            // --- enviar al micro ---
            URL url = new URL("http://localhost:9093/MicroservicioDonaciones/DonacionControl?accion=registrar");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes(StandardCharsets.UTF_8));
                os.flush();
            }

            int status = conn.getResponseCode();
            System.out.println("STATUS MICRO: " + status);

            // leer respuesta (para debug / mostrar mensajes)
            StringBuilder sb = new StringBuilder();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(
                    (status >= 200 && status < 300) ? conn.getInputStream() : conn.getErrorStream(),
                    StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) sb.append(line);
            }
            String respuestaMicro = sb.toString();
            System.out.println("RESPUESTA MICRO: " + respuestaMicro);

            // redirigir según status
            if (status == HttpURLConnection.HTTP_OK || status == HttpURLConnection.HTTP_CREATED) {
                String panelURL = request.getContextPath() + "/campaniaServlet?accion=listar2";
                response.sendRedirect(panelURL + "&msg=" + URLEncoder.encode("Donación registrada correctamente.", StandardCharsets.UTF_8));
            } else {
                String panelURL = request.getContextPath() + "/registrarDonacion.jsp";
                response.sendRedirect(panelURL + "?error=" + URLEncoder.encode("Error al registrar donación: " + respuestaMicro, StandardCharsets.UTF_8));
            }

        
        } catch (Exception e) {
            e.printStackTrace();
            // mostrar mensaje claro en vez de redirect a URL inexistente
            response.sendRedirect(request.getContextPath() + "/campaniaServlet?accion=listar2&msg=" +
                    URLEncoder.encode("Error consumiendo microservicio.", StandardCharsets.UTF_8));
        }
         */
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // mantengo tu lógica GET para "donar" (reconstruir CompaniaDTO y forward)
        String accion = request.getParameter("accion");
        if ("donar".equals(accion)) {
            // ojo: validar params y usar try/catch por seguridad
            modelo.CompaniaDTO compania = new modelo.CompaniaDTO(
                    Integer.valueOf(request.getParameter("idcompania")),
                    Integer.parseInt(request.getParameter("idUsuario")),
                    null,
                    request.getParameter("titulo"),
                    request.getParameter("descripcion"),
                    Integer.parseInt(request.getParameter("monto")),
                    request.getParameter("imagen")
            );

            request.setAttribute("campania", compania);
            request.getRequestDispatcher("registrarDonacion.jsp").forward(request, response);

        } else if ("verDetalleCampana".equals(accion)) {
            // ojo: validar params y usar try/catch por seguridad
            String fechaStr = request.getParameter("fechaPublicacion");

            SimpleDateFormat sdf = new SimpleDateFormat("EEE MMM dd HH:mm:ss z yyyy", Locale.ENGLISH);
            Date fechaPublicacion;
            try {
                fechaPublicacion = sdf.parse(fechaStr);
            
            modelo.CompaniaDTO compania = new modelo.CompaniaDTO(
                    Integer.valueOf(request.getParameter("idcompania")),
                    Integer.parseInt(request.getParameter("idUsuario")),
                    fechaPublicacion,
                    request.getParameter("titulo"),
                    request.getParameter("descripcion"),
                    Integer.parseInt(request.getParameter("monto")),
                    request.getParameter("imagen")
            );

            request.setAttribute("campania", compania);
            request.getRequestDispatcher("VerCampania.jsp").forward(request, response);
            
            } catch (ParseException ex) {
                System.getLogger(donacionServlet.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }

        } else {
            response.sendRedirect(request.getContextPath() + "/campaniaServlet?accion=listar2&msg="
                    + URLEncoder.encode("Error consumiendo microservicio.", StandardCharsets.UTF_8));
        }
    }
}
