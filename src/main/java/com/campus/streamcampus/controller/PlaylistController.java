package com.campus.streamcampus.controller;

import com.campus.streamcampus.dto.PlaylistRequest;
import com.campus.streamcampus.dto.PlaylistResponse;
import com.campus.streamcampus.service.PlaylistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/playlists")
@RequiredArgsConstructor
@Tag(name = "Playlists", description = "Creacion y busqueda de playlists")
public class PlaylistController {

    private final PlaylistService service;

    @PostMapping
    @Operation(summary = "Crear una nueva playlist")
    public ResponseEntity<PlaylistResponse> crear(@Valid @RequestBody PlaylistRequest request){
        PlaylistResponse resultado = service.crear(request);

        URI ubicacion = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(resultado.id())
                .toUri();

        return ResponseEntity.created(ubicacion).body(resultado);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar playlist por ID")
    public PlaylistResponse buscar(@PathVariable Long id){
        return service.buscarPorId(id);
    }

    // Sergio aqui va Video: despues hago POST /{id}/videos y DELETE /{id}/videos/{videoId}
}
