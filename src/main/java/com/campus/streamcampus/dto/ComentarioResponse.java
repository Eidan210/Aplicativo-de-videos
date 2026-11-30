package com.campus.streamcampus.dto;

import com.campus.streamcampus.entity.Comentario;

public record ComentarioResponse(
        Long id,
        String contenido,
        Long videoId,
        Long usuarioId,
        String nombreUsuario
) {
    public static ComentarioResponse desde(Comentario comentario){
        return new ComentarioResponse(
                comentario.getId(),
                comentario.getContenido(),
                comentario.getVideo().getId(),
                comentario.getUsuario().getId(),
                comentario.getUsuario().getNombre()
        );
    }
}
