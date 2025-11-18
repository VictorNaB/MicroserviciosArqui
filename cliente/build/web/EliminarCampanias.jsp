<%-- 
    Document   : EliminarCampanias
    Created on : 14/11/2025, 10:53:09 p. m.
    Author     : Vector
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="modelo.CompaniaDTO"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Eliminar Campañas - Sueños Compartidos</title>
    <style>
        :root{
            --bg-page:#e5e7eb;
            --shell:#f9fafb;
            --card:#ffffff;
            --border:#e5e7eb;
            --primary:#4f46e5;
            --danger:#dc2626;
            --text-main:#111827;
            --text-muted:#6b7280;
        }
        *{box-sizing:border-box;margin:0;padding:0;}

        body{
            font-family:system-ui,-apple-system,"Segoe UI",sans-serif;
            background:var(--bg-page);
            min-height:100vh;
        }

        /* Barra superior */
        .navbar{
            height:54px;
            background:#111827;
            color:#f9fafb;
            display:flex;
            align-items:center;
            justify-content:space-between;
            padding:0 24px;
        }
        .nav-left{
            display:flex;align-items:center;gap:8px;font-weight:600;
        }
        .nav-left span.icon{
            width:18px;height:18px;border-radius:4px;
            background:linear-gradient(135deg,#7c5cff,#3ad7a6);
            display:inline-block;
        }
        .nav-right a{
            font-size:13px;
            color:#e5e7eb;
            text-decoration:none;
            margin-left:16px;
        }
        .nav-right a:hover{color:#ffffff;}

        /* Contenedor central */
        .page{
            max-width:1100px;
            margin:24px auto 40px;
            background:var(--shell);
            border-radius:18px;
            box-shadow:0 18px 40px rgba(15,23,42,.25);
            border:1px solid #111827;
            padding:26px 32px 28px;
        }

        .page h1{
            font-size:24px;
            margin-bottom:8px;
            color:var(--text-main);
        }
        .page p{
            font-size:14px;
            color:var(--text-muted);
            margin-bottom:18px;
        }

        .msg{
            padding:10px 12px;
            border-radius:10px;
            font-size:13px;
            margin-bottom:14px;
        }
        .msg.ok{
            background:#ecfdf3;border:1px solid #bbf7d0;color:#166534;
        }
        .msg.err{
            background:#fef2f2;border:1px solid #fecaca;color:#b91c1c;
        }

        /* Tabla */
        .table-wrapper{
            background:var(--card);
            border-radius:14px;
            border:1px solid var(--border);
            overflow:hidden;
            margin-top:10px;
            margin-bottom:18px;
        }
        table{
            width:100%;
            border-collapse:collapse;
            font-size:13px;
        }
        thead{
            background:#f3f4f6;
        }
        th, td{
            padding:10px 14px;
            text-align:left;
        }
        th{
            font-weight:600;
            color:var(--text-muted);
            font-size:12px;
            border-bottom:1px solid var(--border);
        }
        tbody tr:nth-child(odd){
            background:#ffffff;
        }
        tbody tr:nth-child(even){
            background:#f9fafb;
        }

        .cell-title{
            display:flex;
            align-items:center;
            gap:10px;
        }
        .file-icon{
            width:26px;height:26px;border-radius:8px;
            border:1px solid #e5e7eb;
            display:flex;align-items:center;justify-content:center;
            font-size:14px;color:#6b7280;
            background:#ffffff;
        }
        .status-tag{
            display:inline-flex;
            padding:4px 8px;
            border-radius:999px;
            font-size:11px;
            background:#dcfce7;
            color:#166534;
        }

        .btn{
            border-radius:999px;
            border:none;
            padding:8px 18px;
            font-size:13px;
            font-weight:500;
            cursor:pointer;
        }
        .btn-danger{
            background:var(--danger);
            color:#ffffff;
        }
        .btn-secondary{
            background:#ffffff;
            color:var(--text-main);
            border:1px solid var(--border);
        }

        @media(max-width:800px){
            .page{padding:18px;}
            th,td{padding:8px;}
        }
    </style>
</head>
<body>

<%
    List<CompaniaDTO> campanias = (List<CompaniaDTO>) request.getAttribute("campanias");
    if (campanias == null) campanias = java.util.Collections.emptyList();
%>

<header class="navbar">
    <div class="nav-left">
        <span class="icon"></span>
        <span>Sueños Compartidos</span>
    </div>
    <div class="nav-right">
        <a href="<%= request.getContextPath() %>/campaniaServlet?accion=campaniasDeUsuario&idUsuario=${sessionScope.cod_usuario}">
            Inicio</a>
    </div>
</header>

<div class="page">
    <h1>Eliminar Campañas</h1>
    <p>Selecciona campañas para eliminar de forma permanente. Esta acción no se puede deshacer.</p>

    <% String mensaje = (String) request.getAttribute("mensaje");
       String error   = (String) request.getAttribute("error");
       if (mensaje != null) { %>
        <div class="msg ok"><%= mensaje %></div>
    <% } if (error != null) { %>
        <div class="msg err"><%= error %></div>
    <% } %>

    <h3 style="font-size:15px;margin-bottom:6px;">Seleccionar campañas para eliminar</h3>

    <div class="table-wrapper">
        <table>
            <thead>
            <tr>
               
                <th>Nombre de la campaña</th>
                <th>Estado</th>
                <th>F. Publicación</th>
                <th>Acciones</th>
            </tr>
            </thead>

            <tbody>
            <% if (campanias.isEmpty()) { %>
                <tr>
                    <td colspan="5" style="text-align:center; padding:18px;">
                        No hay campañas disponibles para eliminar.
                    </td>
                </tr>
            <% } else {
                   for (CompaniaDTO c : campanias) { %>

                <tr>
                    <td>
                        <div class="cell-title">
                            <div class="file-icon">📄</div>
                            <span><%= c.titulo() %></span>
                        </div>
                    </td>

                    <td>
                        <span class="status-tag">Activa</span>
                    </td>

                    <td><%= c.fechaPublicacion() %></td>

                    <td>
                        <form action="<%= request.getContextPath() %>/campaniaServlet" method="POST">
                            <input type="hidden" name="accion" value="eliminar">
                            <input type="hidden" name="idCampania" value="<%= c.idcompania() %>">
                            <input type="hidden" name="idUsuario" value="<%= session.getAttribute("cod_usuario") %>">
                            <button type="submit" class="btn btn-danger">Eliminar</button>
                        </form>
                    </td>
                </tr>

            <% } } %>
            </tbody>
        </table>
    </div>
</div>

</body>
</html>
