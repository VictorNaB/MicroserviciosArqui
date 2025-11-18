<%-- 
    Document   : verificarClave
    Created on : 10/11/2025, 10:12:41 p. m.
    Author     : Pc
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="Modelo.Usuario" %>

<%
  Usuario u = (Usuario) session.getAttribute("usuario");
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
  <title>Verificar contraseña</title>
  <style>
    body {
      font-family: Arial;
      background: #f4f6f8;
    }
    .card {
      width: 400px;
      margin: 80px auto;
      background: white;
      padding: 20px;
      border-radius: 8px;
      box-shadow: 0 6px 18px rgba(0,0,0,0.06);
    }
    input {
      display: block;
      width: 100%;
      padding: 10px;
      margin: 8px 0;
      border-radius: 6px;
      border: 1px solid #ddd;
    }
    .btn {
      width: 100%;
      padding: 10px;
      border-radius: 6px;
      background: #2b6ed5;
      color: white;
      border: none;
      cursor: pointer;
    }
    .btn:hover {
      background: #1e58b5;
    }
    .cancel {
      display: inline-block;
      margin-top: 12px;
      text-decoration: none;
      background: #555;
      color: white;
      padding: 8px 15px;
      border-radius: 6px;
    }
    .cancel:hover {
      background: #333;
    }
    .error {
      color: red;
      text-align: center;
    }
  </style>
</head>
<body>
  <div class="card">
    <h3>Verifica tu contraseña</h3>
    <p>Por seguridad, introduce tu contraseña actual para continuar.</p>

    <% String error = request.getParameter("error"); 
       if (error != null) { %>
      <div class="error"><%= error %></div>
    <% } %>

    <form action="UsuarioControl" method="post">
      <input type="hidden" name="accion" value="verificarClaveActualizar">
      <input type="password" name="clave" placeholder="Contraseña actual" required>
      <button type="submit" class="btn">Continuar</button>
    </form>

    <p style="text-align:center;">
      <a class="cancel" href="<%= panelURL %>">Cancelar</a>
    </p>
  </div>
</body>
</html>

