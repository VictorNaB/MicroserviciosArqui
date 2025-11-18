<%-- 
    Document   : cambiarCalve
    Created on : 10/11/2025, 6:40:58 p. m.
    Author     : Pc
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="Modelo.Usuario" %>

<%
    Usuario usuario = (Usuario) session.getAttribute("usuario");
    if (usuario == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    // Determinar panel según rol
    int rol = usuario.getIdRol();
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
  <title>Cambiar contraseña</title>
  <style>
    body{
        font-family:Arial;
        background:#f4f6f8;
    }
    .card{
        width:420px;
        margin:40px auto;
        background:white;
        padding:20px;
        border-radius:8px;
        box-shadow:0 6px 18px rgba(0,0,0,0.06);
        text-align:center;
    }
    input{
        width:100%;
        margin:8px 0;
        padding:10px;
        border-radius:6px;
        border:1px solid #ccc;
    }
    button{
        background:#9b59b6;
        color:white;
        border:none;
        padding:12px;
        border-radius:6px;
        width:100%;
        cursor:pointer;
        font-size:15px;
        margin-top:8px;
    }
    button:hover{ background:#8847a0; }

    .alert{
        color:green;
        margin-bottom:10px;
    }
    .error{
        color:#b00020;
        margin-bottom:10px;
    }

    .back-btn{
        display:inline-block;
        margin-top:12px;
        text-decoration:none;
        background:#2980b9;
        color:white;
        padding:10px 15px;
        border-radius:6px;
        font-weight:bold;
    }
    .back-btn:hover{
        background:#1f6391;
    }
  </style>
</head>
<body>
  <div class="card">
    <h2>Cambiar contraseña</h2>

    <% 
       String msg = request.getParameter("msg");
       String err = (String) request.getAttribute("error");

       if (msg != null) { %>
          <div class="alert"><%= msg %></div>
    <% }
       if (err != null) { %>
          <div class="error"><%= err %></div>
    <% } %>

    <form action="UsuarioControl" method="post">
      <input type="hidden" name="accion" value="cambiarClave" />

      <input type="password" name="claveActual" placeholder="Contraseña actual" required />
      <input type="password" name="nuevaClave" placeholder="Nueva contraseña" required />

      <button type="submit">Actualizar</button>
    </form>

    <!-- Volver al panel según el rol -->
    <a href="<%= panelURL %>" class="back-btn">Volver al panel</a>
  </div>
</body>
</html>
