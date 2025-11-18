/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicio;
// mxfd kfoj cgvj yimq

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

/**
 *
 * @author barro
 */
public class NotificacionEmailServicio {

    private final String remitente = "pamd93281@gmail.com";
    private final String clave = "mxfd kfoj cgvj yimq";

    public void enviarCorreo(String destinatario, String asunto, String cuerpo) {
        // Configuración del servidor SMTP (para Gmail)
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        // Crear sesión autenticada
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(remitente, clave);
            }
        });

        try {
            // Crear el mensaje
            Message mensaje = new MimeMessage(session);
            mensaje.setFrom(new InternetAddress(remitente));
            mensaje.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
            mensaje.setSubject(asunto);
            mensaje.setText(cuerpo);

            // Enviar el mensaje
            Transport.send(mensaje);
            System.out.println("✅ Correo enviado con éxito a " + destinatario);

        } catch (MessagingException e) {
            e.printStackTrace();
            System.out.println("❌ Error al enviar el correo: " + e.getMessage());
        }
    }

    // Prueba rápida
    public static void main(String[] args) {
        NotificacionEmailServicio servicio = new NotificacionEmailServicio();
        servicio.enviarCorreo(
                "barrosvargas2004@gmail.com",
                "Prueba desde Java",
                "Hola! Este es un correo de prueba enviado desde Java 🚀"
        );
    }
}
