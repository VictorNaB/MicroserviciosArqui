/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package persistencia;

import modelo.Campania;
import modelo.CompaniaDTO;
import java.util.List;

/**
 *
 * @author Vector
 */
public interface CampaniaDao {
    int save(Campania c);
    List<Campania> getAll();
    boolean ActualizarCampanias(Campania c);
    boolean  EliminarCampañas(int idCompania);
    List<Campania> buscar(String nombre);
    List<Campania> CampañasdeUsuarios(int idUsuario);
    List<Campania> obtenerCampaniaPorId(int idCampania);
    
    
    
    
}
