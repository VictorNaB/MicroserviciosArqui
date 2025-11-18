<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="modelo.UsuarioDTO" %>

<%
    UsuarioDTO u = (UsuarioDTO) session.getAttribute("usuario");
    if (u == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    int rol = u.idRol();
    String panelURL;

    switch (rol) {
        case 3:
            panelURL = request.getContextPath() + "/campaniaServlet?accion=campaniasDeUsuario&idUsuario=" + u.codUsuario();
            break;
        case 4:
            panelURL = request.getContextPath() + "/campaniaServlet?accion=listar2";
            break;
        default:
            panelURL = "login.jsp";
            break;
    }
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Verificar contraseña</title>

    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;600;700&display=swap" rel="stylesheet">

    <style>
        :root{
            --bg: #fbf8fd;
            --panel: #f6f4f8;
            --card: #ffffff;
            --border: #e6e7ec;
            --accent: #6b5cff;
            --muted: #7a7f87;
        }

        body {
            font-family: 'Inter', sans-serif;
            background: var(--bg);
            margin: 0;
            display: flex;
            align-items: center;
            justify-content: center;
            min-height: 100vh;
        }

        .card {
            width: 380px;
            background: var(--card);
            border-radius: 14px;
            padding: 26px;
            box-shadow: 0 10px 25px rgba(16,24,40,0.12);
            border: 1px solid var(--border);
            text-align: center;
        }

        h3 {
            margin: 0 0 6px 0;
            font-size: 22px;
            font-weight: 700;
            color: #111;
        }

        p {
            margin: 0 0 16px 0;
            font-size: 14px;
            color: var(--muted);
        }

        input {
            width: 100%;
            padding: 12px;
            border-radius: 10px;
            border: 1px solid var(--border);
            background: #fafafa;
            font-size: 14px;
            margin-bottom: 14px;
            color: #111;
        }

        input:focus {
            outline: none;
            border-color: var(--accent);
        }

        .btn {
            width: 100%;
            padding: 12px;
            border-radius: 10px;
            background: var(--accent);
            border: none;
            color: white;
            font-size: 15px;
            font-weight: 600;
            cursor: pointer;
            box-shadow: 0 8px 20px rgba(107,92,255,0.25);
        }

        .btn:hover {
            background: #574bdb;
        }

        .cancel {
            display: inline-block;
            margin-top: 14px;
            padding: 8px 18px;
            font-size: 13px;
            border-radius: 8px;
            color: var(--accent);
            border: 1px solid var(--border);
            background: #fff;
            text-decoration: none;
            font-weight: 600;
        }

        .cancel:hover {
            background: #f3f0ff;
        }

        .error {
            color: red;
            margin-bottom: 12px;
            font-size: 14px;
            font-weight: 600;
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

        <form action="usuarioServlet" method="post">
            <input type="hidden" name="accion" value="verificarClaveActualizar">
            <input type="password" name="clave" placeholder="Contraseña actual" required>
            <button type="submit" class="btn">Continuar</button>
        </form>

        <a class="cancel" href="<%= panelURL %>">Cancelar</a>
    </div>

</body>
</html>