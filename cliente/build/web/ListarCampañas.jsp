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
                margin: 0;
                padding: 0;
            }

            body {
                font-family: "Inter", sans-serif;
                background: var(--bg);
                color: var(--text);
                min-height: 100vh;
                display: flex;
            }

            /* NAVBAR */
            .navbar {
                position: fixed;
                top: 0;
                left: 0;
                right: 0;
                height: 60px;
                background: var(--white);
                border-bottom: 1px solid var(--border);
                display: flex;
                justify-content: space-between;
                align-items: center;
                padding: 0 30px;
                z-index: 20;
            }

            .brand {
                display: flex;
                align-items: center;
                gap: 10px;
            }
            .brand-icon {
                width: 26px;
                height: 26px;
                background: var(--primary);
                border-radius: 6px;
            }
            .brand span {
                font-size: 16px;
                font-weight: 700;
            }

            /* SIDEBAR */
            .sidebar {
                position: fixed;
                top: 60px;
                left: 0;
                bottom: 0;
                width: 230px;
                background: var(--white);
                border-right: 1px solid var(--border);
                padding: 22px 16px;
            }

            .sidebar a {
                display: flex;
                align-items: center;
                gap: 10px;
                padding: 10px 14px;
                border-radius: 8px;
                text-decoration: none;
                color: var(--text);
                font-size: 14px;
                font-weight: 500;
                margin-bottom: 6px;
            }

            .sidebar a:hover {
                background: #eceffd;
                color: var(--primary);
            }

            .logout {
                color: #b91c1c !important;
            }

            /* MAIN CONTENT */
            .main {
                margin-left: 250px;
                margin-top: 90px;
                padding: 0 30px 60px 30px;
                width: 100%;
                max-width: 1150px;
            }

            /* HEADER */
            .page-header {
                display: flex;
                justify-content: space-between;
                align-items: flex-end;
                margin-bottom: 25px;
            }

            .page-title {
                display: flex;
                flex-direction: column;
                gap: 4px;
            }

            .page-title h1 {
                font-size: 28px;
                font-weight: 800;
            }

            .page-title p {
                font-size: 15px;
                color: var(--text-muted);
            }

            /* SEARCH */
            .search-bar {
                display: flex;
                gap: 8px;
            }
            .search-input {
                padding: 9px 14px;
                border-radius: 8px;
                border: 1px solid var(--border);
                background: var(--white);
                font-size: 14px;
                width: 220px;
            }

            .btn {
                padding: 9px 18px;
                border-radius: 8px;
                border: none;
                cursor: pointer;
                font-size: 14px;
                font-weight: 600;
                display: inline-flex;
                align-items: center;
                gap: 6px;
            }

            .btn-primary {
                background: var(--primary);
                color: white;
            }

            .btn-primary:hover {
                background: var(--primary-hover);
            }

            /* Donar */
            .btn-donar {
                background: var(--primary);
                color: white;
                border: none;
                padding: 10px 18px;
                border-radius: 8px;
                font-size: 14px;
                height: 40px;
                display: inline-flex;
                align-items: center;
            }

            .btn-donar:hover {
                background: var(--primary-hover);
            }

            /* Ver detalles */
            .btn-detalles {
                background: #e5e7eb;
                color: #111;
                padding: 10px 18px;
                border-radius: 8px;
                border: 1px solid #d1d5db;
                text-decoration: none;
                font-size: 14px;
                height: 40px;
                display: inline-flex;
                align-items: center;
            }

            .btn-detalles:hover {
                background: #d6d9de;
            }

            /* CHIP */
            .chip {
                display: inline-block;
                background: #eceffd;
                color: var(--primary);
                padding: 6px 12px;
                border-radius: 20px;
                font-size: 12px;
                font-weight: 600;
                margin-bottom: 18px;
            }

            /* LISTA Y TARJETAS */
            .lista {
                display: flex;
                flex-direction: column;
                gap: 18px;
            }

            .card {
                display: flex;
                flex-direction: row;
                background: white;
                border-radius: 12px;
                padding: 20px;
                border: 1px solid var(--border);
                box-shadow: 0 3px 8px var(--card-shadow);
                gap: 18px;
            }

            .camp-img-wrapper {
                min-width: 160px;
                max-width: 160px;
                height: 130px;
                background: #dcdfe6;
                border-radius: 10px;
                overflow: hidden;
            }

            .camp-img-wrapper img {
                width: 100%;
                height: 100%;
                object-fit: cover;
            }

            .content {
                display: flex;
                flex-direction: column;
                gap: 10px;
                width: 100%;
            }

            /* SOCIAL BUTTONS */
            .social-row {
                display: flex;
                gap: 8px;
            }

            .social-icon-btn {
                border: none;
                background: #e8ebfa;
                color: #1a4bd8;
                border-radius: 50%;
                width: 32px;
                height: 32px;
                display: flex;
                justify-content: center;
                align-items: center;
                cursor: pointer;
                font-size: 18px;
            }

            /* ACTION BUTTONS */
            .action-row {
                display: flex;
                gap: 12px;
                margin-top: 10px;
            }

            @media (max-width: 850px) {
                .card {
                    flex-direction: column;
                }
                .camp-img-wrapper {
                    width: 100%;
                    max-width: 100%;
                    height: 180px;
                }
            }
        </style>
    </head>

    <body>

        <%
            List<CompaniaDTO> campanias = (List<CompaniaDTO>) request.getAttribute("campanias");
            if (campanias == null) campanias = java.util.Collections.emptyList();
        %>

        <!-- NAVBAR -->
        <header class="navbar">
            <div class="brand">
                <div class="brand-icon"></div>
                <span>Sueños Compartidos</span>
            </div>
        </header>

        <!-- SIDEBAR -->
        <aside class="sidebar">
            <a href="perfil.jsp"><i class="bi bi-person-circle"></i> Perfil</a>
            <a href="verificarClave.jsp"><i class="bi bi-pencil-square"></i> Actualizar datos</a>
            <a href="cambiarClave.jsp"><i class="bi bi-key"></i> Cambiar contraseña</a>
            <a href="login.jsp" class="logout"><i class="bi bi-box-arrow-right"></i> Cerrar sesión</a>
        </aside>

        <!-- MAIN CONTENT -->
        <main class="main">

            <!-- CABECERA + BUSCADOR -->
            <div class="page-header">
                <div class="page-title">
                    <h1>Todas las campañas</h1>
                    <p>Explora campañas y apoya los sueños que quieras impulsar.</p>
                </div>

                <form class="search-bar"
                      action="<%= request.getContextPath()%>/campaniaServlet"
                      method="GET">
                    <input type="hidden" name="accion" value="buscar">
                    <input class="search-input" type="text" name="titulo" placeholder="Buscar por título...">
                    <button class="btn btn-primary" type="submit"><i class="bi bi-search"></i> Buscar</button>
                </form>
            </div>

            <span class="chip">Total de campañas: <%= campanias.size() %></span>

            <section class="lista">

                <% for (CompaniaDTO c : campanias) { %>

                <article class="card">

                    <!-- IMAGEN -->
                    <div class="camp-img-wrapper">
                        <img src="<%= request.getContextPath() + "/" + c.imagenBase64() %>" alt="Imagen campaña">
                    </div>

                    <!-- CONTENIDO -->
                    <div class="content">

                        <h2 style="font-size:16px;font-weight:700;"><%= c.titulo() %></h2>

                        <div style="font-size:13px;color:var(--text-muted);">
                            Publicada el <strong><%= c.fechaPublicacion() %></strong> · 
                            Recaudado: <strong>$<%= c.monto() %></strong>
                        </div>

                        <div style="font-size:13px;">
                            <strong>Publicado por:</strong> ID <%= c.idUsuario() %> ·
                            <a href="<%= request.getContextPath()%>/UsuarioControl?accion=ver&idUsuario=<%= c.idUsuario() %>"
                               style="color:var(--primary);font-weight:600;text-decoration:none;">
                                Ver perfil
                            </a>
                        </div>

                        <!-- SOCIAL BUTTONS -->
                        <div class="social-row">
                            <button class="social-icon-btn" onclick="shareCampaign('facebook', <%= c.idcompania()%>)"><i class="bi bi-facebook"></i></button>
                            <button class="social-icon-btn" onclick="shareCampaign('instagram', <%= c.idcompania()%>)"><i class="bi bi-instagram"></i></button>
                            <button class="social-icon-btn" onclick="shareCampaign('x', <%= c.idcompania()%>)"><i class="bi bi-twitter"></i></button>
                        </div>

                        <!-- DONAR + VER DETALLES EN FILA -->
                        <div class="action-row">

                            <form action="donacionServlet" method="get">
                                <input type="hidden" name="accion" value="verDetalleCampana">

                                <input type="hidden" name="idcompania" value="<%= c.idcompania()%>">
                                <input type="hidden" name="idUsuario" value="<%= c.idUsuario()%>">
                                <input type="hidden" name="fechaPublicacion" value="<%= c.fechaPublicacion()%>">
                                <input type="hidden" name="titulo" value="<%= c.titulo()%>">
                                <input type="hidden" name="descripcion" value="<%= c.descripcion()%>">
                                <input type="hidden" name="monto" value="<%= c.monto()%>">
                                <input type="hidden" name="imagen" value="<%= c.imagenBase64()%>">


                                <button class="btn btn-primary" type="submit">
                                    <i class="bi bi-cash-coin"></i> Ver detalles
                                </button>
                            </form>

                            

                        </div>

                    </div>

                </article>

                <% } %>

            </section>

        </main>

        <script>
    const BASE_CTX = '<%= request.getContextPath() %>';

    function shareCampaign(network, idCampania) {
        const url = window.location.origin + BASE_CTX +
                '/CampaniaControl?accion=verPorId&idCampania=' + idCampania;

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
