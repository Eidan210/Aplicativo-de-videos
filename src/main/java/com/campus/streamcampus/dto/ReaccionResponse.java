package com.campus.streamcampus.dto;

import com.campus.streamcampus.entity.Reaccion;
import com.campus.streamcampus.entity.TipoReaccion;

public record ReaccionResponse(
        Long id,
        TipoReaccion tipo,
        Long videoId,
        Long usuarioId
) {
    public static ReaccionResponse desde(Reaccion reaccion){
        return new ReaccionResponse(
                reaccion.getId(),
                reaccion.getTipo(),
                reaccion.getVideo().getId(),
                reaccion.getUsuario().getId()
        );
    }
}
