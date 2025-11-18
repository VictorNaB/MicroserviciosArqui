<%-- 
    Document   : registroExitoso
    Created on : 12/11/2025, 10:14:00 a. m.
    Author     : Pc
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Registro Exitoso - Sueños Compartidos</title>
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
      padding: 50px 60px;
      border-radius: 10px;
      box-shadow: 0 4px 15px rgba(0,0,0,0.1);
      width: 450px;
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
      margin-bottom: 40px;
    }

    .progress-fill {
      width: 100%;
      height: 100%;
      background-color: #2563eb;
    }

    h1 {
      font-size: 1.8em;
      color: #1e293b;
      margin-bottom: 20px;
    }

    p {
      color: #475569;
      font-size: 0.95em;
      margin-bottom: 40px;
      line-height: 1.5em;
    }

    button {
      padding: 10px 20px;
      background-color: #2563eb;
      color: white;
      border: none;
      border-radius: 6px;
      cursor: pointer;
      font-weight: 600;
      transition: background 0.3s ease;
      font-size: 0.95em;
    }

    button:hover {
      background-color: #1d4ed8;
    }

    .btn-container {
      text-align: center;
    }

  </style>
</head>
<body>
  <div class="card">
    <div class="progress">Paso 3 de 3</div>
    <div class="progress-bar"><div class="progress-fill"></div></div>

    <h1>¡Felicitaciones! Tu cuenta ha sido creada.</h1>
    <p>Te damos la bienvenida a una comunidad donde los sueños se hacen realidad.  
       Estamos muy contentos de tenerte con nosotros.</p>

    <div class="btn-container">
      <form action="login.jsp" method="get">
        <button type="submit">Iniciar Sesión</button>
      </form>
    </div>
  </div>
</body>
</html>
