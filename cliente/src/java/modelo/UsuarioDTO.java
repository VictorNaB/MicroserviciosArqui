package modelo;

import java.util.Date;

public record UsuarioDTO(
    int codUsuario,
    int idTipoDocumento,
    String documentoUsuario,
    String nombreUsuario,
    String apellidosUsuario,
    String generoUsuario,
    int idRol,
    Date fechaNacimientoUsuario,
    int idTipoTelefono,
    String telefono
) {
}
