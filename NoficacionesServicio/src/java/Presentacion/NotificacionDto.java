/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package Presentacion;

import java.util.Date;

/**
 *
 * @author barro
 */
public record NotificacionDto(String id, String titulo, String descripcion, Date fecha, int idUsuario) {}
