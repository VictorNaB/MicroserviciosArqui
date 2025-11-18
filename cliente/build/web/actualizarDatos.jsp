<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="modelo.UsuarioDTO" %>

<%
    UsuarioDTO usuario = (UsuarioDTO) session.getAttribute("usuario");
    if (usuario == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    int rol = usuario.idRol();
    String panelURL;

    switch (rol) {
        case 3:
            panelURL = request.getContextPath() + "/campaniaServlet?accion=campaniasDeUsuario&idUsuario=" + usuario.codUsuario();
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
    <title>Actualizar Datos</title>

    <!-- ICONOS -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>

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
            font-family:'Inter',sans-serif;
            margin:0;
            background:var(--bg);
        }

        .layout {
            display: grid;
            grid-template-columns: 220px 1fr;
            min-height:100vh;
        }

        /* SIDEBAR */
        .sidebar {
            background:#e9e8eb;
            padding:16px;
            border-right:1px solid var(--border);
        }
        .brand {
            display:flex;
            align-items:center;
            gap:10px;
            margin-bottom:18px;
        }
        .logo {
            width:36px;
            height:36px;
            background:var(--accent);
            border-radius:8px;
        }
        .brand h3 {
            margin:0;
            font-size:15px;
            font-weight:700;
        }
        .nav a {
            display:block;
            padding:10px 12px;
            border-radius:8px;
            color:#1f1f1f;
            font-size:14px;
            text-decoration:none;
            margin-bottom:6px;
        }
        .nav a:hover, .nav a.active {
            background:white;
            border:1px solid var(--border);
        }
        .sidebar-footer {
            margin-top:20px;
            padding-top:14px;
            border-top:1px dashed var(--border);
        }
        .logout {
            display:block;
            padding:10px 12px;
            border-radius:8px;
            border:1px solid var(--border);
            text-decoration:none;
            color:#111;
            font-size:14px;
            text-align:center;
        }

        /* MAIN */
        .main {
            padding:30px;
            display:flex;
            flex-direction:column;
            align-items:center; /* CENTRA todo */
        }

        .page-title {
            font-size:24px;
            font-weight:700;
            margin:0 0 20px 0;
            text-align:center;
        }

        /* CARD FORM */
        .card {
            width:600px;
            background:var(--card);
            border-radius:12px;
            padding:34px;
            border:1px solid var(--border);
            box-shadow:0 8px 20px rgba(0,0,0,0.05);
        }

        label {
            display:block;
            font-size:14px;
            font-weight:600;
            margin-bottom:5px;
            color:#111;
        }

        input {
            width:100%;
            padding:12px;
            border-radius:10px;
            border:1px solid var(--border);
            background:#fafafa;
            margin-bottom:14px;
            font-size:14px;
        }
        input:focus {
            outline:none;
            border-color:var(--accent);
        }

        .btn {
            width:100%;
            padding:12px;
            background:var(--accent);
            border:none;
            border-radius:10px;
            color:white;
            font-size:15px;
            font-weight:600;
            cursor:pointer;
            margin-top:8px;
            box-shadow:0 8px 20px rgba(107,92,255,0.25);
            display:flex;
            justify-content:center;
            align-items:center;
            gap:10px;
        }
        .btn:hover {
            background:#574bdb;
        }

        .back {
            display:flex;
            justify-content:center;
            align-items:center;
            gap:10px;
            width:100%;
            padding:10px;
            margin-top:14px;
            border-radius:10px;
            border:1px solid var(--border);
            background:white;
            font-size:14px;
            font-weight:600;
            color:var(--accent);
            text-decoration:none;
        }
        .back:hover {
            background:#f3f0ff;
        }

        .alert {
            background:#e9ffe9;
            border:1px solid #b7ffb7;
            padding:10px;
            border-radius:8px;
            color:#0a7a0a;
            font-weight:600;
            margin-bottom:16px;
            text-align:center;
        }

        @media (max-width:900px){
            .layout { grid-template-columns:1fr; }
        }

    </style>
</head>

<body>

<div class="layout">

    <!-- SIDEBAR -->
    <aside class="sidebar">
        <div class="brand">
            <div class="logo"></div>
            <h3>Sueños Compartidos</h3>
        </div>

        <nav class="nav">
            <a href="<%= panelURL %>">Inicio</a>
            <a href="perfil.jsp">Perfil</a>
            <a class="active" href="#">Actualizar datos</a>
        </nav>

        <div class="sidebar-footer">
            <a class="logout" href="login.jsp">Cerrar Sesión</a>
        </div>
    </aside>

    <!-- MAIN -->
    <main class="main">

        <h2 class="page-title">Actualizar mis datos</h2>

        <div class="card">

            <% String msg = request.getParameter("msg");
               if (msg != null) { %>
                <div class="alert"><%= msg %></div>
            <% } %>

            <form action="usuarioServlet" method="post">
                <input type="hidden" name="accion" value="actualizar">

                <label for="documento">Documento</label>
                <input type="text" id="documento" name="documento"
                       value="<%= usuario.documentoUsuario() %>" required>

                <label for="nombre">Nombre</label>
                <input type="text" id="nombre" name="nombre"
                       value="<%= usuario.nombreUsuario() %>" required>

                <label for="apellidos">Apellidos</label>
                <input type="text" id="apellidos" name="apellidos"
                       value="<%= usuario.apellidosUsuario() %>" required>

                <label for="telefono">Teléfono</label>
                <input type="text" id="telefono" name="telefono"
                       value="<%= usuario.telefono() %>">

                <button type="submit" class="btn">
                    <i class="fa-solid fa-floppy-disk"></i> Guardar cambios
                </button>

                <a href="<%= panelURL %>" class="back">
                    <i class="fa-solid fa-arrow-left"></i> Volver al panel
                </a>

            </form>

        </div>

    </main>

</div>

</body>
</html>