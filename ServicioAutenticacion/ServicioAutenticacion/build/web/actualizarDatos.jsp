<%-- 
    Document   : actualizarDatos
    Created on : 10/11/2025, 7:32:38 p. m.
    Author     : Pc
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="Modelo.Usuario, Modelo.Acceso" %>
<%
    Usuario usuario = (Usuario) session.getAttribute("usuario");
    Acceso acceso = (Acceso) session.getAttribute("acceso");
    if (usuario == null) {
        response.sendRedirect("login.jsp");
        return;
    }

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
    <title>Actualizar Datos</title>
    <style>
        body { font-family: Arial; background: #f4f6f7; text-align: center; padding-top: 50px; }
        form { background: white; display: inline-block; padding: 25px; border-radius: 10px; box-shadow: 0 0 10px #ccc; text-align: left; width: 320px; }
        label { display: block; font-weight: bold; margin-top: 12px; }
        input { width: 95%; margin: 8px 0; padding: 10px; border-radius: 5px; border: 1px solid #ccc; }
        button, .btn-back {
            width: 100%;
            padding: 12px;
            border-radius: 6px;
            border: none;
            cursor: pointer;
            margin-top: 12px;
            font-weight: bold;
            font-size: 15px;
        }
        button {
            background: #e67e22;
            color: white;
        }
        .btn-back {
            background: #3498db;
            color: white;
            text-align: center;
            display: inline-block;
            text-decoration: none;
        }
        button:hover { background: #d35400; }
        .btn-back:hover { background: #217dbb; }
        .alert { color: green; margin-bottom: 20px; font-weight: bold; }
    </style>
</head>
<body>
    <h2>Actualizar mis datos</h2>

    <% String msg = request.getParameter("msg");
       if (msg != null) { %>
      <div class="alert"><%= msg %></div>
    <% } %>

    <form action="UsuarioControl" method="post">
        <input type="hidden" name="accion" value="actualizar">

        <label for="documento">Documento</label>
        <input type="text" id="documento" name="documento" value="<%= usuario.getDocumentoUsuario() %>" required>

        <label for="nombre">Nombre</label>
        <input type="text" id="nombre" name="nombre" value="<%= usuario.getNombreUsuario() %>" required>

        <label for="apellidos">Apellidos</label>
        <input type="text" id="apellidos" name="apellidos" value="<%= usuario.getApellidosUsuario() %>" required>

        <label for="correo">Correo</label>
        <input type="email" id="correo" name="correo" value="<%= acceso.getCorreo() %>" required>

        <label for="telefono">Teléfono</label>
        <input type="text" id="telefono" name="telefono" value="<%= usuario.getTelefono() %>">

        <button type="submit">Guardar cambios</button>

        <a href="<%= panelURL %>" class="btn-back">Volver al panel</a>
    </form>

</body>
</html>

