package com.campus.streamcampus.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ComentarioRequest(
        @NotBlank
        @Size(max = 1000)
        String contenido,

        @NotNull
        @Positive
        Long usuarioId
) {
}
