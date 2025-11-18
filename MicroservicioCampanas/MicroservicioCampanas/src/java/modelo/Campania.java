/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Date;

/**
 *
 * @author Vector
 */
public class Campania {
    public int idCampania;
    public int idUsuario;
    public Date fechaPublicacion;
    public String titulo;
    public String descripcion;
    public int monto;
    public String UrlImagen;

 
    
    

    public Campania() {
    }
    
    
    public Campania(int idCampania, int idUsuario, Date fechaPublicacion, String titulo, String descripcion,String UrlImagen) {
        this.idCampania = idCampania;
        this.idUsuario = idUsuario;
        this.fechaPublicacion = fechaPublicacion;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.monto = monto;
        this.UrlImagen = UrlImagen;
    }

    public Campania(int idUsuario, Date fechaPublicacion, String titulo, String descripcion,String UrlImagen) {
        this.idUsuario = idUsuario;
        this.fechaPublicacion = fechaPublicacion;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.UrlImagen = UrlImagen;
    }
    
    
    public int getIdCampania() {
        return idCampania;
    }

    public void setIdCampania(int idCampania) {
        this.idCampania = idCampania;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Date getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(Date fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
       public int getMonto() {
        return monto;
    }

    public void setMonto(int monto) {
        this.monto = monto;
    }

    public String getUrlImagen() {
        return UrlImagen;
    }

    public void setUrlImagen(String UrlImagen) {
        this.UrlImagen = UrlImagen;
    }
}
