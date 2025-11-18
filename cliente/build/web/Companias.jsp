<%-- 
    Document   : Companias (Home con sidebar)
    Author     : Vector
--%>
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="modelo.CompaniaDTO"%>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <title>Sueños Compartidos - Inicio</title>
        <style>
            :root{
                --bg-app:#f3f4f6;
                --bg-shell:#f7f7fb;
                --bg-sidebar:#e5e7eb;
                --card:#ffffff;
                --primary:#4f46e5;
                --primary-soft:#eef2ff;
                --text-main:#111827;
                --text-muted:#6b7280;
                --border-soft:#e5e7eb;
            }
            *{
                box-sizing:border-box;
                margin:0;
                padding:0;
            }
            body{
                font-family:system-ui,-apple-system,"Segoe UI",sans-serif;
                background:var(--bg-app);
                min-height:100vh;
            }

            /* ====== LAYOUT GENERAL ====== */
            .app-shell{
                width:100%;
                min-height:100vh;
                background:var(--bg-shell);
                display:grid;
                grid-template-columns:250px 1fr;
            }

            /* ====== SIDEBAR PERFIL ====== */
            .sidebar{
                background:var(--bg-sidebar);
                padding:18px 14px;
                display:flex;
                flex-direction:column;
            }
            .sidebar-profile{
                display:flex;
                align-items:center;
                gap:10px;
                padding:8px 10px;
                border-radius:12px;
                background:#f5f5f8;
                margin-bottom:16px;
            }
            .sidebar-profile-avatar{
                width:42px;
                height:42px;
                border-radius:50%;
                overflow:hidden;
                flex-shrink:0;
            }
            .sidebar-profile-avatar img{
                width:100%;
                height:100%;
                object-fit:cover;
                display:block;
            }
            .sidebar-profile-info{
                display:flex;
                flex-direction:column;
            }
            .sidebar-profile-name{
                font-size:13px;
                font-weight:600;
                color:var(--text-main);
            }
            .sidebar-profile-location{
                font-size:11px;
                color:var(--text-muted);
            }

            .sidebar-menu{
                margin-top:6px;
                display:flex;
                flex-direction:column;
                gap:6px;
            }
            .sidebar-menu a{
                text-decoration:none;
                font-size:13px;
                color:var(--text-main);
                display:flex;
                align-items:center;
                gap:8px;
                padding:8px 10px;
                border-radius:10px;
            }
            .sidebar-menu a span.icon{
                font-size:15px;
            }
            .sidebar-menu a.active{
                background:#ffffff;
                border:1px solid var(--border-soft);
            }
            .sidebar-menu a:hover{
                background:#f3f4f6;
            }

            .sidebar-footer{
                margin-top:auto;
            }
            .btn-logout{
                width:100%;
                border-radius:10px;
                border:none;
                padding:8px 10px;
                font-size:13px;
                font-weight:500;
                cursor:pointer;
                display:flex;
                align-items:center;
                justify-content:center;
                gap:6px;
                background:#111827;
                color:#ffffff;
                text-decoration:none;
            }

            /* ====== PANEL DERECHO ====== */
            .main-shell{
                display:flex;
                flex-direction:column;
                min-height:100%;
            }

            /* NAVBAR SUPERIOR (dentro del panel) */
            .navbar{
                height:64px;
                background:#ffffff;
                border-bottom:1px solid var(--border-soft);
                display:flex;
                align-items:center;
                justify-content:space-between;
                padding:0 28px;
            }
            .brand{
                font-weight:700;
                font-size:18px;
            }
            .navbar-right{
                display:flex;
                align-items:center;
                gap:16px;
            }
            .search-top{
                display:flex;
                align-items:center;
                gap:8px;
                padding:8px 14px;
                border-radius:999px;
                border:1px solid var(--border-soft);
                background:#f9fafb;
                font-size:13px;
                color:var(--text-muted);
            }
            .search-top input{
                border:none;
                background:transparent;
                outline:none;
                font-size:13px;
                width:220px;
            }
            .avatar{
                width:32px;
                height:32px;
                border-radius:999px;
                background:#e5e7eb;
                overflow:hidden;
            }
            .avatar img{
                width:100%;
                height:100%;
                object-fit:cover;
            }

            /* CONTENIDO DEL PANEL */
            .main-content{
                max-width:1100px;
                margin:24px auto 40px;
                padding:0 24px;
            }

            .btn-primary{
                border:none;
                border-radius:999px;
                padding:10px 18px;
                font-size:14px;
                background:linear-gradient(135deg,#4f46e5,#6366f1);
                color:#ffffff;
                font-weight:500;
                cursor:pointer;
                text-decoration:none;
                box-shadow:0 10px 25px rgba(79,70,229,.35);
            }
            .btn-primary:hover{
                opacity:.95;
            }

            .msg{
                padding:10px 12px;
                border-radius:10px;
                font-size:13px;
                margin-bottom:16px;
            }
            .msg.ok{
                background:#ecfdf3;
                border:1px solid #bbf7d0;
                color:#166534;
            }
            .msg.err{
                background:#fef2f2;
                border:1px solid #fecaca;
                color:#b91c1c;
            }

            .header-row{
                display:flex;
                justify-content:space-between;
                align-items:flex-start;
                margin-bottom:22px;
                gap:12px;
            }
            .welcome h1{
                font-size:30px;
                margin-bottom:6px;
            }
            .welcome p{
                font-size:14px;
                color:var(--text-muted);
            }

            .cards-row{
                display:grid;
                grid-template-columns:repeat(2,minmax(0,1fr));
                gap:18px;
                margin-bottom:32px;
            }
            .summary-card{
                background:var(--card);
                border-radius:18px;
                padding:18px 20px;
                box-shadow:0 18px 35px rgba(15,23,42,.08);
            }
            .summary-label{
                font-size:13px;
                color:var(--text-muted);
                margin-bottom:8px;
            }
            .summary-value{
                font-size:28px;
                font-weight:700;
                margin-bottom:6px;
            }
            .summary-help{
                font-size:13px;
                color:var(--text-muted);
            }

            .section-title{
                font-size:20px;
                margin-bottom:4px;
            }
            .section-subtitle{
                font-size:13px;
                color:var(--text-muted);
                margin-bottom:12px;
            }

            /* TABLA DE CAMPAÑAS */
            .campaign-table-wrapper{
                background:var(--card);
                border-radius:18px;
                border:1px solid var(--border-soft);
                overflow:hidden;
            }
            table{
                width:100%;
                border-collapse:collapse;
                font-size:13px;
            }
            thead{
                background:#f9fafb;
            }
            th,td{
                padding:10px 16px;
                text-align:left;
            }
            th{
                font-size:12px;
                color:var(--text-muted);
                font-weight:600;
                border-bottom:1px solid var(--border-soft);
            }
            tbody tr:nth-child(odd){
                background:#ffffff;
            }
            tbody tr:nth-child(even){
                background:#f9fafb;
            }

            .prog-bar-bg{
                width:100px;
                height:6px;
                border-radius:999px;
                background:#e5e7eb;
                overflow:hidden;
            }
            .prog-bar-fill{
                height:100%;
                width:30%;           /* por ahora fijo */
                background:#4f46e5;
            }
            .status-pill{
                padding:4px 10px;
                border-radius:999px;
                font-size:11px;
                background:#dcfce7;
                color:#166534;
            }
            .no-campaigns{
                font-size:14px;
                color:var(--text-muted);
                padding:8px 2px;
            }

            @media(max-width:900px){
                .app-shell{
                    grid-template-columns:1fr;
                }
            }
            @media(max-width:800px){
                .header-row{
                    flex-direction:column;
                    align-items:flex-start;
                }
                .cards-row{
                    grid-template-columns:1fr;
                }
                .search-top input{
                    width:140px;
                }
            }

            .nav-links{
                display:flex;
                gap:18px;
                font-size:14px;
            }
            .nav-links a{
                text-decoration:none;
                color:var(--text-muted);
                padding:4px 0;
            }
            .nav-links a.active{
                color:var(--text-main);
                font-weight:600;
                border-bottom:2px solid var(--primary);
            }
        </style>
    </head>
    <body>

        <%
            List<CompaniaDTO> campanias = (List<CompaniaDTO>) request.getAttribute("campanias");
            if (campanias == null) {
                campanias = java.util.Collections.emptyList();
            }

            int totalCampanias = campanias.size();
            int campaniasActivas = totalCampanias; // cuando tengas estado real, aquí filtras

            String mensaje = (String) request.getAttribute("mensaje");
            String error = (String) request.getAttribute("error");
        %>

        <div class="app-shell">

            <!-- ====== SIDEBAR PERFIL ====== -->
            <aside class="sidebar">
                <div class="sidebar-profile">
                    <div class="sidebar-profile-avatar">
                        <img src="img/avatar_default.png" alt="Perfil">
                    </div>
                    <div class="sidebar-profile-info">
                        <span class="sidebar-profile-name">
                            ${sessionScope.usuario.nombreUsuario()}

                        </span>
                        <span class="sidebar-profile-location">Colombia - Bogotá</span>
                    </div>
                </div>

                <nav class="sidebar-menu">
                    <a href="<%= request.getContextPath() %>/campaniaServlet?accion=campaniasDeUsuario&idUsuario=${sessionScope.cod_usuario}"
                       class="active">
                        <span class="icon">🏠</span>Inicio
                    </a>

                   <a href="<%= request.getContextPath() %>/campaniaServlet?accion=campaniasDeUsuario2&idUsuario=${sessionScope.cod_usuario}">
                        <span class="icon">🏁</span>Campañas
                    </a>

                    <a href="Donaciones.jsp"><span class="icon">💲</span>Donaciones</a>
                    <a href="Configuracion.jsp"><span class="icon">⚙️</span>Configuración</a>
                    <a href="perfil.jsp"><span class="icon">👤</span>Perfil</a>
                    <a href="verificarClave.jsp">
                        <i class="bi bi-pencil-square"></i> Actualizar datos
                    </a>

                    <a href="cambiarClave.jsp">
                        <i class="bi bi-key"></i> Cambiar contraseña
                    </a>

                </nav>


                <div class="sidebar-footer">
                    <a href="login.jsp" class="btn-logout">🚪 Cerrar sesión</a>
                </div>
            </aside>

            <!-- ====== PANEL DERECHO ====== -->
            <div class="main-shell">

                <!-- Topbar -->
                <header class="navbar">
                    <div class="brand">Sueños Compartidos</div>

                    <div class="navbar-right">
                        <nav class="nav-links">
                            <a href="<%= request.getContextPath() %>/campaniaServlet?accion=listar2">Ver Campañas</a>
                        </nav>
                        <div class="avatar">
                            <img src="img/avatar_default.png" alt="Perfil">
                        </div>
                    </div>
                </header>

                <!-- Contenido central -->
                <main class="main-content">

                    <% if (mensaje != null) {%>
                    <div class="msg ok"><%= mensaje%></div>
                    <% } else if (error != null) {%>
                    <div class="msg err"><%= error%></div>
                    <% }%>

                    <div class="header-row">
                        <div class="welcome">
                            <h1>Bienvenido de nuevo, ${sessionScope.usuario.nombreUsuario()}</h1>
                            <p>Gestiona tus campañas y sigue tu progreso.</p>
                        </div>

                        <a href="FormCompania.jsp" class="btn-primary">
                            + Crear nueva campaña
                        </a>
                    </div>

                    <section class="cards-row">
                        <article class="summary-card">
                            <div class="summary-label">Campañas activas</div>
                            <div class="summary-value"><%= campaniasActivas%></div>
                            <div class="summary-help">
                                Campañas que se encuentran actualmente en curso.
                            </div>
                        </article>

                        <article class="summary-card">
                            <div class="summary-label">Total de campañas</div>
                            <div class="summary-value"><%= totalCampanias%></div>
                            <div class="summary-help">
                                Número total de campañas creadas por ti.
                            </div>
                        </article>
                    </section>

                    <section>
                        <h2 class="section-title">Mis campañas</h2>
                        <p class="section-subtitle">
                            Visualiza y administra tus campañas desde aquí.
                        </p>

                        <% if (campanias.isEmpty()) { %>
                        <p class="no-campaigns">No hay campañas publicadas.</p>
                        <% } else { %>

                        <div class="campaign-table-wrapper">
                            <table>
                                <thead>
                                    <tr>
                                        <th>Nombre de la campaña</th>
                                        <th>Progreso</th>
                                        <th>Estado</th>
                                        <th>Contribución</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <% for (CompaniaDTO c : campanias) {%>
                                    <tr>
                                        <td><%= c.titulo()%></td>

                                        <td>
                                            <div style="display:flex;align-items:center;gap:8px;">
                                                <div class="prog-bar-bg">
                                                    <div class="prog-bar-fill"></div>
                                                </div>
                                                <span>0%</span>
                                            </div>
                                        </td>

                                        <td><span class="status-pill">Activa</span></td>
                                        <td>$ 0</td>
                                    </tr>
                                    <% } %>
                                </tbody>
                            </table>
                        </div>

                        <% }%>
                    </section>

                </main>
            </div>
        </div>

    </body>
</html>
