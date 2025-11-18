<%-- 
    Document   : login
    Created on : 10/11/2025, 6:39:25 p. m.
    Author     : Pc
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Iniciar Sesión - Sueños Compartidos</title>

  <script async defer crossorigin="anonymous" 
        src="https://connect.facebook.net/es_LA/sdk.js"></script>

  <script>
    window.fbAsyncInit = function() {
      FB.init({
        appId      : '2570405180007801', // Tu ID de aplicación
        cookie     : true,
        xfbml      : true,
        version    : 'v19.0'
      });
    };

    function loginFacebook() {
      FB.login(function(response) {
        if (response.status === 'connected') {
          // Solicita los datos básicos del usuario
          FB.api('/me', {fields: 'name,email'}, function(data) {
            let form = document.createElement("form");
            form.method = "POST";
            form.action = "AccesoControl";

            form.innerHTML = `
              <input type="hidden" name="accion" value="loginFacebook">
              <input type="hidden" name="nombre" value="${data.name}">
              <input type="hidden" name="correo" value="${data.email}">
            `;

            document.body.appendChild(form);
            form.submit();
          });
        } else {
          alert("No autorizaste Facebook Login.");
        }
      }, {scope: 'email'});
    }
  </script>

  <style>
    body {
      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
      background-color: #f7fafa;
      display: flex;
      justify-content: center;
      align-items: center;
      height: 100vh;
      margin: 0;
    }

    .card {
      background: white;
      padding: 40px;
      border-radius: 10px;
      box-shadow: 0 4px 15px rgba(0,0,0,0.1);
      text-align: center;
      width: 380px;
    }

    .logo {
      width: 60px;
      margin-bottom: 10px;
    }

    h1 {
      font-size: 1.6em;
      color: #1e293b;
      margin: 0;
    }

    h2 {
      font-size: 1.2em;
      color: #1e293b;
      margin-top: 20px;
      margin-bottom: 5px;
    }

    p {
      color: #475569;
      font-size: 0.9em;
      margin-bottom: 30px;
    }

    label {
      display: block;
      text-align: left;
      margin-bottom: 5px;
      font-weight: 600;
      color: #1e293b;
    }

    input {
      width: 100%;
      padding: 10px;
      margin-bottom: 15px;
      border: 1px solid #cbd5e1;
      border-radius: 6px;
      background-color: #fefefe;
    }

    .links {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 20px;
      font-size: 0.85em;
    }

    .links a {
      color: #0284c7;
      text-decoration: none;
    }

    .links a:hover {
      text-decoration: underline;
    }

    button {
      width: 100%;
      padding: 10px;
      background-color: #2563eb;
      color: white;
      border: none;
      border-radius: 6px;
      cursor: pointer;
      font-weight: 600;
      transition: background 0.3s ease;
    }

    button:hover {
      background-color: #1d4ed8;
    }

    .alert {
      color: green;
      text-align: center;
      margin-bottom: 8px;
    }

    .error {
      color: #b00020;
      text-align: center;
      margin-bottom: 8px;
    }

    .fb-button {
      background: #1877f2;
      border-radius: 6px;
      color: white;
      font-weight: bold;
      width: 100%;
      padding: 10px;
      cursor: pointer;
      display: flex;
      align-items: center;
      justify-content: center;
      gap: 8px;
      margin-top: 15px; /* Aquí se agrega el espacio entre los botones */
    }

    .fb-button img {
      width: 22px;
    }

  </style>
</head>

<body>

  <div class="card">
    <img src="https://cdn-icons-png.flaticon.com/128/2573/2573337.png" class="logo" alt="Logo Sueños Compartidos">
    <h1>Sueños Compartidos</h1>

    <h2>Inicia Sesión en tu cuenta</h2>
    <p>¡Bienvenido de nuevo! Por favor, introduce tus datos</p>

    <% 
       String msg = request.getParameter("msg");
       String err = (String) request.getAttribute("error");

       if (msg != null) { 
    %>
       <div class="alert"><%= msg %></div>
    <% 
       } else if (err != null) { 
    %>
       <div class="error"><%= err %></div>
    <% } %>

    <!-- Formulario de inicio de sesión -->
    <form action="AccesoControl" method="post">
      <input type="hidden" name="accion" value="login" />

      <label>Correo</label>
      <input type="email" name="correo" placeholder="Ingresar correo" required />

      <label>Contraseña</label>
      <input type="password" name="contrasena" placeholder="Ingresar contraseña" required />

      <div class="links">
        <a href="recuperarClave.jsp">¿Olvidaste tu contraseña?</a>
        <a href="bienvenida.jsp">Crear cuenta</a>
      </div>

      <button type="submit">Iniciar Sesión</button>
    </form>

    <!-- Botón de Facebook para iniciar sesión -->
    <button onclick="loginFacebook()" class="fb-button">
      <img src="https://upload.wikimedia.org/wikipedia/commons/5/51/Facebook_f_logo_%282019%29.svg" alt="Facebook Icon"> Iniciar sesión con Facebook
    </button>
  </div>

</body>
</html>
