<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="modelo.UsuarioDTO, modelo.AccesoDTO" %>
<%
    UsuarioDTO u = (UsuarioDTO) session.getAttribute("usuario");
    String correo = (String) session.getAttribute("correo");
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
    <title>Mi Perfil</title>
    <meta name="viewport" content="width=device-width,initial-scale=1">

    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;600;700&display=swap" rel="stylesheet">

    <style>
        :root{
            --bg: #fbf8fd;
            --panel: #f6f4f8;
            --card: #ffffff;
            --muted: #7a7f87;
            --accent: #6b5cff;
            --border: #e6e7ec;
        }

        *{box-sizing:border-box;}
        body {
            font-family:'Inter',sans-serif;
            margin:0;
            background:var(--bg);
            color:#111827;
            -webkit-font-smoothing:antialiased;
            -moz-osx-font-smoothing:grayscale;
        }

        .layout {
            display: grid;
            grid-template-columns: 220px 1fr;
            min-height:100vh;
        }

        /* SIDEBAR */
        .sidebar {
            background: #e9e8eb;
            padding:18px 14px;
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
            border-radius:8px;
            background:var(--accent);
            display:inline-block;
        }
        .brand h3 {
            margin:0;
            font-size:15px;
            font-weight:700;
            color:#1f2937;
        }
        .nav {
            margin-top:8px;
        }
        .nav a {
            display:flex;
            align-items:center;
            gap:10px;
            padding:8px 10px;
            border-radius:8px;
            color:#222;
            text-decoration:none;
            font-size:13px;
            margin-bottom:6px;
        }
        .nav a.active, .nav a:hover {
            background: #fff;
            box-shadow: 0 2px 8px rgba(17,24,39,0.04);
            border:1px solid var(--border);
        }

        .sidebar-footer {
            margin-top:22px;
            padding-top:12px;
            border-top:1px dashed var(--border);
        }
        .logout {
            font-size:13px;
            text-decoration:none;
            color:#111;
            padding:8px 10px;
            border-radius:6px;
            background:transparent;
            border:1px solid #dcdfe6;
        }

        /* MAIN */
        .main {
            padding:20px 30px;
            display:flex;
            flex-direction:column;
        }

        .topbar {
            height:56px;
            display:flex;
            align-items:center;
            justify-content:space-between;
            gap:12px;
            margin-bottom:18px;
        }
        .page-title {
            font-size:22px;
            font-weight:700;
            margin:0;
            color:#111827;
        }

        .content {
            background:transparent;
        }
        .card {
            background:var(--card);
            border:1px solid var(--border);
            border-radius:12px;
            padding:18px;
            box-shadow: 0 6px 20px rgba(16,24,40,0.03);
        }

        .section {
            margin-bottom:18px;
        }
        .section-title {
            font-size:15px;
            font-weight:600;
            margin-bottom:10px;
            color:#0f1724;
        }

        .fields-row {
            display:grid;
            grid-template-columns: repeat(2, 1fr);
            gap:12px;
        }
        .field {
            margin-bottom:8px;
        }
        .label {
            display:block;
            font-size:12px;
            color:var(--muted);
            margin-bottom:6px;
            font-weight:600;
        }
        .value {
            background:#fbfdff;
            border:1px solid var(--border);
            padding:9px 10px;
            border-radius:8px;
            font-size:14px;
            color:#111827;
            min-height:36px;
            display:flex;
            align-items:center;
        }
        .full {
            grid-column:1/-1;
        }

        .stats {
            display:flex;
            gap:12px;
            margin-top:8px;
        }
        .stat {
            flex:1;
            background:var(--panel);
            border-radius:10px;
            padding:12px;
            text-align:center;
            border:1px solid var(--border);
        }
        .stat .num {
            font-weight:700;
            font-size:18px;
            color:#111827;
        }
        .stat .lbl {
            font-size:12px;
            color:var(--muted);
            margin-top:6px;
        }

        .actions {
            margin-top:16px;
            display:flex;
            justify-content:flex-end;
            gap:12px;
        }
        .back {
            padding:10px 14px;
            border-radius:8px;
            background:var(--accent);
            color:#fff;
            font-weight:600;
            font-size:13px;
            text-decoration:none;
            box-shadow:0 6px 18px rgba(107,92,255,0.18);
        }

        @media (max-width:900px){
            .layout{grid-template-columns: 1fr;}
            .sidebar{display:flex; gap:12px; padding:12px;}
            .main{padding:14px;}
            .fields-row{grid-template-columns:1fr;}
        }

    </style>
</head>
<body>
    <div class="layout">

        <!-- SIDEBAR -->
        <aside class="sidebar">
            <div class="brand">
                <div class="logo" aria-hidden="true"></div>
                <div><h3>Sueños Compartidos</h3></div>
            </div>

            <nav class="nav" aria-label="Main navigation">
                <a href="<%= panelURL %>" class="">Inicio</a>
                <a href="#" class="active">Perfil</a>
            </nav>

            <div class="sidebar-footer">
                <a class="logout" href="login.jsp">Cerrar Sesión</a>
            </div>
        </aside>

        <!-- MAIN -->
        <main class="main">
            <div class="topbar">
                <div class="page-title">Mi Perfil</div>
            </div>

            <div class="content">
                <div class="card">

                    <!-- Información personal -->
                    <div class="section">
                        <div class="section-title">Información personal</div>

                        <div class="fields-row">
                            <div class="field">
                                <label class="label">Tipo de documento</label>
                                <div class="value">
                                    <%
                                        String tipoDocTexto;
                                        switch (u.idTipoDocumento()) {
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
                                <label class="label">Número de documento</label>
                                <div class="value"><%= u.documentoUsuario() %></div>
                            </div>

                            <div class="field">
                                <label class="label">Nombre</label>
                                <div class="value"><%= u.nombreUsuario() %></div>
                            </div>

                            <div class="field">
                                <label class="label">Apellidos</label>
                                <div class="value"><%= u.apellidosUsuario() %></div>
                            </div>

                            <div class="field">
                                <label class="label">Género</label>
                                <div class="value"><%= u.generoUsuario() %></div>
                            </div>

                            <div class="field">
                                <label class="label">Fecha de nacimiento</label>
                                <div class="value"><%= u.fechaNacimientoUsuario() != null ? u.fechaNacimientoUsuario() : "No registrada" %></div>
                            </div>

                            <div class="field full">
                                <label class="label">Tipo de teléfono</label>
                                <div class="value">
                                    <%
                                        String tipoTelTexto;
                                        switch (u.idTipoTelefono()) {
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
                                <label class="label">Teléfono</label>
                                <div class="value"><%= u.telefono() %></div>
                            </div>

                            <div class="field">
                                <label class="label">Correo</label>
                                <div class="value"><%= correo %></div>
                            </div>

                            <div class="field">
                                <label class="label">Rol</label>
                                <div class="value">
                                    <%
                                        String rolTexto;
                                        switch (rol) {
                                            case 3: rolTexto = "Adulto Mayor"; break;
                                            case 4: rolTexto = "Donador"; break;
                                            default: rolTexto = "Desconocido"; break;
                                        }
                                    %>
                                    <%= rolTexto %>
                                </div>
                            </div>
                        </div>
                    </div>

                    <!-- Seguridad -->
                    <div class="section">
                        <div class="section-title">Seguridad</div>
                        <a class="back" href="cambiarClave.jsp" style="background:transparent;color:var(--accent);border:1px solid var(--border);padding:8px 12px;font-weight:600;border-radius:8px;text-decoration:none;">Cambiar contraseña</a>
                    </div>

                    <!-- Estadísticas -->
                    <div class="section">
                        <div class="section-title">Estadísticas</div>
                        <div class="stats">
                            <div class="stat">
                                <div class="num">0</div>
                                <div class="lbl">Donaciones realizadas</div>
                            </div>
                            <div class="stat">
                                <div class="num">0</div>
                                <div class="lbl">Campañas apoyadas</div>
                            </div>
                            <div class="stat">
                                <div class="num">$0</div>
                                <div class="lbl">Monto total donado</div>
                            </div>
                        </div>
                    </div>

                    <div class="actions">
                        <a class="back" href="<%= panelURL %>">Volver al panel</a>
                    </div>

                </div>
            </div>

        </main>
    </div>
</body>
</html>