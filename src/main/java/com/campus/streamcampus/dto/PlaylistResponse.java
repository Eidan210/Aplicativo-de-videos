package com.campus.streamcampus.dto;

import com.campus.streamcampus.entity.Playlist;

import java.time.LocalDateTime;

public record PlaylistResponse(
        Long id,
        String nombre,
        String descripcion,
        Long usuarioId,
        LocalDateTime fechaCreacion

        // Sergio aqui va Video: despues agrego la lista de videos
) {
    public static PlaylistResponse desde(Playlist playlist){
        return new PlaylistResponse(
                playlist.getId(),
                playlist.getNombre(),
                playlist.getDescripcion(),
                playlist.getUsuario().getId(),
                playlist.getFechaCreacion()
        );
    }
}
