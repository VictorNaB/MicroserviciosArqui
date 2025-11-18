<%@page import="modelo.UsuarioDTO"%>
<%@page import="modelo.CompaniaDTO"%>
<!DOCTYPE html>
<%
    CompaniaDTO campania = (CompaniaDTO) request.getAttribute("campania");
    UsuarioDTO usu = (UsuarioDTO) session.getAttribute("usuario");
%>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <title>Registrar Donación - Sueños Compartidos</title>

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

            body {
                margin: 0;
                font-family: system-ui, sans-serif;
                background: var(--bg-app);
            }

            .app-shell {
                display: flex;
                min-height: 100vh;
            }

            .sidebar {
                width: 260px;
                background: var(--bg-sidebar);
                padding: 20px;
                display: flex;
                flex-direction: column;
            }

            .sidebar-profile {
                display: flex;
                align-items: center;
                gap: 10px;
                margin-bottom: 24px;
            }

            .sidebar-profile-avatar img {
                width: 42px;
                height: 42px;
                border-radius: 50%;
            }

            .sidebar-profile-name {
                font-size: 13px;
                font-weight: bold;
            }

            .sidebar-menu a {
                text-decoration: none;
                color: var(--text-main);
                padding: 8px;
                border-radius: 8px;
                display: flex;
                gap: 6px;
                margin-bottom: 4px;
            }

            .sidebar-menu a.active {
                background: var(--primary);
                color: white;
            }

            .btn-logout {
                display: inline-block;
                background: #111827;
                color: white;
                padding: 8px;
                border-radius: 8px;
                text-decoration: none;
                margin-top: auto;
            }

            .main {
                flex: 1;
                background: var(--bg-shell);
            }

            .topbar {
                background: white;
                padding: 12px 26px;
                border-bottom: 1px solid var(--border-soft);
                display: flex;
                justify-content: space-between;
            }

            .content {
                padding: 24px;
            }

            .card {
                background: var(--bg-card);
                padding: 20px;
                border-radius: 16px;
                box-shadow: 0 10px 30px rgba(15,23,42,0.06);
            }

            .form-row {
                display: flex;
                gap: 12px;
            }

            .form-group {
                flex: 1;
                margin-bottom: 12px;
            }

            .form-group label {
                font-size: 12px;
                color: var(--text-muted);
            }

            .form-group input,
            .form-group select,
            .form-group textarea {
                width: 100%;
                padding: 8px;
                border-radius: 10px;
                border: 1px solid var(--border-soft);
                margin-top: 4px;
            }

            .btn-primary {
                padding: 10px 18px;
                background: var(--primary);
                color: white;
                border-radius: 999px;
                text-decoration: none;
            }

            .btn-secondary {
                padding: 8px 14px;
                background: var(--primary-soft);
                color: var(--primary);
                border-radius: 999px;
                margin-left: 8px;
                text-decoration: none;
            }
        </style>

    </head>
    <body>

        <div class="app-shell">

            <!-- MAIN -->
            <div class="main">
                <header class="topbar">
                    <div class="topbar-title">Sueños Compartidos - Donaciones</div>
                    <div class="avatar">
                        <img src="../img/avatar_default.png" alt="perfil" style="width:36px;height:36px;border-radius:50%;">
                    </div>
                </header>

                <div class="content">

                    <div class="card">

                        <h2 style="margin-top:0;">Registrar nueva donación</h2>
                        <p class="text-muted">Completa los datos para apoyar una campaña.</p>

                        <form action="donacionServlet" method="post">
                            <input type="hidden" name="accion" value="registrar">
                            
                            <input type="hidden" name="idCampania" value="${campania.idcompania()}">
                            <input type="hidden" name="idUsuario" value="${usu.idUsuario()}">
                            
                            
                            

                            <div class="form-row">
                                <div class="form-group">
                                    <label>campaña</label>
                                    <h1><%= campania.titulo()%></h1>
                                    <input type="hidden" name="idCampania" value="<%= campania.idcompania() %>">
                                </div>

                                <div class="form-group">
                                    <label>Tipo de donación</label>
                                    <select name="idTipoDonacion" required>
                                        <option value="1">Especie</option>
                                        <option value="2">Efectivo</option>
                                    </select>
                                </div>
                            </div>

                            <div class="form-row">
                                <div class="form-group">
                                    <label>Valor donado</label>
                                    <input type="number" name="valor" required>
                                </div>

                                <div class="form-group">
                                    <label>Método de pago</label>
                                    <select name="metodoPago">
                                        <option value="">-- No guardar --</option>
                                        <option value="1">Efectivo</option>
                                        <option value="2">Transferencia bancaria</option>
                                        <option value="3">Tarjeta de crédito</option>
                                        <option value="4">Tarjeta débito</option>
                                        <option value="5">Nequi</option>
                                        <option value="6">Daviplata</option>
                                        <option value="7">PayPal</option>
                                    </select>
                                </div>
                            </div>

                            <div class="form-group">
                                <label>Descripción</label>
                                <textarea name="descripcion" placeholder="Comentario opcional"></textarea>
                            </div>

                            <div class="form-group">
                                <label><input type="checkbox" name="esAnonimo"> Donar de forma anónima</label>
                            </div>

                            <div class="form-group">
                                <label><input type="checkbox" name="guardarMetodo"> Guardar método como predeterminado</label>
                            </div>

                            <button type="submit" class="btn-primary">Registrar donación</button>
                             <a href="<%= request.getContextPath() %>/campaniaServlet?accion=listar2" class="btn-secondary">Cancelar</a>

                        </form>


                    </div>

                </div>
            </div>
        </div>

    </body>
</html>
