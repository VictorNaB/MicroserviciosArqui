<%-- 
    Document   : recuperarClave
    Created on : 10/11/2025, 7:05:32 p. m.
    Author     : Pc
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Recuperar contraseña</title>
  <style>
    body{font-family:Arial;background:#f4f6f8;}
    .card{width:420px;margin:40px auto;background:white;padding:20px;border-radius:8px;box-shadow:0 6px 18px rgba(0,0,0,0.06);}
    input{width:100%;margin:8px 0;padding:8px;border-radius:6px;border:1px solid #ccc;}
    button{background:#2b6ed5;color:white;border:none;padding:10px;border-radius:6px;width:100%;cursor:pointer;}
    .alert{color:green;text-align:center;}
  </style>
</head>
<body>
  <div class="card">
    <h2>Recuperar contraseña</h2>

    <% String msg = request.getParameter("msg");
       String err = (String) request.getAttribute("error");
       if (msg != null) { %><div class="alert"><%= msg %></div><% }
       if (err != null) { %><div class="error"><%= err %></div><% } %>

    <form action="UsuarioControl" method="post">
      <input type="hidden" name="accion" value="recuperarClave" />
      <input type="email" name="correo" placeholder="Correo registrado" required />
      <label><input type="radio" name="metodo" value="correo" checked /> Enviar por correo</label>
      <label><input type="radio" name="metodo" value="sms" /> Enviar por SMS</label>
      <button type="submit">Enviar</button>
    </form>

    <p style="margin-top:10px"><a href="login.jsp">Volver al login</a></p>
  </div>
</body>
</html>
