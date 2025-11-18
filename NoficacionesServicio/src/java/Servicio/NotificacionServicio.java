  /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicio;

import Percistencia.NotificacionDaoMongoDB;
import Presentacion.NotificacionDto;
import Percistencia.interfaces.NotificacionDao;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import modelo.Notificacion;

/**
 *
 * @author barro
 */
public class NotificacionServicio {
    private NotificacionDao dao;

    public NotificacionServicio() {
        dao = new NotificacionDaoMongoDB();
    }
    
    public void crearNotificaion(NotificacionDto dto) {
        dao.crear(new Notificacion(dto.id(), dto.titulo(), dto.descripcion(), new Date(), dto.idUsuario()));
    }
    
    public void eliminarNotificaion(String id) {
        dao.eliminar(id);
    }
    
    public List<NotificacionDto> listarNotifaciones(int idUsuario) {
        List<Notificacion> nots = dao.obtenerPorUsuario(idUsuario);
        List<NotificacionDto> notsDto = new ArrayList<NotificacionDto>();
        
        for(Notificacion not : nots) {
            notsDto.add(new NotificacionDto(not.getId(), not.getTitulo(), not.getDescripcion(), not.getFecha(), not.getIdUsuario()));
        }
        
        return notsDto;
    }
    
    public void enviarCorreo(String destinatario, String asunto, String cuerpo) {
        NotificacionEmailServicio n = new NotificacionEmailServicio();
        n.enviarCorreo(destinatario, asunto, cuerpo);
    }
}
