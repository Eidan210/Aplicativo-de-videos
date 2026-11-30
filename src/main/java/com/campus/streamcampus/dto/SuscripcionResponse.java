package com.campus.streamcampus.dto;

import com.campus.streamcampus.entity.Suscripcion;

import java.time.LocalDateTime;

public record SuscripcionResponse(
        Long id,
        Long usuarioId,
        Long canalId,
        String nombreCanal,
        LocalDateTime fechaSuscripcion
) {
    public static SuscripcionResponse desde(Suscripcion suscripcion){
        return new SuscripcionResponse(
                suscripcion.getId(),
                suscripcion.getUsuario().getId(),
                suscripcion.getCanal().getId(),
                suscripcion.getCanal().getNombre(),
                suscripcion.getFechaSuscripcion()
        );
    }
}
