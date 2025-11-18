package Modelo;

import java.util.Date;

public class Usuario {
    private int codUsuario;
    private int idTipoDocumento;
    private String documentoUsuario;
    private String nombreUsuario;
    private String apellidosUsuario;
    private String generoUsuario;
    private int idRol;
    private Date fechaNacimientoUsuario;
    private int idTipoTelefono;
    private String telefono;

    public Usuario() {}

    public int getCodUsuario() { return codUsuario; }
    public void setCodUsuario(int codUsuario) { this.codUsuario = codUsuario; }

    public int getIdTipoDocumento() { return idTipoDocumento; }
    public void setIdTipoDocumento(int idTipoDocumento) { this.idTipoDocumento = idTipoDocumento; }

    public String getDocumentoUsuario() { return documentoUsuario; }
    public void setDocumentoUsuario(String documentoUsuario) { this.documentoUsuario = documentoUsuario; }

    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }

    public String getApellidosUsuario() { return apellidosUsuario; }
    public void setApellidosUsuario(String apellidosUsuario) { this.apellidosUsuario = apellidosUsuario; }

    public String getGeneroUsuario() { return generoUsuario; }
    public void setGeneroUsuario(String generoUsuario) { this.generoUsuario = generoUsuario; }

    public int getIdRol() { return idRol; }
    public void setIdRol(int idRol) { this.idRol = idRol; }

    public Date getFechaNacimientoUsuario() { return fechaNacimientoUsuario; }
    public void setFechaNacimientoUsuario(Date fechaNacimientoUsuario) { this.fechaNacimientoUsuario = fechaNacimientoUsuario; }

    public int getIdTipoTelefono() { return idTipoTelefono; }
    public void setIdTipoTelefono(int idTipoTelefono) { this.idTipoTelefono = idTipoTelefono; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}
