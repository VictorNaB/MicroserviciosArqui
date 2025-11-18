package modelo;

import java.util.Date;

public record DonacionDTO(
        Integer idDonacion,
        Integer idUsuario,
        Integer idCampania,
        Integer idTipoDonacion,
        Date fechaDonacion,
        String descripcion,
        Integer valor,
        String metodoPago,
        Boolean esAnonimo
) {}
