<%-- 
    Document   : panelAdmin
    Created on : 15/11/2025, 8:05:19 p. m.
    Author     : Pc
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="Modelo.Usuario" %>

<%
  Usuario u = (Usuario) session.getAttribute("usuario");
  if (u == null) { response.sendRedirect("login.jsp"); return; }
%>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8" />
<title>Panel Administrador</title>

<style>
    :root {
        --sidebar-bg: #E5E5EB;
        --sidebar-hover: #D8D8E0;
        --sidebar-active: #CFCFD8;
        --topbar-bg: #FFFFFF;
        --text-main: #1F2937;
        --text-muted: #6B7280;
        --primary: #7353F0;
        --primary-hover: #5F41D4;
        --border-soft: #E5E7EB;
        --radius: 12px;
    }

    body {
        margin: 0;
        font-family: system-ui, sans-serif;
        background: #F6F6F9;
    }

    .app-container {
        display: grid;
        grid-template-columns: 260px 1fr;
        min-height: 100vh;
    }

    /* SIDEBAR */
    .sidebar {
        background: var(--sidebar-bg);
        padding: 22px 18px;
        display: flex;
        flex-direction: column;
    }

    .sidebar-profile {
        display: flex;
        align-items: center;
        gap: 12px;
        margin-bottom: 35px;
    }

    .sidebar-profile img {
        width: 50px;
        height: 50px;
        border-radius: 50%;
        object-fit: cover;
    }

    .sidebar-profile .name {
        font-size: 15px;
        font-weight: 700;
        color: var(--text-main);
    }

    .sidebar-profile .location {
        font-size: 12px;
        color: var(--text-muted);
    }

    .sidebar-menu {
        display: flex;
        flex-direction: column;
        gap: 8px;
    }

    .sidebar-menu a {
        padding: 12px 14px;
        text-decoration: none;
        border-radius: var(--radius);
        color: var(--text-main);
        display: flex;
        align-items: center;
        gap: 10px;
        font-size: 15px;
        font-weight: 500;
    }

    .sidebar-menu a:hover {
        background: var(--sidebar-hover);
    }

    .sidebar-menu .active {
        background: var(--sidebar-active);
        font-weight: 700;
    }

    .logout-btn {
        margin-top: auto;
        background: white;
        border: 1px solid var(--text-muted);
        border-radius: var(--radius);
        padding: 12px;
        font-size: 15px;
        text-align: center;
        cursor: pointer;
        text-decoration: none;
        color: var(--text-main);
        font-weight: 600;
    }

    .logout-btn:hover {
        background: var(--sidebar-hover);
    }

    /* TOPBAR */
    .topbar {
        background: var(--topbar-bg);
        padding: 14px 24px;
        border-bottom: 1px solid var(--border-soft);
        display: flex;
        justify-content: space-between;
        align-items: center;
    }

    .brand {
        font-size: 20px;
        font-weight: 700;
    }

    .topbar-right {
        display: flex;
        align-items: center;
        gap: 20px;
    }

    .search-box {
        display: flex;
        align-items: center;
        gap: 10px;
        padding: 8px 12px;
        background: white;
        border-radius: 30px;
        border: 1px solid var(--border-soft);
        width: 260px;
    }

    .search-box input {
        border: none;
        outline: none;
        width: 100%;
    }

    .topbar-avatar img {
        width: 36px;
        height: 36px;
        border-radius: 50%;
    }

    /* CONTENT */
    .content {
        padding: 28px;
        text-align: center;
    }

    .welcome {
        font-size: 26px;
        font-weight: 700;
        margin-bottom: 10px;
        color: var(--text-main);
    }

    .role {
        font-size: 18px;
        color: var(--text-muted);
    }
</style>

</head>
<body>

<div class="app-container">

    <!-- SIDEBAR -->
    <aside class="sidebar">

        <div class="sidebar-profile">
            <img src="img/avatar_default.png">
            <div>
                <div class="name"><%= u.getNombreUsuario() %></div>
                <div class="location">Colombia - Bogotá</div>
            </div>
        </div>

        <nav class="sidebar-menu">

            <a href="panelAdmin.jsp" class="active">🏠 Inicio</a>
            <a href="verificarClave.jsp">🛠️ Actualizar datos</a>
            <a href="cambiarClave.jsp">🔒 Cambiar contraseña</a>

        
            <a href="usuarios.jsp">👥 Gestión de Usuarios</a>
            <a href="usuarios.jsp">👥 Listar Todo</a>
            <a href="donadores.jsp">❤️ Ver Donadores</a>
            <a href="adultos.jsp">👴 Adultos Mayores</a>
            <a href="configuracion.jsp">⚙️ Configuración</a>

        </nav>

        <form action="UsuarioControl" method="post" style="margin-top:auto;">
            <input type="hidden" name="accion" value="logout">
            <button type="submit" class="logout">🚪 Cerrar Sesión</button>
        </form>
    </aside>

    <!-- MAIN -->
    <main>

        <div class="topbar">
            <div class="brand">Sueños Compartidos</div>

            <div class="topbar-right">
                <div class="search-box">
                    🔍 <input type="text" placeholder="Buscar">
                </div>

                <div class="topbar-avatar">
                    <a href="perfil.jsp"><img src="img/avatar_default.png"></a>
                </div>
            </div>
        </div>

        <div class="content">
            <div class="welcome">Bienvenido, <%= u.getNombreUsuario() %></div>
            <div class="role">Rol: Administrador</div>
        </div>

    </main>

</div>

</body>
</html>
