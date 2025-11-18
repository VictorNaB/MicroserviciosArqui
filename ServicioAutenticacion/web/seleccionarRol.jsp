<%-- 
    Document   : seleccionarRol
    Created on : 15/11/2025, 10:24:10 a. m.
    Author     : Pc
--%>

<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Seleccionar Rol</title>

  <style>
    body {
      font-family: Arial, sans-serif;
      background: #f0f4f8;
      display: flex;
      justify-content: center;
      align-items: center;
      height: 100vh;
    }

    .card {
      background: white;
      padding: 35px;
      border-radius: 10px;
      width: 350px;
      text-align: center;
      box-shadow: 0 4px 12px rgba(0,0,0,0.1);
    }

    button {
      width: 100%;
      margin: 10px 0;
      padding: 12px;
      background: #2563eb;
      border: none;
      color: white;
      font-size: 16px;
      border-radius: 6px;
      cursor: pointer;
    }

    button:hover {
      background: #1d4ed8;
    }
  </style>
</head>

<body>

  <div class="card">
    <h2>Selecciona tu Rol</h2>
    <p>Debes elegir un rol para completar tu registro.</p>

    <form action="AccesoControl" method="post">
      <input type="hidden" name="accion" value="registrarFacebookRol" />
      <input type="hidden" name="correo" value="<%= request.getAttribute("correo") %>" />
      <input type="hidden" name="nombre" value="<%= request.getAttribute("nombre") %>" />

      <button name="rol" value="3">Adulto Mayor</button>
      <button name="rol" value="4">Donador</button>
    </form>
  </div>

</body>
</html>
