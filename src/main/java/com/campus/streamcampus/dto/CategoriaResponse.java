package com.campus.streamcampus.dto;

import com.campus.streamcampus.entity.Categoria;

public record  CategoriaResponse (
        Long id,
        String nombre
){
    public static CategoriaResponse desde(Categoria categoria){
        return new CategoriaResponse(categoria.getId(), categoria.getNombre());
    }
}
