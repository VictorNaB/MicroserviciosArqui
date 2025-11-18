<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Sueños Compartidos - Inicio</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <style>
        :root {
            --bg-page:#f3f4f6;
            --bg-soft:#f5f5f9;
            --primary:#2563eb;
            --primary-dark:#1d4ed8;
            --accent:#f97316;
            --text:#0f172a;
            --muted:#6b7280;
            --card:#ffffff;
            --border:#e5e7eb;
        }

        *{box-sizing:border-box;margin:0;padding:0;}

        body{
            font-family: system-ui,-apple-system,"Segoe UI",sans-serif;
            background:var(--bg-page);
            color:var(--text);
        }

        .layout{
            min-height:100vh;
            display:flex;
            flex-direction:column;
        }

        /* NAVBAR */
        .navbar{
            background:#ffffff;
            border-bottom:1px solid #e5e7eb;
            padding:10px 32px;
            display:flex;
            align-items:center;
            justify-content:space-between;
            position:sticky;
            top:0;
            z-index:20;
        }
        .brand{
            display:flex;
            align-items:center;
            gap:10px;
            font-weight:700;
            font-size:18px;
        }
        .brand-logo{
            width:30px;height:30px;
            border-radius:8px;
            background:var(--primary);
            display:flex;
            align-items:center;
            justify-content:center;
            color:#fff;
            font-size:18px;
        }
        .nav-actions{
            display:flex;
            gap:10px;
        }
        .btn{
            border-radius:999px;
            padding:8px 18px;
            border:1px solid transparent;
            font-size:14px;
            cursor:pointer;
            text-decoration:none;
            display:inline-flex;
            align-items:center;
            justify-content:center;
            transition:.18s ease;
        }
        .btn-outline{
            background:#ffffff;
            color:var(--text);
            border-color:var(--border);
        }
        .btn-outline:hover{
            background:var(--bg-soft);
        }
        .btn-primary{
            background:var(--primary);
            color:#ffffff;
        }
        .btn-primary:hover{
            background:var(--primary-dark);
        }

        /* CONTENIDO */
        main{
            flex:1;
        }
        .max-w{
            max-width:1200px;
            margin:0 auto;
            padding:32px 24px 40px;
        }

        /* HERO */
        .hero{
            display:grid;
            grid-template-columns:1.2fr 0.9fr;
            gap:40px;
            align-items:center;
            padding:28px 24px 50px;
            background:#ffffff;
            border-radius:20px;
            box-shadow:0 24px 50px rgba(15,23,42,0.08);
            margin-bottom:40px;
        }
        .hero-kicker{
            font-size:13px;
            font-weight:600;
            text-transform:uppercase;
            letter-spacing:.08em;
            color:var(--primary);
            margin-bottom:10px;
        }
        .hero h1{
            font-size:36px;
            line-height:1.1;
            margin-bottom:14px;
        }
        .hero p{
            font-size:15px;
            color:var(--muted);
            max-width:46rem;
        }
        .hero-actions{
            margin-top:22px;
            display:flex;
            flex-wrap:wrap;
            gap:12px;
        }

        /* TARJETA DONACIONES */
        .summary-card{
            width:100%;
            max-width:320px;
            height:210px;
            border-radius:22px;
            background:radial-gradient(circle at 0% 0%, #ffedd5, transparent 55%),
                       linear-gradient(135deg, #111827, var(--accent));
            color:#f9fafb;
            padding:22px 20px;
            display:flex;
            flex-direction:column;
            justify-content:space-between;
            margin-left:auto;
        }
        .summary-chip{
            font-size:12px;
            padding:4px 10px;
            border-radius:999px;
            background:rgba(15,23,42,0.65);
            display:inline-flex;
            align-items:center;
            gap:6px;
        }
        .summary-amount{
            font-size:26px;
            font-weight:700;
            margin-top:6px;
        }
        .summary-footer{
            font-size:12px;
            opacity:.9;
        }

        /* SECCIÓN FEATURES */
        .features-wrap{
            margin-top:32px;
            padding:32px 0 10px;
        }
        .features-wrap h2{
            font-size:24px;
            text-align:center;
            margin-bottom:6px;
        }
        .features-wrap p{
            font-size:14px;
            color:var(--muted);
            text-align:center;
            margin-bottom:24px;
        }
        .features-grid{
            display:grid;
            gap:18px;
            grid-template-columns:repeat(3, minmax(0,1fr));
        }
        .feature-card{
            background:var(--card);
            border-radius:14px;
            padding:18px 16px 18px;
            border:1px solid var(--border);
            box-shadow:0 10px 25px rgba(15,23,42,0.02);
        }
        .feature-icon{
            width:36px;
            height:36px;
            border-radius:999px;
            background:#0f172a;
            display:flex;
            align-items:center;
            justify-content:center;
            color:#fefefe;
            font-size:18px;
            margin-bottom:10px;
        }
        .feature-card h3{
            font-size:16px;
            margin-bottom:4px;
        }
        .feature-card p{
            text-align:left;
        }

        /* CÓMO FUNCIONA */
        .steps{
            margin-top:40px;
            padding:28px 24px 26px;
            border-radius:18px;
            background:var(--bg-soft);
            border:1px solid #e5e7eb;
        }
        .steps h2{
            font-size:20px;
            margin-bottom:12px;
        }
        .step-list{
            display:grid;
            grid-template-columns:repeat(3,minmax(0,1fr));
            gap:18px;
            font-size:14px;
            color:var(--muted);
        }
        .step-item{
            background:#ffffff;
            border-radius:14px;
            border:1px solid var(--border);
            padding:14px 12px;
        }
        .step-label{
            display:flex;
            align-items:center;
            gap:8px;
            margin-bottom:6px;
            font-weight:600;
            color:var(--text);
        }
        .step-badge{
            width:22px;height:22px;
            border-radius:999px;
            background:var(--primary);
            color:#fff;
            display:flex;
            align-items:center;
            justify-content:center;
            font-size:12px;
        }

        /* FOOTER SIMPLE */
        footer{
            padding:20px 24px 28px;
            font-size:12px;
            color:var(--muted);
            text-align:center;
        }

        @media (max-width:960px){
            .hero{
                grid-template-columns:1fr;
                text-align:left;
            }
            .summary-card{
                margin:0;
            }
            .features-grid{
                grid-template-columns:1fr;
            }
            .step-list{
                grid-template-columns:1fr;
            }
        }
    </style>
</head>
<body>
<div class="layout">

    <!-- NAVBAR -->
    <header class="navbar">
        <div class="brand">
            <div class="brand-logo">🎓</div>
            Sueños Compartidos
        </div>
        <div class="nav-actions">
            <!-- cambia los href a tus rutas reales -->
            <a href="login.jsp" class="btn btn-outline">Iniciar sesión</a>
            <a href="bienvenida.jsp" class="btn btn-primary">Registrarse</a>
        </div>
    </header>

    <main>
        <div class="max-w">
            <!-- HERO -->
            <section class="hero">
                <div>
                    <div class="hero-kicker">Plataforma para adultos mayores y donadores</div>
                    <h1>Haz realidad los sueños de los adultos mayores.</h1>
                    <p>
                        Sueños Compartidos conecta a personas mayores con proyectos de vida
                        con donadores y aseguradoras dispuestos a apoyar. Publica una campaña,
                        explora historias inspiradoras y sigue el impacto de cada aporte.
                    </p>

                    <div class="hero-actions">
                        <a href="CampaniaControl?accion=listar2" class="btn btn-primary">
                            Explorar campañas
                        </a>

                        <a href="registro.jsp" class="btn btn-outline">
                            Publicar un sueño
                        </a>
                    </div>
                </div>

                <!-- Tarjeta tipo “balance” -->
                <aside class="summary-card">
                    <div>
                        <div class="summary-chip">
                            ✓ Plataforma segura
                        </div>
                        <div style="margin-top:16px;font-size:13px;opacity:.9;">
                            Balance total recaudado
                        </div>
                        <div class="summary-amount">
                            $1.250.000 COP
                        </div>
                    </div>
                    <div class="summary-footer">
                        Monto de ejemplo. Puedes conectar aquí tus datos reales de donaciones,
                        campañas activas o metas cumplidas.
                    </div>
                </aside>
            </section>

            <!-- FEATURES -->
            <section class="features-wrap">
                <h2>Todo lo que necesitas para apoyar o recibir apoyo</h2>
                <p>
                    Diseñamos la plataforma pensando en la seguridad de los adultos mayores,
                    la claridad para los donadores y el respaldo de las aseguradoras.
                </p>

                <div class="features-grid">
                    <article class="feature-card">
                        <div class="feature-icon">🛡</div>
                        <h3>Aseguradora</h3>
                        <p>Protegemos tus sueños de forma segura con aliados que respaldan
                           cada campaña y verifican la información clave.</p>
                    </article>

                    <article class="feature-card">
                        <div class="feature-icon">💝</div>
                        <h3>Donaciones</h3>
                        <p>Hacemos que tus sueños se hagan realidad mediante aportes
                           transparentes, trazables y fáciles de realizar.</p>
                    </article>

                    <article class="feature-card">
                        <div class="feature-icon">🤝</div>
                        <h3>Donadores</h3>
                        <p>Personas y organizaciones con la voluntad de apoyar proyectos
                           significativos y ver el impacto de cada contribución.</p>
                    </article>
                </div>
            </section>

            <!-- CÓMO FUNCIONA -->
            <section class="steps">
                <h2>¿Cómo funciona Sueños Compartidos?</h2>
                <div class="step-list">
                    <div class="step-item">
                        <div class="step-label">
                            <span class="step-badge">1</span> Crea o registra un sueño
                        </div>
                        <p>El adulto mayor o su cuidador describe el sueño, sube la
                           información básica y elige si requiere respaldo de aseguradora.</p>
                    </div>

                    <div class="step-item">
                        <div class="step-label">
                            <span class="step-badge">2</span> Validamos y publicamos
                        </div>
                        <p>El equipo revisa la campaña, verifica los datos esenciales y la
                           publica para que la comunidad pueda conocerla.</p>
                    </div>

                    <div class="step-item">
                        <div class="step-label">
                            <span class="step-badge">3</span> Donadores apoyan el sueño
                        </div>
                        <p>Los donadores realizan aportes, siguen el avance de la campaña y
                           reciben actualizaciones hasta que el sueño se cumple.</p>
                    </div>
                </div>
            </section>
        </div>
    </main>

    <footer>
        © <%= java.time.Year.now() %> Sueños Compartidos. Plataforma académica de ejemplo.
    </footer>
</div>
</body>
</html>
