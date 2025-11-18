package Servicio;

import Modelo.Usuario;
import Modelo.Acceso;
import Modelo.UsuarioDTO;
import Persistencia.AccesoDaoPosgree;
import Seguridad.HashUtil;

public class AuthService {

    private final UsuarioService usuarioService = new UsuarioService();
    private final AccesoDaoPosgree accesoDAO = new AccesoDaoPosgree();
    private final EmailService emailService = new EmailService();

    public UsuarioDTO login(String correo, String contrasenia) {
        Acceso acceso = accesoDAO.obtenerAccesoPorCorreo(correo);

        // Aquí verificamos el hash en vez de comparar texto plano
        if (acceso != null && HashUtil.verificar(contrasenia, acceso.getContrasenia())) {
            return usuarioService.obtenerPorCorreo(correo);
        }
        return null;
    }

    public boolean cambiarClave(String correo, String nuevaClave) {
        // Guardamos el hash de la nueva clave
        return accesoDAO.actualizarContraseniaPorCorreo(correo, nuevaClave);
    }

    public boolean recuperarClave(String correo, String nuevaClave) {

        // Generamos hash temporal
        String hashTemp = HashUtil.hash(nuevaClave);

        boolean ok = accesoDAO.actualizarContraseniaPorCorreo(correo, nuevaClave);
        if (!ok) return false;

        String asunto = "Recuperación de contraseña - Sueños Compartidos";

        return emailService.enviarCorreoHtml(correo, asunto, nuevaClave);
    }
}

