package Servicio;

import java.util.Properties;
import jakarta.mail.*;
import jakarta.mail.internet.*;

public class EmailService {

    private final String remitente = "jesusgamez713@gmail.com";
    private final String claveApp = "ycwa jdib keae tcrv";

    private Session crearSesion() {
        Properties props = new Properties();

        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        return Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(remitente, claveApp);
            }
        });
    }

    public boolean enviarCorreoHtml(String destinatario, String asunto, String claveTemporal) {
        try {
            String mensajeHtml =
                """
                <div style="font-family: Arial, sans-serif; padding: 20px; background-color:#f4f6f9;">
                    <div style="max-width: 500px; margin: auto; background: white; padding: 25px; border-radius: 10px;
                                box-shadow: 0 4px 10px rgba(0,0,0,0.1); text-align:center;">

                        <img src="https://cdn-icons-png.flaticon.com/128/16823/16823014.png"
                             width="80" style="margin-bottom:20px;" />

                        <h2 style="color:#333;">Solicitud de Recuperación de Contraseña</h2>

                        <p style="font-size: 15px; color:#555;">
                            Hola, hemos recibido una solicitud para restablecer tu contraseña.
                        </p>

                        <p style="font-size: 15px; color:#555;">
                            Te entregamos una clave temporal. Puedes cambiarla desde tu perfil por una nueva
                            cuando inicies sesión.
                        </p>

                        <div style="margin-top: 25px; padding: 15px; background:#2563eb; color:white; 
                                    border-radius:8px; font-size:26px; font-weight:bold; letter-spacing:2px;">
                            """ + claveTemporal + """
                        </div>

                        <p style="margin-top:20px; font-size:13px; color:#777;">
                            SUEÑOS COMPARTIDOS.
                        </p>
                    </div>
                </div>
                """;

            Message msg = new MimeMessage(crearSesion());
            msg.setFrom(new InternetAddress(remitente));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
            msg.setSubject(asunto);

            msg.setContent(mensajeHtml, "text/html; charset=UTF-8");

            Transport.send(msg);
            return true;

        } catch (Exception e) {
            System.err.println("ERROR AL ENVIAR CORREO HTML:");
            e.printStackTrace();
            return false;
        }
    }
}
