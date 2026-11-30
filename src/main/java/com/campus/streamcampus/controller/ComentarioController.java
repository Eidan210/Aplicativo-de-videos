package com.campus.streamcampus.controller;

import com.campus.streamcampus.dto.ComentarioRequest;
import com.campus.streamcampus.dto.ComentarioResponse;
import com.campus.streamcampus.service.ComentarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Comentarios", description = "Comentar videos, listar y eliminar comentarios")
public class ComentarioController {

    private final ComentarioService service;

    @PostMapping("/videos/{id}/comentarios")
    @Operation(summary = "Comentar un video")
    public ResponseEntity<ComentarioResponse> crear(@PathVariable Long id, @Valid @RequestBody ComentarioRequest request){
        ComentarioResponse resultado = service.crear(id, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
    }

    @GetMapping("/videos/{id}/comentarios")
    @Operation(summary = "Listar los comentarios de un video")
    public List<ComentarioResponse> listar(@PathVariable Long id){
        return service.listarPorVideo(id);
    }

    @DeleteMapping("/comentarios/{id}")
    @Operation(summary = "Eliminar un comentario")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}
