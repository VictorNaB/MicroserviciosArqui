<%-- 
    Document   : ListarCampañasinlogin
    Created on : 14/11/2025, 8:21:22 p. m.
    Author     : Vector
--%>

<%@page import="java.util.List"%>
<%@page import="modelo.CompaniaDTO"%>
<%@page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Todas las campañas - Sueños Compartidos</title>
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
            max-width:1100px;
            margin:24px auto 40px;
            padding:0 24px;
        }

        .page-header{
            display:flex;
            justify-content:space-between;
            align-items:flex-end;
            gap:12px;
            margin-bottom:18px;
        }
        .page-title h1{
            font-size:26px;
            margin-bottom:4px;
        }
        .page-title p{
            font-size:14px;
            color:var(--text-muted);
        }

        .search-bar{
            display:flex;
            gap:8px;
            align-items:center;
        }
        .search-input{
            padding:8px 12px;
            border-radius:999px;
            border:1px solid var(--border-soft);
            background:#ffffff;
            font-size:14px;
            min-width:220px;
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

        .chip{
            display:inline-flex;
            align-items:center;
            padding:6px 10px;
            border-radius:999px;
            background:var(--primary-soft);
            color:var(--primary);
            font-size:12px;
            margin-bottom:14px;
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

        /* TARJETAS DE CAMPAÑA */
        .lista{
            display:flex;
            flex-direction:column;
            gap:16px;
        }
        .card{
            background:var(--card);
            border-radius:14px;
            padding:18px 20px;
            border:1px solid var(--border-soft);
            display:grid;
            grid-template-columns:180px 1fr;
            gap:18px;
        }
        .camp-img-wrapper{
            width:100%;
            height:140px;
            border-radius:12px;
            overflow:hidden;
            background:#e5e7eb;
        }
        .camp-img-wrapper img{
            width:100%;
            height:100%;
            object-fit:cover;
        }
        .camp-title{font-size:18px;font-weight:600;margin-bottom:4px;}
        .camp-id{font-size:12px;color:var(--text-muted);}

        .camp-meta{
            font-size:13px;
            color:var(--text-muted);
            margin:4px 0 10px;
        }
        .camp-description{
            font-size:14px;
            margin-bottom:12px;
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
            margin-top:8px;
        }
        .btn-secondary{
            background:#ffffff;
            border:1px solid var(--border-soft);
            color:var(--text-main);
        }

        .no-campaigns{
            font-size:14px;
            color:var(--text-muted);
        }

        @media(max-width:800px){
            .card{grid-template-columns:1fr;}
            .camp-img-wrapper{height:160px;}
            .page-header{flex-direction:column;align-items:flex-start;}
        }
    </style>
</head>
<body>

<%
    List<CompaniaDTO> campanias = (List<CompaniaDTO>) request.getAttribute("campanias");
    if (campanias == null) campanias = java.util.Collections.emptyList();
%>

<!-- CABECERA SUPERIOR -->
<header class="navbar">
    <div class="brand">
        <div class="brand-icon"></div>
        <span>Sueños Compartidos</span>
    </div>
    <nav class="nav-links">
        <a href="home.jsp">Inicio</a>
    </nav>
</header>

<main class="main">
    <div class="page-header">
        <div class="page-title">
            <h1>Todas las campañas</h1>
            <p>Explora las campañas disponibles y realiza donaciones a los sueños que quieras apoyar.</p>
        </div>

        <!-- Buscador (usa acción buscar del servlet) -->
        <form class="search-bar" action="<%= request.getContextPath() %>/CampaniaControl" method="GET">
            <input type="hidden" name="accion" value="buscar">
            <input type="hidden" name="vista" value="buscarSinSesion">

            <input class="search-input" type="text" name="titulo" placeholder="Buscar por título...">
            <button type="submit" class="btn btn-primary">Buscar</button>
        </form>

    </div>

    <span class="chip">Total de campañas: <%= campanias.size() %></span>

    <%
        String mensaje = (String) request.getAttribute("mensaje");
        String error   = (String) request.getAttribute("error");
        if (mensaje != null) {
    %>
        <div class="msg ok"><%= mensaje %></div>
    <% } if (error != null) { %>
        <div class="msg err"><%= error %></div>
    <% } %>

    <% if (campanias.isEmpty()) { %>
        <p class="no-campaigns">No hay campañas registradas.</p>
    <% } else { %>

    <section class="lista">
        <% for (CompaniaDTO c : campanias) { %>
            <article class="card">

                <!-- IMAGEN -->
                <div class="camp-img-wrapper">
                    <img src="<%= request.getContextPath() + "/" + c.Imagen() %>" alt="Imagen campaña">
                </div>

                <!-- INFORMACIÓN -->
                <div>
                    <div class="camp-title"><%= c.titulo() %></div>
                    <div class="camp-id">Campaña #<%= c.idcompania() %></div>

                    <div class="camp-meta">
                        Publicada el <strong><%= c.fechaPublicacion() %></strong> ·
                        Monto meta: <strong>$<%= c.monto() %></strong>
                    </div>

                    <p class="camp-description"><%= c.descripcion() %></p>

                    

                
                            

                        </div>
                    </form>
                </div>
            </article>
        <% } %>
    </section>

    <% } %>
</main>

</body>
</html>
