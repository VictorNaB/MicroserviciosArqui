<%-- 
    Document   : perfil
    Created on : 10/11/2025, 7:04:50 p. m.
    Author     : Pc
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="Modelo.Usuario, Modelo.Acceso" %>
<%
  Usuario u = (Usuario) session.getAttribute("usuario");
  Acceso a = (Acceso) session.getAttribute("acceso");
  if (u == null) {
      response.sendRedirect("login.jsp");
      return;
  }

  int rol = u.getIdRol();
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
%>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Perfil del Usuario</title>

  <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;600&display=swap" rel="stylesheet">

  <style>
    body {
      font-family: 'Inter', sans-serif;
      background: #eef1f5;
      margin: 0;
      padding: 0;
    }

    .container {
      max-width: 700px;
      margin: 60px auto;
      padding: 0 20px;
    }

    .card {
      background: white;
      border-radius: 12px;
      padding: 35px 40px;
      box-shadow: 0 10px 25px rgba(0,0,0,0.08);
      animation: fadeIn 0.4s ease-in-out;
    }

    @keyframes fadeIn {
      from { opacity: 0; transform: translateY(10px); }
      to { opacity: 1; transform: translateY(0); }
    }

    h2 {
      margin-top: 0;
      text-align: center;
      font-size: 26px;
      color: #2c3e50;
      font-weight: 600;
      margin-bottom: 25px;
    }

    .alert {
      background: #eafaf1;
      padding: 12px 18px;
      border-radius: 6px;
      color: #2b8743;
      font-weight: 600;
      text-align: center;
      margin-bottom: 20px;
      border: 1px solid #b6e8c6;
    }

    .field {
      margin-bottom: 18px;
    }

    .label {
      font-weight: 600;
      color: #4a4a4a;
      margin-bottom: 6px;
      display: block;
      font-size: 14px;
    }

    .value {
      background: #f6f7f9;
      padding: 12px 14px;
      border-radius: 8px;
      border: 1px solid #ddd;
      color: #2c3e50;
      font-size: 15px;
    }

    .btn {
      display: block;
      width: 100%;
      text-align: center;
      background: #2962ff;
      padding: 14px 0;
      border-radius: 8px;
      color: white;
      font-weight: 600;
      text-decoration: none;
      margin-top: 28px;
      font-size: 15px;
      transition: background 0.25s ease;
    }

    .btn:hover {
      background: #1e47c3;
    }

  </style>
</head>
<body>
  <div class="container">
    <div class="card">

      <h2>Perfil del Usuario</h2>

      <% String msg = request.getParameter("msg");
         if (msg != null) { %>
        <div class="alert"><%= msg %></div>
      <% } %>

      <div class="field">
        <span class="label">Tipo de documento:</span>
        <div class="value">
          <%
            int tipoDoc = u.getIdTipoDocumento();
            String tipoDocTexto;
            switch (tipoDoc) {
              case 1: tipoDocTexto = "Cédula"; break;
              case 2: tipoDocTexto = "Pasaporte"; break;
              case 3: tipoDocTexto = "Visa"; break;
              case 4: tipoDocTexto = "Cédula Extranjería"; break;
              case 5: tipoDocTexto = "NIT"; break;
              default: tipoDocTexto = "Desconocido"; break;
            }
          %>
          <%= tipoDocTexto %>
        </div>
      </div>

      <div class="field">
        <span class="label">Número de documento:</span>
        <div class="value"><%= u.getDocumentoUsuario() %></div>
      </div>

      <div class="field">
        <span class="label">Nombre:</span>
        <div class="value"><%= u.getNombreUsuario() %></div>
      </div>

      <div class="field">
        <span class="label">Apellidos:</span>
        <div class="value"><%= u.getApellidosUsuario() %></div>
      </div>

      <div class="field">
        <span class="label">Género:</span>
        <div class="value"><%= u.getGeneroUsuario() %></div>
      </div>

      <div class="field">
        <span class="label">Fecha de nacimiento:</span>
        <div class="value"><%= u.getFechaNacimientoUsuario() != null ? u.getFechaNacimientoUsuario() : "No registrada" %></div>
      </div>

      <div class="field">
        <span class="label">Tipo de teléfono:</span>
        <div class="value">
          <%
            int tipoTel = u.getIdTipoTelefono();
            String tipoTelTexto;
            switch (tipoTel) {
              case 1: tipoTelTexto = "Celular"; break;
              case 2: tipoTelTexto = "Teléfono Fijo"; break;
              case 3: tipoTelTexto = "Oficina"; break;
              case 4: tipoTelTexto = "Residencial"; break;
              case 5: tipoTelTexto = "Fax"; break;
              case 6: tipoTelTexto = "Otro"; break;
              default: tipoTelTexto = "Desconocido"; break;
            }
          %>
          <%= tipoTelTexto %>
        </div>
      </div>

      <div class="field">
        <span class="label">Teléfono:</span>
        <div class="value"><%= u.getTelefono() %></div>
      </div>

      <div class="field">
        <span class="label">Correo:</span>
        <div class="value"><%= a.getCorreo() %></div>
      </div>

      <div class="field">
        <span class="label">Rol:</span>
        <div class="value">
          <%
            String rolTexto;
            switch (rol) {
              case 1: rolTexto = "Administrador"; break;
              case 2: rolTexto = "Gerente"; break;
              case 3: rolTexto = "Adulto Mayor"; break;
              case 4: rolTexto = "Donador"; break;
              case 5: rolTexto = "Verificador"; break;
              case 6: rolTexto = "Consultor"; break;
              default: rolTexto = "Desconocido"; break;
            }
          %>
          <%= rolTexto %>
        </div>
      </div>

      <a class="btn" href="<%= panelURL %>">Volver al panel</a>

    </div>
  </div>
</body>
</html>
