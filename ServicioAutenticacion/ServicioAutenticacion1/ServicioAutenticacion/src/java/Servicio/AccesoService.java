package Servicio;


import Modelo.Acceso;
import Modelo.AccesoDTO;
import Persistencia.AccesoDaoPosgree;
import java.util.ArrayList;
import java.util.List;

public class AccesoService {
    private final AccesoDaoPosgree dao = new AccesoDaoPosgree();

    public boolean registrarAcceso(AccesoDTO dto) {
        Acceso acceso = new Acceso(
                dto.idUsuario(),
                dto.correo(),
                dto.contrasenia()
        );

       
        return dao.registrarAcceso(acceso);
    }


    public List<AccesoDTO> obtenerPorCorreo(AccesoDTO dto) {
        List<AccesoDTO> listaDTO = new ArrayList<>();
        
        List<Acceso> acceso = dao.obtenerAccesoPorCorreo(dto.correo());
        if (acceso == null) return null;
        
        for (Acceso c : acceso){
            listaDTO.add(new AccesoDTO(
                c.getIdUsuario(),
                c.getCorreo(),
                c.getContrasenia()
        ));
            
        } 
        
        return listaDTO;
        
    }
    public boolean actualizarContraseniaPorCorreo(AccesoDTO dto) {
        return dao.actualizarContraseniaPorCorreo(dto.correo(), dto.contrasenia());
    }

    public boolean actualizarCorreoPorIdUsuario(AccesoDTO dto) {
        return dao.actualizarCorreoPorIdUsuario(dto.idUsuario(), dto.correo());
    }
}




