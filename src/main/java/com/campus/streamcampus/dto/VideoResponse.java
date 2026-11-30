package com.campus.streamcampus.dto;

import com.campus.streamcampus.entity.Video;
import com.campus.streamcampus.entity.Visibilidad;

public record VideoResponse(
        Long id,
        String titulo,
        String descripcion,
        String url,
        Integer duracion,
        Visibilidad visibilidad,
        Long vistas,
        Long categoriaId,
        String nombreCategoria,
        Long canalId,
        String nombreCanal
) {
    public static VideoResponse desde(Video video){
        return new VideoResponse(
                video.getId(),
                video.getTitulo(),
                video.getDescripcion(),
                video.getUrl(),
                video.getDuracion(),
                video.getVisibilidad(),
                video.getVistas(),
                video.getCategoria().getId(),
                video.getCategoria().getNombre(),
                video.getCanal().getId(),
                video.getCanal().getNombre()
        );
    }
}
