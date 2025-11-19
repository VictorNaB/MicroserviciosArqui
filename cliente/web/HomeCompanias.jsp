
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="modelo.CompaniaDTO" %>

<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <link rel="stylesheet"
              href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
        <title>Campañas - Sueños Compartidos</title>
        <style>
            :root {
                --bg-app: #f4f3ff;
                --bg-shell: #f7f7fb;
                --bg-sidebar: #e2e2e8;
                --bg-card: #ffffff;
                --primary: #4f46e5;
                --primary-soft: #e0edff;
                --text-main: #111827;
                --text-muted: #6b7280;
                --border-soft: #e5e7eb;
            }

            * {
                box-sizing: border-box;
            }

            body {
                margin: 0;
                font-family: system-ui, -apple-system, BlinkMacSystemFont, "Segoe UI", sans-serif;
                background: var(--bg-app);
                min-height: 100vh;
            }

            .app-shell {
                width: 100%;
                min-height: 100vh;
                background: var(--bg-shell);
                display: grid;
                grid-template-columns: 250px 1fr;
            }

            /* ====== SIDEBAR ====== */

            .sidebar {
                background: var(--bg-sidebar);
                padding: 18px 14px;
                display: flex;
                flex-direction: column;
            }

            .sidebar-profile {
                display: flex;
                align-items: center;
                gap: 10px;
                padding: 8px 10px;
                border-radius: 12px;
                background: #f5f5f8;
                margin-bottom: 16px;
            }

            .sidebar-profile-avatar {
                width: 42px;
                height: 42px;
                border-radius: 50%;
                overflow: hidden;
                flex-shrink: 0;
            }

            .sidebar-profile-avatar img {
                width: 100%;
                height: 100%;
                object-fit: cover;
                display: block;
            }

            .sidebar-profile-info {
                display: flex;
                flex-direction: column;
            }

            .sidebar-profile-name {
                font-size: 13px;
                font-weight: 600;
                color: var(--text-main);
            }

            .sidebar-profile-location {
                font-size: 11px;
                color: var(--text-muted);
            }

            .sidebar-menu {
                margin-top: 6px;
                display: flex;
                flex-direction: column;
                gap: 6px;
            }

            .sidebar-menu a {
                text-decoration: none;
                font-size: 13px;
                color: var(--text-main);
                display: flex;
                align-items: center;
                gap: 8px;
                padding: 8px 10px;
                border-radius: 10px;
            }

            .sidebar-menu a span.icon {
                font-size: 15px;
            }

            .sidebar-menu a.active {
                background: #ffffff;
                border: 1px solid var(--border-soft);
            }

            .sidebar-menu a:hover {
                background: #f3f4f6;
            }

            .sidebar-footer {
                margin-top: auto;
            }

            .btn-logout {
                width: 100%;
                border-radius: 10px;
                border: none;
                padding: 8px 10px;
                font-size: 13px;
                font-weight: 500;
                cursor: pointer;
                display: flex;
                align-items: center;
                justify-content: center;
                gap: 6px;
                background: #111827;
                color: #ffffff;
                text-decoration: none;
            }

            /* ====== MAIN ====== */

            .main {
                display: flex;
                flex-direction: column;
                min-height: 100%;
            }

            .topbar {
                background: #ffffff;
                padding: 10px 26px;
                border-bottom: 1px solid var(--border-soft);
                display: flex;
                align-items: center;
                justify-content: space-between;
            }

            .topbar-title {
                font-size: 18px;
                font-weight: 700;
                color: var(--text-main);
            }

            .topbar-right {
                display:flex;
                align-items:center;
                gap:16px;
            }

            .avatar{
                width:32px;
                height:32px;
                border-radius:999px;
                overflow:hidden;
                background:#ddd;
            }
            .avatar img{
                width:100%;
                height:100%;
                object-fit:cover;
            }

            .content {
                padding: 24px 26px 40px;
            }

            /* ====== MENSAJES ====== */
            .msg {
                margin-bottom: 14px;
                padding: 10px 12px;
                border-radius: 10px;
                font-size: 13px;
            }
            .msg.ok {
                background: #ecfdf3;
                color: #16a34a;
                border: 1px solid #bbf7d0;
            }
            .msg.err {
                background: #fef2f2;
                color: #b91c1c;
                border: 1px solid #fecaca;
            }

            /* ====== CABECERA CAMPAÑAS ====== */

            .content-header {
                display:flex;
                align-items:center;
                justify-content:space-between;
                margin-bottom:10px;
            }
            .content-header h1{
                margin:0;
                font-size:22px;
                color:var(--text-main);
            }
            .header-right{
                display:flex;
                align-items:center;
                gap:12px;
            }
            .btn-create{
                padding:8px 16px;
                border-radius:999px;
                border:none;
                background:var(--primary);
                color:#fff;
                font-size:13px;
                font-weight:600;
                cursor:pointer;
                text-decoration:none;
                box-shadow:0 10px 22px rgba(79,70,229,.35);
            }
            .search-box{
                width:230px;
                background:#f3f4f6;
                border-radius:999px;
                padding:6px 12px;
                display:flex;
                align-items:center;
                gap:8px;
                font-size:13px;
                color:var(--text-muted);
            }
            .search-box input{
                border:none;
                background:transparent;
                outline:none;
                width:100%;
            }

            .muted-line{
                font-size:12px;
                color:var(--text-muted);
                margin-bottom:14px;
            }

            /* ====== LISTA DE CAMPAÑAS (TARJETAS) ====== */

            .campaign-list {
                display: flex;
                flex-direction: column;
                gap: 10px;
            }

            .campaign-card {
                background: var(--bg-card);
                border-radius: 12px;
                padding: 14px 16px;
                border: 1px solid var(--border-soft);
                display: grid;
                grid-template-columns: 190px 1fr;  /* columna imagen + columna info */
                gap: 16px;
                align-items: stretch;
            }

            /* CONTENEDOR DE IMAGEN */
            .campaign-image-wrapper {
                width: 100%;
                height: 180px;
                border-radius: 12px;
                overflow: hidden;
                background: #e5e7eb;
                display:flex;
                justify-content:center;
                align-items:center;
            }

            .campaign-image-wrapper img {
                width: 100%;
                height: 100%;
                object-fit: cover;
                display:block;
            }

            /* CONTROLES DE IMAGEN DEBAJO */
            .image-actions{
                margin-top:20px;
                display:flex;
                flex-direction:column;
                gap:12px;
                font-size:13px;
                color:var(--text-muted);
            }

            .input-file-label{
                display:inline-flex;
                align-items:center;
                justify-content:center;
                padding:10px 18px;
                border-radius:12px;
                background:#eef2ff;
                color:#4f46e5;
                cursor:pointer;
                border:1px solid #c7d2fe;
                font-size:13px;
                font-weight:600;
            }

            .image-actions input[type="file"]{
                display:none;
            }

            .remove-checkbox{
                display:flex;
                align-items:center;
                gap:8px;
                cursor:pointer;
            }

            .campaign-body {
                display: flex;
                flex-direction: column;
            }

            .campaign-header-row {
                display: flex;
                justify-content: space-between;
                align-items: baseline;
                margin-bottom: 6px;
            }

            .campaign-title {
                font-size: 15px;
                font-weight: 600;
                margin: 0;
                color: var(--text-main);
            }

            .campaign-id {
                font-size: 11px;
                color: var(--text-muted);
            }

            .campaign-meta {
                display: flex;
                gap: 16px;
                font-size: 12px;
                color: var(--text-muted);
                margin-bottom: 6px;
            }

            .campaign-meta span strong {
                color: var(--text-main);
            }

            .campaign-fields {
                display: grid;
                grid-template-columns: 2fr 1fr;
                gap: 10px;
                margin-bottom: 6px;
            }

            .campaign-fields label {
                display: block;
                font-size: 12px;
                color: var(--text-muted);
                margin-bottom: 3px;
            }

            .campaign-fields input[type="text"] {
                width: 100%;
                border-radius: 8px;
                border: 1px solid var(--border-soft);
                padding: 6px 8px;
                font-size: 13px;
            }

            .campaign-description {
                margin-bottom: 4px;
            }

            .campaign-description label {
                display: block;
                font-size: 12px;
                color: var(--text-muted);
                margin-bottom: 3px;
            }

            .campaign-description textarea {
                width: 100%;
                border-radius: 8px;
                border: 1px solid var(--border-soft);
                padding: 6px 8px;
                resize: vertical;
                min-height: 60px;
                font-size: 13px;
                font-family: inherit;
            }

            /* ====== BOTONES COMPARTIR ====== */

            .social-share{
                margin-top:10px;
                display:flex;
                align-items:center;
                gap:8px;
                font-size:12px;
                color:var(--text-muted);
            }
            .social-share span.label{
                margin-right:4px;
            }

            .social-btn{
                border:none;
                border-radius:999px;
                padding:6px 10px;
                cursor:pointer;
                font-size:11px;
                font-weight:600;
                display:inline-flex;
                align-items:center;
                gap:6px;
            }
            .social-btn.fb{
                background:#1877f2;
                color:#fff;
            }
            .social-btn.ig{
                background:linear-gradient(45deg,#f58529,#dd2a7b,#8134af,#515bd4);
                color:#fff;
            }
            .social-btn.x{
                background:#111827;
                color:#fff;
            }

            .social-icon-btn {
                border: none;
                background: #eef2ff;
                color: #1877f2;
                border-radius: 50%;
                width: 36px;
                height: 36px;
                display: inline-flex;
                align-items: center;
                justify-content: center;
                cursor: pointer;
                font-size: 30px;
            }

            .material-symbols-outlined {
                font-variation-settings:
                    'FILL' 0,
                    'wght' 400,
                    'GRAD' 0,
                    'opsz' 24;
            }

            .campaign-actions {
                margin-top: 8px;
                display: flex;
                gap: 8px;
                align-items: center;
            }

            .btn {
                border-radius: 999px;
                border: none;
                padding: 7px 14px;
                font-size: 12px;
                font-weight: 500;
                cursor: pointer;
                text-decoration: none;
                display: inline-flex;
                align-items: center;
                justify-content: center;
                gap: 4px;
            }

            .btn-primary {
                background: #2563eb;
                color: #ffffff;
            }

            .btn-primary:hover {
                background: #1d4ed8;
            }

            .btn-danger-outline {
                border: 1px solid #dc2626;
                color: #b91c1c;
                background: #fef2f2;
            }

            .btn-danger-outline:hover {
                background: #fee2e2;
            }

            .no-campaigns {
                font-size: 13px;
                color: var(--text-muted);
            }

            @media (max-width: 900px) {
                .app-shell {
                    grid-template-columns: 1fr;
                }
                .campaign-card {
                    grid-template-columns: 1fr;
                }
            }
        </style>
    </head>
    <body>
        <%
            List<CompaniaDTO> campanias = (List<CompaniaDTO>) request.getAttribute("campanias");
            if (campanias == null) campanias = java.util.Collections.emptyList();

            Object codUsuarioObj = session.getAttribute("cod_usuario");
            String codUsuario = (codUsuarioObj != null) ? String.valueOf(codUsuarioObj) : "-1";
        %>

        <div class="app-shell">

            <!-- SIDEBAR -->
            <aside class="sidebar">
                <div class="sidebar-profile">
                    <div class="sidebar-profile-avatar">
                        <img src="img/avatar_default.png" alt="Perfil">
                    </div>
                    <div class="sidebar-profile-info">
                        <span class="sidebar-profile-name">
                            ${sessionScope.usuario != null ? sessionScope.usuario.nombreUsuario() : 'Usuario'}
                        </span>
                    </div>
                </div>

                <nav class="sidebar-menu">
                    <a href="<%= request.getContextPath() %>/campaniaServlet?accion=campaniasDeUsuario&idUsuario=${sessionScope.cod_usuario}"
                       class="active">
                        <span class="icon"></span>Inicio
                    </a>

                   <a href="<%= request.getContextPath() %>/campaniaServlet?accion=campaniasDeUsuario2&idUsuario=${sessionScope.cod_usuario}">
                        <span class="icon"></span>Campañas
                    </a>

                    <a href="Donaciones.jsp"><span class="icon"></span>Donaciones</a>
                    <a href="perfil.jsp"><span class="icon"></span>Perfil</a>
                    
                     <a href="verificarClave.jsp">
                        <i class=></i> Actualizar datos
                    </a>

                    <a href="cambiarClave.jsp">
                        <i class=></i> Cambiar contraseña
                    </a>

                </nav>


                <div class="sidebar-footer">
                    <a href="login.jsp" class="btn-logout">Cerrar sesión</a>
                </div>
            </aside>

            <!-- MAIN -->
            <div class="main">
                <header class="topbar">
                    <div class="topbar-title">Sueños Compartidos</div>
                    <div class="topbar-right">
                        <div class="avatar">
                            <img src="img/avatar_default.png" alt="Perfil">
                        </div>
                    </div>
                </header>

                <div class="content">
                    <!-- mensajes -->
                    <%
                        String mensaje = (String) request.getAttribute("mensaje");
                        String error   = (String) request.getAttribute("error");
                    %>

                    <% if (mensaje != null) { %>
                    <div class="msg ok"><%= mensaje %></div>
                    <% } %>

                    <% if (error != null) { %>
                    <div class="msg err"><%= error %></div>
                    <% } %>

                    <!-- CABECERA CAMPAÑAS -->
                    <div class="content-header">
                        <h1>Campañas</h1>

                        <div class="header-right">
                            <a href="FormCompania.jsp" class="btn-create">
                                + Crear campaña
                            </a>

                            <div class="search-box">
                                🔍
                                <input type="text" placeholder="Buscar campañas...">
                            </div>
                        </div>
                    </div>

                    <div class="muted-line">
                        Campañas activas • Total: <strong><%= campanias.size() %></strong>
                    </div>

                    <!-- LISTA -->
                    <div class="campaign-list">
                        <% if (campanias.isEmpty()) { %>
                        <p class="no-campaigns">No hay campañas publicadas.</p>
                        <% } else { 
                    for (CompaniaDTO c : campanias) { %>

                        <form id="form-<%= c.idcompania() %>" action="campaniaServlet" method="POST" enctype="multipart/form-data"> 
                            <input type="hidden" name="accion" value="actualizar">
                            <input type="hidden" name="idCampania" value="<%= c.idcompania() %>">
                            <input type="hidden" name="idUsuario" value="<%= codUsuario %>">

                            <div class="campaign-card">
                                <!-- IMAGEN -->
                                <div>
                                    <div class="campaign-image-wrapper">
                                        <img src="<%= request.getContextPath() + "/" + c.imagenBase64()%>" alt="Imagen campaña">
                                    </div>

                                    <div class="image-actions">
                                        <label class="input-file-label">
                                            Cambiar imagen
                                            <input type="file" name="imagen" accept="image/*">
                                        </label>

                                        <label class="remove-checkbox">
                                            <input type="checkbox" name="eliminarImagen" value="true">
                                            Quitar imagen
                                        </label>
                                    </div>
                                </div>

                                <!-- CUERPO -->
                                <div class="campaign-body">
                                    <div class="campaign-header-row">
                                        <p class="campaign-title"><%= c.titulo() %></p>
                                        <span class="campaign-id">Campaña #<%= c.idcompania() %></span>
                                    </div>

                                    <div class="campaign-meta">
                                        <span>Fecha publicación: <strong><%= c.fechaPublicacion() %></strong></span>
                                        <span>Monto meta: <strong>$<%= c.monto() %></strong></span>
                                    </div>

                                    <div class="campaign-fields">
                                        <div>
                                            <label>Título</label>
                                            <input type="text" name="titulo" value="<%= c.titulo() %>" required>
                                        </div>
                                        <div>
                                            <label>Monto meta</label>
                                            <input type="text" name="monto" value="<%= c.monto() %>" required>
                                        </div>
                                    </div>

                                    <div class="campaign-description">
                                        <label>Descripción</label>
                                        <textarea name="descripcion" required><%= c.descripcion() %></textarea>
                                    </div>

                                    <div class="social-share">
                                        <button type="button" class="social-icon-btn"
                                                onclick="shareCampaign('facebook', <%= c.idcompania() %>)">
                                            <span class="bi bi-facebook"></span>
                                        </button>
                                        <button type="button" class="social-icon-btn"
                                                onclick="shareCampaign('instagram', <%= c.idcompania() %>)">
                                            <span class="bi bi-instagram"></span>
                                        </button>
                                        <button type="button" class="social-icon-btn"
                                                onclick="shareCampaign('x', <%= c.idcompania() %>)">
                                            <span class="bi bi-twitter"></span>
                                        </button>
                                    </div>

                                    <div class="campaign-actions">
                                        <button type="submit" class="btn btn-primary">Actualizar</button>

                                         <a href="campaniaServlet?accion=Eliminar&idUsuario=${sessionScope.cod_usuario}"
                                           class="btn btn-danger-outline">Eliminar</a>
                                    </div>
                                </div>
                            </div>
                        </form>

                        <% 
                            } // for 
                        } // else
                        %>
                    </div>
                </div>
            </div>
        </div>

        <script>
            const BASE_CTX = '<%= request.getContextPath() %>';

            function shareCampaign(network, idCampania) {
                const url = window.location.origin + BASE_CTX +
                        '/CampaniaControl?accion=ver&id=' + idCampania;
                let shareUrl = '';

                if (network === 'facebook') {
                    shareUrl = 'https://www.facebook.com/sharer/sharer.php?u=' + encodeURIComponent(url);
                } else if (network === 'x') {
                    shareUrl = 'https://twitter.com/intent/tweet?url=' + encodeURIComponent(url);
                } else if (network === 'instagram') {
                    alert('Instagram no permite compartir desde web. Copia este enlace:\n\n' + url);
                    return;
                }

                window.open(shareUrl, '_blank', 'noopener,noreferrer');
            }
        </script>
    </body>
</html>
