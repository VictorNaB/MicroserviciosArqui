package Servicio;

import Modelo.AccesoDTO;
import Modelo.Usuario;
import Modelo.UsuarioDTO;
import Persistencia.DAOFactory;
import Persistencia.UsuarioDAO;

public class UsuarioService {

    private final UsuarioDAO usuarioDAO;

    public UsuarioService() {
        this.usuarioDAO = DAOFactory.getInstance().getUsuarioDAO();
    }

    public int registrarUsuario(UsuarioDTO usuario, String correo, String contrasenia) {
        int id = usuarioDAO.registrarUsuario(convertirDtoAModelo(usuario), correo, contrasenia);
        if (id != -1) {
            return id;
        }
        return -1;
    }

    public UsuarioDTO obtenerPorCorreo(String correo) {
        Usuario u = usuarioDAO.obtenerUsuarioPorCorreo(correo);
        return convertirModeloADto(u);
    }

    public boolean cambiarClave(String correo, String nuevaClave) {
        return usuarioDAO.actualizarClave(correo, nuevaClave);
    }

    public boolean actualizarUsuario(UsuarioDTO usuarioDTO) {
        
        return usuarioDAO.actualizarSoloDatosUsuario(convertirDtoAModelo(usuarioDTO));
    }

    public java.util.List<Usuario> listarUsuarios() {
        return usuarioDAO.listarUsuarios();
    }

    public Usuario convertirDtoAModelo(UsuarioDTO dto) {
        Usuario u = new Usuario();

        u.setCodUsuario(dto.codUsuario());
        u.setIdTipoDocumento(dto.idTipoDocumento());
        u.setDocumentoUsuario(dto.documentoUsuario());
        u.setNombreUsuario(dto.nombreUsuario());
        u.setApellidosUsuario(dto.apellidosUsuario());
        u.setGeneroUsuario(dto.generoUsuario());
        u.setIdRol(dto.idRol());
        u.setFechaNacimientoUsuario(dto.fechaNacimientoUsuario());

        u.setIdTipoTelefono(dto.idTipoTelefono());
        u.setTelefono(dto.telefono());

        return u;
    }

    public UsuarioDTO convertirModeloADto(Usuario u) {

        return new UsuarioDTO(
                u.getCodUsuario(),
                u.getIdTipoDocumento(),
                u.getDocumentoUsuario(),
                u.getNombreUsuario(),
                u.getApellidosUsuario(),
                u.getGeneroUsuario(),
                u.getIdRol(),
                u.getFechaNacimientoUsuario(),
                u.getIdTipoTelefono(),
                u.getTelefono()
        );
    }

}
