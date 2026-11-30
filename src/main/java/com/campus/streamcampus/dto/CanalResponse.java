package com.campus.streamcampus.dto;

import com.campus.streamcampus.entity.Canal;

import java.time.LocalDateTime;

public record CanalResponse(
        Long id,
        String nombre,
        String descripcion,
        Long usuarioId,
        LocalDateTime fechaCreacion
) {
    public static CanalResponse desde(Canal canal){
        return new CanalResponse(
                canal.getId(),
                canal.getNombre(),
                canal.getDescripcion(),
                canal.getUsuario().getId(),
                canal.getFechaCreacion()
        );
    }
}
