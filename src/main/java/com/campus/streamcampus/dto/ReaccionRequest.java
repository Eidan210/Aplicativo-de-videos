package com.campus.streamcampus.dto;

import com.campus.streamcampus.entity.TipoReaccion;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ReaccionRequest(
        @NotNull
        TipoReaccion tipo,

        @NotNull
        @Positive
        Long usuarioId
) {
}
