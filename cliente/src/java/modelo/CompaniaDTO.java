package modelo;

import java.util.Date;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Vector
 */
public record CompaniaDTO(Integer idcompania,int idUsuario, Date fechaPublicacion, String titulo, String descripcion, int monto,String imagenBase64) {
   
    
}
    