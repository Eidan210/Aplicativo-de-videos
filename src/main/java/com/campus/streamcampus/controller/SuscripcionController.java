package com.campus.streamcampus.controller;

import com.campus.streamcampus.dto.SuscripcionResponse;
import com.campus.streamcampus.service.SuscripcionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Suscripciones", description = "Suscribirse y cancelar suscripciones a canales")
public class SuscripcionController {

    private final SuscripcionService service;

    // Todavía no hay login, por eso el usuario llega como ?usuarioId=
    @PostMapping("/canales/{id}/suscripciones")
    @Operation(summary = "Suscribirse a un canal")
    public ResponseEntity<SuscripcionResponse> suscribir(@PathVariable Long id, @RequestParam Long usuarioId){
        SuscripcionResponse resultado = service.suscribir(id, usuarioId);

        return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
    }

    @DeleteMapping("/canales/{id}/suscripciones")
    @Operation(summary = "Cancelar la suscripcion a un canal")
    public ResponseEntity<Void> cancelar(@PathVariable Long id, @RequestParam Long usuarioId){
        service.cancelar(id, usuarioId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/usuarios/{id}/suscripciones")
    @Operation(summary = "Listar las suscripciones de un usuario")
    public List<SuscripcionResponse> listar(@PathVariable Long id){
        return service.listarPorUsuario(id);
    }
}
