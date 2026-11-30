package com.campus.streamcampus.controller;

import com.campus.streamcampus.dto.VideoRequest;
import com.campus.streamcampus.dto.VideoResponse;
import com.campus.streamcampus.service.VideoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/videos")
@RequiredArgsConstructor
@Tag(name = "Videos", description = "Publicacion, consulta, actualizacion, eliminacion y vistas de videos")
public class VideoController {

    private final VideoService service;

    @PostMapping
    @Operation(summary = "Publicar un nuevo video")
    public ResponseEntity<VideoResponse> crear(@Valid @RequestBody VideoRequest request){
        VideoResponse resultado = service.crear(request);

        URI ubicacion = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(resultado.id())
                .toUri();

        return ResponseEntity.created(ubicacion).body(resultado);
    }

    @GetMapping
    @Operation(summary = "Listar videos publicos, opcionalmente por categoria y/o canal")
    public List<VideoResponse> listar(@RequestParam(required = false) Long categoriaId,
                                      @RequestParam(required = false) Long canalId){
        return service.listar(categoriaId, canalId);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar video por ID")
    public VideoResponse buscar(@PathVariable Long id){
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un video ya existente")
    public VideoResponse actualizar(@PathVariable Long id, @Valid @RequestBody VideoRequest request){
        return service.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un video junto con sus comentarios y reacciones")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/vistas")
    @Operation(summary = "Sumar una vista al video")
    public VideoResponse sumarVista(@PathVariable Long id){
        return service.sumarVista(id);
    }
}
