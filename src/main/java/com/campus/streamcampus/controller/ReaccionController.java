package com.campus.streamcampus.controller;

import com.campus.streamcampus.dto.ReaccionConteoResponse;
import com.campus.streamcampus.dto.ReaccionRequest;
import com.campus.streamcampus.dto.ReaccionResponse;
import com.campus.streamcampus.service.ReaccionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/videos/{id}")
@RequiredArgsConstructor
@Tag(name = "Reacciones", description = "Dar, cambiar, quitar y contar reacciones de videos")
public class ReaccionController {

    private final ReaccionService service;

    @PutMapping("/reaccion")
    @Operation(summary = "Dar o cambiar la reaccion (LIKE o DISLIKE) a un video")
    public ReaccionResponse reaccionar(@PathVariable Long id, @Valid @RequestBody ReaccionRequest request){
        return service.reaccionar(id, request);
    }

    // Todavía no hay login, por eso el usuario llega como ?usuarioId=
    @DeleteMapping("/reaccion")
    @Operation(summary = "Quitar la reaccion a un video")
    public ResponseEntity<Void> quitar(@PathVariable Long id, @RequestParam Long usuarioId){
        service.quitar(id, usuarioId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/reacciones")
    @Operation(summary = "Contar likes y dislikes de un video")
    public ReaccionConteoResponse contar(@PathVariable Long id){
        return service.contar(id);
    }
}
