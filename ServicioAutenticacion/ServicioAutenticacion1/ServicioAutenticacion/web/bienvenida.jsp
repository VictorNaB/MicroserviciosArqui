<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Bienvenido a Sueños Compartidos</title>
    <style>
        body {
            background-color: #f7fafa;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }

        .container {
            text-align: center;
        }

        h1 {
            font-size: 2em;
            color: #1e293b;
            margin-bottom: 10px;
        }

        p {
            color: #475569;
            margin-bottom: 40px;
        }

        .options {
            display: flex;
            justify-content: center;
            gap: 50px;
            margin-bottom: 30px;
        }

        .option {
            text-align: center;
            cursor: pointer;
            transition: transform 0.2s ease;
        }

        .option:hover {
            transform: scale(1.05);
        }

        .option img {
            width: 60px;
            height: 60px;
            margin-bottom: 10px;
        }

        .option span {
            display: block;
            font-weight: 600;
            color: #1e293b;
        }

        a {
            text-decoration: none;
            color: #0284c7;
            font-size: 0.9em;
        }

        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Bienvenido a Sueños</h1>
        <h1>Compartidos</h1>
        <p>Para comenzar, por favor dinos quién eres.</p>

        <div class="options">
            <div class="option" onclick="window.location.href='registro.jsp'">
                <img src="https://cdn-icons-png.flaticon.com/128/14406/14406994.png" alt="Adulto Mayor">
                <span>Soy un adulto mayor</span>
            </div>
            <div class="option" onclick="window.location.href='registroDonador.jsp'">
                <img src="https://cdn-icons-png.flaticon.com/128/2805/2805734.png" alt="Donador">
                <span>Quiero ser un donador</span>
            </div>
        </div>

        <a href="login.jsp">¿Ya tienes una cuenta? Inicia Sesión</a>
    </div>
</body>
</html>
