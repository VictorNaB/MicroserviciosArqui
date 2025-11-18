/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Percistencia.interfaces;

import modelo.Notificacion;
import java.util.List;

/**
 *
 * @author barro
 */
public interface NotificacionDao {
    
    public boolean crear(Notificacion notificacion);
  
    public List<Notificacion> obtenerPorUsuario(int usuarioId);
    
    public boolean eliminar(String id);
}
