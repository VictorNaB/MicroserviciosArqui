<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.Campania"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Publicar Campaña</title>
<style>
  :root{
    --page-bg: #fbf5fb;       /* fondo general (pastel) */
    --card-bg: #fff;          /* fondo del formulario */
    --accent: #7c5cff;
    --muted: #8b8496;
    --border: #efe7f5;
    --text: #222;
  }

  *{box-sizing:border-box;margin:0;padding:0;font-family:Inter,system-ui,-apple-system,'Segoe UI',Roboto,Arial;}

  body{
    background:var(--page-bg);
    min-height:100vh;
    color:var(--text);
  }

  /* HEADER (barra superior) */
  .topbar{
    width:100%;
    background:rgba(255,255,255,0.9);
    border-bottom:1px solid rgba(0,0,0,0.06);
    display:flex;
    align-items:center;
    justify-content:space-between;
    padding:14px 28px;
    position:sticky;
    top:0;
    z-index:20;
  }
  .brand{display:flex;align-items:center;gap:10px;font-weight:700;color:#222;}
  .navlinks a{color:#222;text-decoration:none;margin-left:18px;font-weight:500;font-size:14px;}

  /* Contenedor principal: centra la tarjeta en pantalla */
  .page-wrap{
    display:flex;
    justify-content:center;
    padding:36px 20px 80px;
  }

  /* Card del formulario */
  .card{
    width:100%;
    max-width:720px;         /* ancho deseado como en la imagen */
    background:var(--card-bg);
    border-radius:14px;
    box-shadow:0 6px 30px rgba(15,15,20,0.06);
    border:1px solid var(--border);
    padding:34px;
  }

  h2{font-size:22px;margin-bottom:18px;}

  label{display:block;margin-bottom:8px;color:var(--muted);font-weight:600;font-size:13px;}
  input[type="text"], textarea, input[type="date"]{
    width:100%;
    padding:10px 12px;
    border-radius:8px;
    border:1px solid #efe9f6;
    background:transparent;
    font-size:14px;
    margin-bottom:16px;
  }
  textarea{height:110px;resize:none;}

  /* Caja para subir imagen */
  .upload-box{
    width:100%;
    border:2px dashed rgba(124,92,255,0.35);
    border-radius:10px;
    padding:26px;
    text-align:center;
    color:var(--muted);
    margin-bottom:18px;
    background:linear-gradient(180deg, rgba(124,92,255,0.02), transparent);
  }
  .upload-box p{margin:6px 0;font-weight:600;}

  /* Fecha en dos columnas: inicio y fin */
  .row-dates{
    display:flex;
    gap:16px;
    margin-top:6px;
    margin-bottom:18px;
  }
  .row-dates .col{flex:1;}

  /* Botón centrado */
  .actions{display:flex;justify-content:center;margin-top:8px;}
  .btn{
    background:linear-gradient(90deg,var(--accent), #3ad7a6);
    color:white;
    padding:12px 26px;
    border-radius:10px;
    border:none;
    font-weight:700;
    cursor:pointer;
  }

  /* Mensajes */
  .alert{width:100%;padding:12px;border-radius:8px;margin-bottom:14px;font-weight:700;text-align:center;}
  .success{background:rgba(58,215,166,0.08);color:#168a63;border:1px solid rgba(58,215,166,0.15);}
  .error{background:rgba(255,82,82,0.06);color:#a22;border:1px solid rgba(255,82,82,0.12);}

  /* Responsive */
  @media (max-width:640px){
    .card{padding:20px; margin:0 10px;}
    .row-dates{flex-direction:column;}
  }
</style>
</head>
<body>

  <!-- BARRA SUPERIOR (como en la imagen) -->
  <div class="topbar">
    <div class="brand">
      <span style="font-size:18px;">🕊️</span>
      <span>Sueños Compartidos</span>
    </div>
    <div class="navlinks">
      <a href="menu.jsp">Inicio</a>
      <a href="#">Explorar</a>
    </div>
  </div>

  <div class="page-wrap">
    <div class="card">

      <%
        String mensaje = (String) request.getAttribute("mensaje");
        String error = (String) request.getAttribute("error");
        Campania campaniaRegistrada = (Campania) request.getAttribute("campaniaRegistrada");
        String tituloIngresado = request.getParameter("titulo");
        String descripcionIngresada = request.getParameter("descripcion");
        if (tituloIngresado == null) tituloIngresado = "";
        if (descripcionIngresada == null) descripcionIngresada = "";
        if (campaniaRegistrada != null) {
            tituloIngresado = "";
            descripcionIngresada = "";
        }
      %>

      <% if (mensaje != null) { %>
        <div class="alert success"><%= mensaje %></div>
      <% } else if (error != null) { %>
        <div class="alert error"><%= error %></div>
      <% } %>

      <h2>Publicar Campaña</h2>

      <form action="CampaniaControl" method="POST" enctype="multipart/form-data">
        <label for="titulo">Título de la campaña</label>
        <input type="text" name="titulo" id="titulo" value="<%= tituloIngresado %>" required>

        <label for="descripcion">Descripción</label>
        <textarea name="descripcion" id="descripcion" required><%= descripcionIngresada %></textarea>

        <div class="upload-box">
          <p>Subir Imágenes</p>
          <p><small>Arrastra y suelta o haz clic para subir</small></p>
          <input type="file" name="imagen" accept="image/*" style="margin-top:10px;">
        </div>

        <div class="row-dates">
          <div class="col">
            <label for="fechaInicio">Fecha de Inicio</label>
            <input type="date" id="fechaInicio" name="fechaInicio">
          </div>
          <div class="col">
            <label for="fechaFin">Fecha de Finalización</label>
            <input type="date" id="fechaFin" name="fechaFin">
          </div>
        </div>

        <!-- campos ocultos -->
        <input type="hidden" name="idUsuario" value="<%= session.getAttribute("cod_usuario") %>">
        <input type="hidden" name="accion" value="registrar">

        <div class="actions">
          <button type="submit" class="btn">Publicar Campaña</button>
        </div>
      </form>

    </div>
  </div>

</body>
</html>
