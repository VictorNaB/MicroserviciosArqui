<%-- 
    Document   : VerCampania
    Created on : 15/11/2025, 5:17:07 p. m.
    Author     : Vector
--%>
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="modelo.CompaniaDTO"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Detalle de campaña - Sueños Compartidos</title>

    <!-- Iconos de Bootstrap (para botones de compartir) -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <style>
        :root{
            --bg-page:#f3f4f6;
            --card:#ffffff;
            --primary:#4f46e5;
            --primary-soft:#eef2ff;
            --text-main:#111827;
            --text-muted:#6b7280;
            --border-soft:#e5e7eb;
        }
        *{box-sizing:border-box;margin:0;padding:0;}

        body{
            font-family:system-ui,-apple-system,"Segoe UI",sans-serif;
            background:var(--bg-page);
            color:var(--text-main);
            min-height:100vh;
        }

        /* NAVBAR SUPERIOR */
        .navbar{
            height:60px;
            background:#ffffff;
            border-bottom:1px solid var(--border-soft);
            display:flex;
            align-items:center;
            justify-content:space-between;
            padding:0 32px;
            position:sticky;
            top:0;
            z-index:10;
        }
        .brand{
            display:flex;
            align-items:center;
            gap:8px;
            font-weight:700;
        }
        .brand-icon{
            width:24px;height:24px;
            border-radius:7px;
            background:linear-gradient(135deg,#7c5cff,#3ad7a6);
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

        /* CONTENIDO PRINCIPAL */
        .main{
            max-width:900px;
            margin:24px auto 40px;
            padding:0 24px;
        }

        .page-title h1{
            font-size:26px;
            margin-bottom:4px;
        }
        .page-title p{
            font-size:14px;
            color:var(--text-muted);
            margin-bottom:18px;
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

        /* TARJETA DE DETALLE */
        .card-detail{
            background:var(--card);
            border-radius:16px;
            padding:20px 22px 22px;
            border:1px solid var(--border-soft);
            display:grid;
            grid-template-columns:260px 1fr;
            gap:20px;
        }
        .camp-img-wrapper{
            width:100%;
            height:220px;
            border-radius:14px;
            overflow:hidden;
            background:#e5e7eb;
        }
        .camp-img-wrapper img{
            width:100%;
            height:100%;
            object-fit:cover;
        }

        .camp-title{
            font-size:22px;
            font-weight:700;
            margin-bottom:4px;
        }
        .camp-id{
            font-size:12px;
            color:var(--text-muted);
            margin-bottom:8px;
        }
        .camp-meta{
            font-size:13px;
            color:var(--text-muted);
            margin-bottom:10px;
        }
        .camp-description-label{
            font-size:13px;
            font-weight:600;
            margin-bottom:4px;
        }
        .camp-description{
            font-size:14px;
            margin-bottom:16px;
            white-space:pre-line;
        }

        .meta-row{
            font-size:13px;
            margin-bottom:8px;
        }
        .meta-row a{
            color:var(--primary);
            text-decoration:none;
            font-weight:500;
        }

        /* COMPARTIR */
        .social-share{
            display:flex;
            gap:8px;
            margin:10px 0 16px;
        }
        .social-icon-btn {
            border: none;
            background: #eef2ff;
            color: #374151;
            border-radius: 999px;
            width: 38px;
            height: 38px;
            display: inline-flex;
            align-items: center;
            justify-content: center;
            cursor: pointer;
            font-size: 18px;
        }
        .social-icon-btn:hover{
            background:#e0e7ff;
        }
        .social-icon-btn.facebook{color:#1877f2;}
        .social-icon-btn.instagram{color:#d946ef;}
        .social-icon-btn.x{color:#000000;}

        /* FORM DONACIÓN */
        .donation-block{
            margin-top:8px;
            padding-top:12px;
            border-top:1px solid var(--border-soft);
        }
        .donation-block h2{
            font-size:16px;
            margin-bottom:8px;
        }
        .form-row{
            display:grid;
            grid-template-columns:1fr 1fr;
            gap:10px;
            margin-top:8px;
        }
        .form-row label{
            font-size:12px;
            color:var(--text-muted);
            display:block;
            margin-bottom:4px;
        }
        .form-row input[type="number"],
        .form-row input[type="text"]{
            width:100%;
            padding:8px 10px;
            border-radius:8px;
            border:1px solid var(--border-soft);
            font-size:14px;
        }

        .form-actions{
            grid-column:1 / -1;
            display:flex;
            gap:8px;
            margin-top:10px;
        }
        .btn{
            border:none;
            border-radius:999px;
            padding:8px 16px;
            font-size:14px;
            font-weight:500;
            cursor:pointer;
            display:inline-flex;
            align-items:center;
            justify-content:center;
            text-decoration:none;
        }
        .btn-primary{
            background:var(--primary);
            color:#ffffff;
        }
        .btn-primary:hover{background:#4338ca;}
        .btn-secondary{
            background:#ffffff;
            border:1px solid var(--border-soft);
            color:var(--text-main);
        }

        .back-link{
            display:inline-flex;
            align-items:center;
            gap:6px;
            font-size:13px;
            margin-bottom:14px;
            color:var(--primary);
            text-decoration:none;
        }

        @media(max-width:800px){
            .card-detail{grid-template-columns:1fr;}
            .camp-img-wrapper{height:200px;}
        }
    </style>
</head>
<body>

<%
    CompaniaDTO campania = (CompaniaDTO) request.getAttribute("campania");
    Integer cod_usuario = (Integer) session.getAttribute("cod_usuario");
    if (cod_usuario == null) cod_usuario = -1;

    String mensaje = (String) request.getAttribute("mensaje");
    String error   = (String) request.getAttribute("error");
%>

<!-- CABECERA SUPERIOR -->
<header class="navbar">
    <div class="brand">
        <div class="brand-icon"></div>
        <span>Sueños Compartidos</span>
    </div>
    <nav class="nav-links">
        <a href="<%= request.getContextPath() %>/CampaniaControl?accion=campaniasDeUsuario&idUsuario=<%= cod_usuario %>&vista=home">
            Inicio
        </a>
        <a href="<%= request.getContextPath() %>/CampaniaControl?accion=listar" class="active">
            Explorar
        </a>
    </nav>
</header>

<main class="main">

    <div class="page-title">
        <a class="back-link"
           href="<%= request.getHeader("referer") != null ? request.getHeader("referer") : (request.getContextPath() + "/CampaniaControl?accion=listar") %>">
            ← Volver
        </a>
        <h1>Detalle de campaña</h1>
        <p>Consulta la información completa de esta campaña y apóyala con tu donación.</p>
    </div>

    <% if (mensaje != null) { %>
        <div class="msg ok"><%= mensaje %></div>
    <% } else if (error != null) { %>
        <div class="msg err"><%= error %></div>
    <% } %>

    <% if (campania == null) { %>
        <div class="msg err">
            No se encontró la campaña solicitada.
        </div>
    <% } else { %>

    <section class="card-detail">

        <!-- IMAGEN -->
        <div>
            <div class="camp-img-wrapper">
                <img src="<%= request.getContextPath() + "/" + campania.Imagen() %>" alt="Imagen campaña">
            </div>
        </div>

        <!-- INFORMACIÓN -->
        <div>
            <div class="camp-title"><%= campania.titulo() %></div>
            <div class="camp-id">Campaña #<%= campania.idcompania() %></div>

            <div class="camp-meta">
                Publicada el <strong><%= campania.fechaPublicacion() %></strong><br>
                Recaudado: <strong>$<%= campania.monto() %></strong>
            </div>

            <div class="meta-row">
                <strong>Publicado por:</strong>
                ID usuario <%= campania.idUsuario() %> ·
                <a href="<%= request.getContextPath() %>/UsuarioControl?accion=ver&idUsuario=<%= campania.idUsuario() %>">
                    Ver perfil
                </a>
            </div>

            <div class="camp-description-label">Descripción</div>
            <div class="camp-description"><%= campania.descripcion() %></div>

            <!-- COMPARTIR -->
            <div class="social-share">
                <button type="button"
                        class="social-icon-btn facebook"
                        onclick="shareCampaign('facebook', <%= campania.idcompania() %>)">
                    <i class="bi bi-facebook"></i>
                </button>

                <button type="button"
                        class="social-icon-btn instagram"
                        onclick="shareCampaign('instagram', <%= campania.idcompania() %>)">
                    <i class="bi bi-instagram"></i>
                </button>

                <button type="button"
                        class="social-icon-btn x"
                        onclick="shareCampaign('x', <%= campania.idcompania() %>)">
                    <i class="bi bi-twitter"></i>
                </button>
            </div>

            <!-- BLOQUE DE DONACIÓN -->
            <div class="donation-block">
                <h2>Realizar una donación</h2>
                <form action="<%= request.getContextPath() %>/DonacionControl" method="POST">
                    <input type="hidden" name="accion" value="donar">
                    <input type="hidden" name="idCampania" value="<%= campania.idcompania() %>">

                    <div class="form-row">
                        <div>
                            <label>Monto a donar (USD)</label>
                            <input type="number" name="monto" step="0.01" min="1" required>
                        </div>
                        <div>
                            <label>Nota (opcional)</label>
                            <input type="text" name="nota" placeholder="Un mensaje para la campaña">
                        </div>

                        <div class="form-actions">
                            <button type="submit" class="btn btn-primary">Donar</button>
                        </div>
                    </div>
                </form>
            </div>

        </div>
    </section>

    <% } %>
</main>

<script>
    // base del contexto para armar la URL pública de la campaña
    const BASE_CTX = '<%= request.getContextPath() %>';

    function shareCampaign(network, idCampania) {
        const url = window.location.origin + BASE_CTX +
            '/CampaniaControl?accion=verPorId&idCampania=' + idCampania;
        let shareUrl = '';

        if (network === 'facebook') {
            shareUrl = 'https://www.facebook.com/sharer/sharer.php?u=' +
                encodeURIComponent(url);
        } else if (network === 'x') {
            shareUrl = 'https://twitter.com/intent/tweet?url=' +
                encodeURIComponent(url) +
                '&text=' + encodeURIComponent('Mira esta campaña en Sueños Compartidos');
        } else if (network === 'instagram') {
            alert(
                'Instagram no permite compartir directamente desde la web.\n\n' +
                'Copia este enlace y pégalo en tu historia o publicación:\n\n' + url
            );
            return;
        }

        if (shareUrl) {
            window.open(shareUrl, '_blank', 'noopener,noreferrer');
        }
    }
</script>

</body>
</html>
