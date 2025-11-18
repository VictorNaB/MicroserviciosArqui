<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Recuperar Contraseña</title>

<style>
    body {
        font-family: "Segoe UI", Arial, sans-serif;
        background-color: #f4f1fb;
        margin: 0;
        padding: 0;
        height: 100vh;
        overflow: hidden;
        display: flex;
        flex-direction: column;
    }

    /* NAVBAR */
    .navbar {
        width: 100%;
        padding: 12px 25px;
        background: #ffffff;
        display: flex;
        justify-content: space-between;
        align-items: center;
        border-bottom: 1px solid #ebe9f5;
    }

    .navbar-left {
        display: flex;
        align-items: center;
        gap: 8px;
        font-size: 18px;
        font-weight: 600;
        color: #1e293b;
    }

    .navbar-left img {
        width: 26px;
        opacity: 0.9;
    }

    .navbar a {
        text-decoration: none;
        font-weight: bold;
        padding: 8px 16px;
        border-radius: 6px;
        border: 1px solid #cdd5df;
        color: #1e293b;
        transition: 0.2s;
    }

    .navbar a:hover {
        background: #e8eef4;
    }

    /* CONTENEDOR CENTRAL */
    .container {
        flex: 1;
        display: flex;
        justify-content: center;
        align-items: flex-start; /* SUBE EL CONTENIDO */
        padding-top: 60px;       /* AJUSTE PRECISO */
    }

    /* TARJETA */
    .card {
        width: 420px;
        background: #fff;
        padding: 35px;
        border-radius: 14px;
        box-shadow: 0 6px 20px rgba(0,0,0,0.08);
        text-align: center;
    }

    h1 {
        font-size: 24px;
        margin-bottom: 5px;
        color: #1e293b;
    }

    p {
        color: #475569;
        margin-bottom: 18px;
    }

    input {
        width: 100%;
        padding: 12px;
        border-radius: 8px;
        border: 1px solid #cbd5e1;
        margin-top: 8px;
        margin-bottom: 18px;
        font-size: 14px;
    }

    button {
        width: 100%;
        background: #4f46e5;
        border: none;
        padding: 12px;
        border-radius: 8px;
        font-weight: bold;
        color: white;
        cursor: pointer;
        transition: 0.2s;
    }

    button:hover {
        background: #4338ca;
    }

    /* MENSAJES */
    .alert {
        color: green;
        margin-bottom: 10px;
        font-weight: bold;
    }

    .error {
        color: #b00020;
        margin-bottom: 10px;
        font-weight: bold;
    }
</style>

</head>
<body>

<!-- NAVBAR -->
<div class="navbar" style="padding: 12px 15px;">
    <div class="navbar-left">
        <img src="https://cdn-icons-png.flaticon.com/128/3010/3010989.png">
        Sueños Compartidos
    </div>

    <a href="login.jsp" style="margin-right: 20px;">Iniciar Sesión</a>
</div>


<!-- CONTENIDO -->
<div class="container">
    <div class="card">

        <img src="https://cdn-icons-png.flaticon.com/128/2100/2100936.png"
             width="70" style="opacity:0.9;margin-bottom:10px;">

        <h1>Recuperar Contraseña</h1>
        <p>Ingresa tu correo electrónico para restablecer tu contraseña</p>

        <%  
            String msg = (String) request.getAttribute("msg");
            String err = (String) request.getAttribute("error");

            if (msg != null) { %>
                <div class="alert"><%= msg %></div>
        <% }

            if (err != null) { %>
                <div class="error"><%= err %></div>
        <% } %>

        <form action="usuarioServlet" method="post">
            <input type="hidden" name="accion" value="recuperarClave">
            
            <label style="text-align:left;font-weight:600;color:#1e293b;">Email</label>
            <input type="email" name="correo" placeholder="Ingresar Email" required>

            <button type="submit">Recuperar clave</button>
        </form>

    </div>
</div>

</body>
</html>