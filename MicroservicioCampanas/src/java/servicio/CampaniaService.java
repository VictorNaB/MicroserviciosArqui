/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import java.util.Date;
import modelo.Campania;
import persistencia.CampaniaDaoPosgree;
import persistencia.FabDaoCampania;
import java.util.List;
import modelo.CompaniaDTO;
import java.util.stream.Collectors;
import persistencia.CampaniaDao;
import java.util.ArrayList;

public class CampaniaService {

    private final CampaniaDao dao;

    public CampaniaService() {
        this.dao = new CampaniaDaoPosgree();
    }

    public Campania registrarCampania(CompaniaDTO dto) {
        Campania campaña = new Campania(dto.idUsuario(), dto.fechaPublicacion(), dto.titulo(), dto.descripcion(),dto.imagenBase64());
        campaña.setIdUsuario(dto.idUsuario());

        campaña.setFechaPublicacion(dto.fechaPublicacion());
        campaña.setTitulo(dto.titulo());
        campaña.setDescripcion(dto.descripcion());
        campaña.setUrlImagen(dto.imagenBase64());

        int idCampania = dao.save(campaña);
        if (idCampania != -1) {
            campaña.setIdCampania(idCampania);
            return campaña;
        }

        return null;
    }

    public boolean ActualizarCampania(CompaniaDTO dto) {
        Date fecha = (dto.fechaPublicacion() != null) ? dto.fechaPublicacion() : new Date();
        Campania c = new Campania(dto.idcompania(), dto.idUsuario(), fecha, dto.titulo(), dto.descripcion(), dto.imagenBase64());
        return dao.ActualizarCampanias(c);
    }

    public boolean eliminarCampania(int idCampania) {
        if (idCampania <= 0) {
            return false;
        }
        return dao.EliminarCampañas(idCampania);
    }

    public List<CompaniaDTO> listarEntidades() {
        List<CompaniaDTO> listaDTO = new ArrayList<>();
        List<Campania> campanias = dao.getAll();

        for (Campania c : campanias) {
            listaDTO.add(new CompaniaDTO(
                    c.getIdCampania(),
                    c.getIdUsuario(),
                    c.getFechaPublicacion(),
                    c.getTitulo(),
                    c.getDescripcion(),
                    c.getMonto(),
                    c.getUrlImagen()
            ));
        }

        return listaDTO;
    }

    public List<CompaniaDTO> listar() {
        return dao.getAll().stream()
                .map(c -> new CompaniaDTO(
                c.getIdCampania(),
                c.getIdUsuario(),
                c.getFechaPublicacion(),
                c.getTitulo(),
                c.getDescripcion(),
                c.getMonto(),
                c.getUrlImagen()))
                .collect(Collectors.toList());
    }

    public List<CompaniaDTO> buscarCampaniasPorTitulo(String titulo) {
        List<CompaniaDTO> listaDTO = new ArrayList<>();

        List<Campania> campanias = dao.buscar(titulo);

        for (Campania c : campanias) {
            listaDTO.add(new CompaniaDTO(
                    c.getIdCampania(),
                    c.getIdUsuario(),
                    c.getFechaPublicacion(),
                    c.getTitulo(),
                    c.getDescripcion(),
                    c.getMonto(),
                    c.getUrlImagen()
            ));
        }

        return listaDTO;
    }

    public List<CompaniaDTO> Companiasporusuario(int idUsuario) {
        List<CompaniaDTO> listaDTO = new ArrayList<>();

        List<Campania> campanias = dao.CampañasdeUsuarios(idUsuario);

        for (Campania c : campanias) {
            listaDTO.add(new CompaniaDTO(
                    c.getIdCampania(),
                    c.getIdUsuario(),
                    c.getFechaPublicacion(),
                    c.getTitulo(),
                    c.getDescripcion(),
                    c.getMonto(),
                    c.getUrlImagen()
            ));
        }

        return listaDTO;
    }
    
    public List<CompaniaDTO> CompaniasPorId(int idCompania) {
        List<CompaniaDTO> listaDTO = new ArrayList<>();

        List<Campania> campanias = dao.obtenerCampaniaPorId(idCompania);

        for (Campania c : campanias) {
            listaDTO.add(new CompaniaDTO(
                    c.getIdCampania(),
                    c.getIdUsuario(),
                    c.getFechaPublicacion(),
                    c.getTitulo(),
                    c.getDescripcion(),
                    c.getMonto(),
                    c.getUrlImagen()
            ));
        }

        return listaDTO;
    }

}
