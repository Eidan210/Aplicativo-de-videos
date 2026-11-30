package com.campus.streamcampus.controller;

import com.campus.streamcampus.dto.UsuarioRequest;
import com.campus.streamcampus.dto.UsuarioResponse;
import com.campus.streamcampus.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
@Tag(name = "Usuarios", description = "Registro, busqueda y actualizacion de usuarios")
public class UsuarioController {

    private final UsuarioService service;

    @PostMapping
    @Operation(summary = "Registrar un nuevo usuario")
    public ResponseEntity<UsuarioResponse> crear(@Valid @RequestBody UsuarioRequest request){
        UsuarioResponse resultado = service.crear(request);

        URI ubicacion = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(resultado.id())
                .toUri();

        return ResponseEntity.created(ubicacion).body(resultado);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar usuario por ID")
    public UsuarioResponse buscar(@PathVariable Long id){
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un usuario ya existente")
    public ResponseEntity<UsuarioResponse> actualizar(@PathVariable Long id, @Valid @RequestBody UsuarioRequest request){
        UsuarioResponse resultado = service.actualizar(id, request);

        return ResponseEntity.ok(resultado);
    }
}
