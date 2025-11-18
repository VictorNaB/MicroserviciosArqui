package Servicio;

import Modelo.Usuario;
import Persistencia.DAOFactory;
import Persistencia.UsuarioDAO;

public class UsuarioService {
    private final UsuarioDAO usuarioDAO;

    public UsuarioService() {
        this.usuarioDAO = DAOFactory.getInstance().getUsuarioDAO();
    }

    public int registrarUsuario(Usuario usuario, String correo, String contrasenia) {
        int id = usuarioDAO.registrarUsuario(usuario, correo, contrasenia);
        if (id != -1) {
            AccesoService accesoService = new AccesoService();
            return (accesoService.actualizarCorreoPorIdUsuario(id, correo)) ? id : -1;
        }
        return -1;
    }

    public Usuario obtenerPorCorreo(String correo) {
        return usuarioDAO.obtenerUsuarioPorCorreo(correo);
    }

    public boolean cambiarClave(String correo, String nuevaClave) {
        return usuarioDAO.actualizarClave(correo, nuevaClave);
    }

    public boolean actualizarUsuario(Usuario usuario, String nuevoCorreo) {
        return usuarioDAO.actualizarUsuario(usuario, nuevoCorreo);
    }

    public java.util.List<Usuario> listarUsuarios() {
        return usuarioDAO.listarUsuarios();
    }
}






