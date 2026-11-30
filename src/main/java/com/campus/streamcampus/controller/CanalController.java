package com.campus.streamcampus.controller;

import com.campus.streamcampus.dto.CanalRequest;
import com.campus.streamcampus.dto.CanalResponse;
import com.campus.streamcampus.service.CanalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Canales", description = "Creacion, busqueda y actualizacion de canales")
public class CanalController {

    private final CanalService service;

    @PostMapping("/canales")
    @Operation(summary = "Crear un nuevo canal")
    public ResponseEntity<CanalResponse> crear(@Valid @RequestBody CanalRequest request){
        CanalResponse resultado = service.crear(request);

        URI ubicacion = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(resultado.id())
                .toUri();

        return ResponseEntity.created(ubicacion).body(resultado);
    }

    @GetMapping("/canales/{id}")
    @Operation(summary = "Buscar canal por ID")
    public CanalResponse buscar(@PathVariable Long id){
        return service.buscarPorId(id);
    }

    @GetMapping("/usuarios/{id}/canal")
    @Operation(summary = "Ver el canal de un usuario")
    public CanalResponse buscarPorUsuario(@PathVariable Long id){
        return service.buscarPorUsuario(id);
    }

    @PutMapping("/canales/{id}")
    @Operation(summary = "Actualizar un canal ya existente")
    public ResponseEntity<CanalResponse> actualizar(@PathVariable Long id, @Valid @RequestBody CanalRequest request){
        CanalResponse resultado = service.actualizar(id, request);

        return ResponseEntity.ok(resultado);
    }
}
