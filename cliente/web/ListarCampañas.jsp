<%@page import="java.util.List"%>
<%@page import="modelo.CompaniaDTO"%>
<%@page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <link rel="stylesheet"
              href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

        <title>Todas las campañas - Sueños Compartidos</title>

        <style>
            :root {
                --bg: #f1f3f7;
                --white: #ffffff;
                --text: #1e1e1e;
                --text-muted: #6d7179;
                --primary: #4f46e5;
                --primary-hover: #4338ca;
                --border: #e1e3e8;
                --card-bg: #ffffff;
                --card-shadow: rgba(0,0,0,0.04);
            }

            * {
                box-sizing: border-box;
                margin:0;
                padding:0;
            }

            body {
                font-family: "Inter", sans-serif;
                background: var(--bg);
                color: var(--text);
                min-height: 100vh;
                display:flex;
            }

            /* NAVBAR */
            .navbar {
                position:fixed;
                top:0;
                left:0;
                right:0;
                height:60px;
                background:var(--white);
                border-bottom:1px solid var(--border);
                display:flex;
                justify-content:space-between;
                align-items:center;
                padding:0 30px;
                z-index:20;
            }
            .brand {
                display:flex;
                align-items:center;
                gap:10px;
            }
            .brand-icon {
                width:26px;
                height:26px;
                background:var(--primary);
                border-radius:6px;
            }
            .brand span {
                font-size:16px;
                font-weight:700;
            }

            /* SIDEBAR */
            .sidebar {
                position:fixed;
                top:60px;
                left:0;
                bottom:0;
                width:230px;
                background:var(--white);
                border-right:1px solid var(--border);
                padding:22px 16px;
            }
            .menu-title {
                font-size:13px;
                font-weight:600;
                color:var(--text-muted);
                margin-bottom:12px;
            }
            .sidebar a {
                display:flex;
                align-items:center;
                gap:10px;
                padding:10px 14px;
                border-radius:8px;
                text-decoration:none;
                color:var(--text);
                font-size:14px;
                font-weight:500;
                margin-bottom:6px;
            }
            .sidebar a:hover {
                background:#eceffd;
                color:var(--primary);
            }
            .sidebar .logout {
                color:#b91c1c;
                margin-top:20px;
            }
            .sidebar .logout:hover {
                background:#fee2e2;
                color:#b91c1c;
            }
            .sidebar i {
                font-size:18px;
            }

            /* MAIN CONTENT */
            .main {
                margin-left:250px;
                margin-top:90px;
                padding:0 30px 40px 30px;
                width:100%;
                max-width:1150px;
            }

            /* HEADER */
            .page-header {
                display:flex;
                justify-content:space-between;
                align-items:center;
                margin-bottom:15px;
            }
            .page-title h1 {
                font-size:22px;
                font-weight:700;
            }
            .page-title p {
                font-size:13px;
                color:var(--text-muted);
            }

            /* SEARCH */
            .search-bar {
                display:flex;
                gap:8px;
            }
            .search-input {
                padding:9px 14px;
                border-radius:8px;
                border:1px solid var(--border);
                background:var(--white);
                font-size:14px;
                width:220px;
            }

            .btn {
                padding:9px 18px;
                border-radius:8px;
                border:none;
                cursor:pointer;
                font-size:14px;
                font-weight:600;
                display:flex;
                align-items:center;
                gap:6px;
            }
            .btn-primary {
                background:var(--primary);
                color:white;
            }
            .btn-primary:hover {
                background:var(--primary-hover);
            }

            /* CHIP */
            .chip {
                display:inline-block;
                background:#eceffd;
                color:var(--primary);
                padding:6px 12px;
                border-radius:20px;
                font-size:12px;
                font-weight:600;
                margin-bottom:14px;
            }

            /* MESSAGES */
            .msg {
                padding:10px;
                border-radius:8px;
                font-size:13px;
                margin-bottom:16px;
            }
            .ok {
                background:#e7f8ec;
                color:#166534;
                border:1px solid #b7f7c2;
            }
            .err {
                background:#fcecec;
                color:#b91c1c;
                border:1px solid #f2bcbc;
            }

            /* CARDS */
            .lista {
                display:flex;
                flex-direction:column;
                gap:18px;
            }
            .card {
                background:var(--card-bg);
                border-radius:12px;
                padding:18px;
                border:1px solid var(--border);
                box-shadow:0 3px 8px var(--card-shadow);
                display:grid;
                grid-template-columns:160px 1fr;
                gap:16px;
            }
            .camp-img-wrapper {
                width:100%;
                height:120px;
                border-radius:10px;
                overflow:hidden;
                background:#dcdfe6;
            }
            .camp-img-wrapper img {
                width:100%;
                height:100%;
                object-fit:cover;
            }

            .camp-title {
                font-size:16px;
                font-weight:700;
            }
            .camp-meta {
                font-size:13px;
                color:var(--text-muted);
                margin:6px 0 10px;
            }

            .meta-row {
                font-size:13px;
                color:var(--text);
                margin-bottom:10px;
            }

            .social-icon-btn {
                border:none;
                background:#e8ebfa;
                color:#1a4bd8;
                border-radius:50%;
                width:32px;
                height:32px;
                display:inline-flex;
                justify-content:center;
                align-items:center;
                cursor:pointer;
                font-size:20px;
                margin-right:4px;
            }

            /* DONATION FORM */
            .form-row {
                display:grid;
                grid-template-columns:1fr 1fr;
                gap:12px;
                margin-top:14px;
            }
            .form-row input {
                width:100%;
                padding:9px;
                border-radius:8px;
                border:1px solid var(--border);
                background:#f9fafb;
            }

            .form-actions {
                display:flex;
                gap:10px;
                margin-top:12px;
            }
            .btn-secondary {
                background:#e5e7eb;
                color:#111;
                padding:8px 16px;
                border-radius:8px;
                text-decoration:none;
                font-weight:600;
                border:1px solid #d1d5db;
            }
            .btn-secondary:hover {
                background:#d8dbe0;
            }

            @media (max-width:850px) {
                .card {
                    grid-template-columns:1fr;
                }
                .form-row {
                    grid-template-columns:1fr;
                }
                .sidebar {
                    display:none;
                }
                .main {
                    margin-left:0;
                }
            }
        </style>
    </head>

    <body>

        <%
            List<CompaniaDTO> campanias = (List<CompaniaDTO>) request.getAttribute("campanias");
            if (campanias == null) {
                campanias = java.util.Collections.emptyList();
            }
            Integer cod_usuario = (Integer) session.getAttribute("cod_usuario");
            if (cod_usuario == null)
                cod_usuario = -1;
        %>

        <!-- NAVBAR -->
        <header class="navbar">
            <div class="brand">
                <div class="brand-icon"></div>
                <span>Sueños Compartidos</span>
            </div>

            <nav class="nav-links">
                <a href="<%= request.getContextPath()%>/CampaniaControl?accion=campaniasDeUsuario&idUsuario=<%= cod_usuario%>&vista=home"
                   style="text-decoration:none;color:var(--text-muted);font-weight:500;">
                    Inicio
                </a>
            </nav>
        </header>

        <!-- SIDEBAR -->
        <aside class="sidebar">
            <div class="menu-title">Mi cuenta</div>

            <a href="perfil.jsp"><i class="bi bi-person-circle"></i> Perfil</a>
            <a href="verificarClave.jsp"><i class="bi bi-pencil-square"></i> Actualizar datos</a>
            <a href="cambiarClave.jsp"><i class="bi bi-key"></i> Cambiar contraseña</a>
            <a href="login.jsp" class="logout"><i class="bi bi-box-arrow-right"></i> Cerrar sesión</a>
        </aside>

        <!-- MAIN CONTENT -->
        <main class="main">

            <div class="page-header">
                <div class="page-title">
                    <h1>Todas las campañas</h1>
                    <p>Explora campañas y apoya los sueños que quieras impulsar.</p>
                </div>

                <form class="search-bar"
                      action="<%= request.getContextPath()%>/CampaniaControl"
                      method="GET">
                    <input type="hidden" name="accion" value="buscar">
                    <input type="hidden" name="vista" value="buscarCampaña">

                    <input class="search-input" type="text" name="titulo" placeholder="Buscar por título...">
                    <button class="btn btn-primary" type="submit"><i class="bi bi-search"></i> Buscar</button>
                </form>
            </div>

            <span class="chip">Total de campañas: <%= campanias.size()%></span>

            <% if (request.getAttribute("mensaje") != null) {%>
            <div class="msg ok"><%= request.getAttribute("mensaje")%></div>
            <% } %>

            <% if (request.getAttribute("error") != null) {%>
            <div class="msg err"><%= request.getAttribute("error")%></div>
            <% } %>

            <% if (campanias.isEmpty()) { %>
            <p style="color:var(--text-muted);font-size:14px;">No hay campañas disponibles.</p>
            <% } else { %>

            <section class="lista">
                <% for (CompaniaDTO c : campanias) {%>

                <article class="card">

                    <div class="camp-img-wrapper">
                        <img src="<%= request.getContextPath() + "/" + c.imagenBase64()%>" alt="Imagen campaña">
                    </div>

                    <div>
                        <div class="camp-title"><%= c.titulo()%></div>

                        <div class="camp-meta">
                            Publicada el <strong><%= c.fechaPublicacion()%></strong> ·
                            Recaudado: <strong>$<%= c.monto()%></strong>
                        </div>

                        <div class="meta-row">
                            <strong>Publicado por:</strong> ID <%= c.idUsuario()%> ·
                            <a href="<%= request.getContextPath()%>/UsuarioControl?accion=ver&idUsuario=<%= c.idUsuario()%>"
                               style="color:var(--primary);text-decoration:none;font-weight:600;">
                                Ver perfil
                            </a>
                        </div>

                        <div class="social-share">
                            <button class="social-icon-btn"
                                    onclick="shareCampaign('facebook', <%= c.idcompania()%>)">
                                <i class="bi bi-facebook"></i>
                            </button>
                            <button class="social-icon-btn"
                                    onclick="shareCampaign('instagram', <%= c.idcompania()%>)">
                                <i class="bi bi-instagram"></i>
                            </button>
                            <button class="social-icon-btn"
                                    onclick="shareCampaign('x', <%= c.idcompania()%>)">
                                <i class="bi bi-twitter"></i>
                            </button>
                        </div>

                        <form action="donacionServlet" method="get">
                            <input type="hidden" name="accion" value="donar">

                            <input type="hidden" name="idcompania" value="<%= c.idcompania()%>">
                            <input type="hidden" name="idUsuario" value="<%= c.idUsuario()%>">
                            <input type="hidden" name="fechaPublicacion" value="<%= c.fechaPublicacion()%>">
                            <input type="hidden" name="titulo" value="<%= c.titulo()%>">
                            <input type="hidden" name="descripcion" value="<%= c.descripcion()%>">
                            <input type="hidden" name="monto" value="<%= c.monto()%>">
                            <input type="hidden" name="imagen" value="<%= c.imagenBase64()%>">


                            <button class="btn btn-primary" type="submit">
                                <i class="bi bi-cash-coin"></i> Donar
                            </button>
                        </form>


                        <a class="btn-secondary"
                           href="<%= request.getContextPath()%>/CampaniaControl?accion=verPorId&idCampania=<%= c.idcompania()%>">
                            Ver detalles
                        </a>
                    </div>

                    </div>
                </article>

                <% } %>
            </section>

            <% }%>
        </main>

        <script>
    const BASE_CTX = '<%= request.getContextPath()%>';

    function shareCampaign(network, idCampania) {
        const url = window.location.origin + BASE_CTX +
                '/CampaniaControl?accion=ver&id=' + idCampania;

        let shareUrl = '';

        if (network === 'facebook') {
            shareUrl = 'https://www.facebook.com/sharer/sharer.php?u=' + encodeURIComponent(url);
        } else if (network === 'x') {
            shareUrl =
                    'https://twitter.com/intent/tweet?url=' + encodeURIComponent(url) +
                    '&text=' + encodeURIComponent('Mira esta campaña en Sueños Compartidos');
        } else if (network === 'instagram') {
            alert('Instagram no permite compartir directamente.\n\nCopia este enlace:\n\n' + url);
            return;
        }

        if (shareUrl) {
            window.open(shareUrl, '_blank', 'noopener,noreferrer');
        }
    }
        </script>

    </body>
</html>