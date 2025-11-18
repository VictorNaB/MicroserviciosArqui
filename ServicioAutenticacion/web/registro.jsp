<%-- 
    Document   : registro
    Created on : 10/11/2025, 6:40:17 p. m.
    Author     : Pc
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Registro - Sueños Compartidos</title>
  <style>
    body {
      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
      background-color: #f7fafa;
      display: flex;
      justify-content: center;
      align-items: center;
      min-height: 100vh;
      margin: 0;
    }

    .card {
      background: white;
      padding: 40px 50px;
      border-radius: 10px;
      box-shadow: 0 4px 15px rgba(0,0,0,0.1);
      width: 420px;
      text-align: center;
    }

    .progress {
      text-align: left;
      font-size: 0.9em;
      color: #475569;
      margin-bottom: 8px;
    }

    .progress-bar {
      height: 4px;
      width: 100%;
      background-color: #e2e8f0;
      border-radius: 5px;
      overflow: hidden;
      margin-bottom: 20px;
    }

    .progress-fill {
      width: 66%;
      height: 100%;
      background-color: #2563eb;
    }

    h1 {
      font-size: 1.8em;
      color: #1e293b;
      margin-bottom: 25px;
    }

    input, select {
      width: 100%;
      padding: 10px;
      margin-bottom: 15px;
      border: 1px solid #cbd5e1;
      border-radius: 6px;
      background-color: #fefefe;
      font-size: 0.95em;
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
      margin-top: 5px;
      transition: background 0.3s ease;
    }

    button:hover {
      background-color: #1d4ed8;
    }

    .alert { color: green; margin-bottom: 10px; }
    .error { color: #b00020; margin-bottom: 10px; }
  </style>
</head>

<body>
  <div class="card">

    <div class="progress">Paso 2 de 3</div>
    <div class="progress-bar"><div class="progress-fill"></div></div>

    <h1>Crea tu cuenta - Adulto Mayor</h1>

    <% 
       String msg = request.getParameter("msg");
       String err = (String) request.getAttribute("error");
    %>

    <% if (msg != null) { %>
      <div class="alert"><%= msg %></div>
    <% } %>

    <% if (err != null) { %>
      <div class="error"><%= err %></div>
    <% } %>

    <form action="UsuarioControl" method="post">

      <input type="hidden" name="accion" value="registrar" />
      <input type="hidden" name="tipoUsuario" value="adulto" />

      <select name="idTipoDocumento" required>
        <option value="">Seleccione tipo de documento</option>
        <option value="1">Cédula de ciudadanía</option>
        <option value="2">Pasaporte</option>
        <option value="3">Visa</option>
        <option value="4">Cédula de extranjería</option>
        <option value="5">NIT</option>
      </select>

      <input type="text" name="documento" placeholder="Número de documento" required />

      <input type="text" name="nombre" placeholder="Nombre Completo" required />
      <input type="text" name="apellidos" placeholder="Apellidos" required />

      <select name="genero" required>
        <option value="">Género</option>
        <option value="M">Masculino</option>
        <option value="F">Femenino</option>
      </select>

      <input type="date" name="fechaNacimiento" required />

      <select name="idTipoTelefono" required>
        <option value="">Seleccione tipo de teléfono</option>
        <option value="1">Celular</option>
        <option value="2">Teléfono fijo</option>
        <option value="3">Oficina</option>
        <option value="4">Residencial</option>
        <option value="5">Fax</option>
        <option value="6">Otro</option>
      </select>

      <input type="text" name="telefono" placeholder="Teléfono" required />
      <input type="email" name="correo" placeholder="Correo electrónico" required />
      <input type="password" name="clave" placeholder="Contraseña" required />

      <button type="submit">Registrar</button>
    </form>

    <p style="margin-top:15px;">
      <a href="login.jsp">Volver al inicio de sesión</a>
    </p>

  </div>
</body>
</html>
