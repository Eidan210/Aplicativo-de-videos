package com.campus.streamcampus.service;

import com.campus.streamcampus.dto.PlaylistRequest;
import com.campus.streamcampus.dto.PlaylistResponse;
import com.campus.streamcampus.entity.Playlist;
import com.campus.streamcampus.entity.Usuario;
import com.campus.streamcampus.exception.RecursoNoEncontradoException;
import com.campus.streamcampus.repository.PlaylistRepository;
import com.campus.streamcampus.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PlaylistService {

    private final PlaylistRepository repository;
    private final UsuarioRepository usuarioRepository;

    @Transactional
    public PlaylistResponse crear(PlaylistRequest request){
        Usuario usuario = usuarioRepository.findById(request.usuarioId())
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe un usuario con ese ID: " + request.usuarioId()));

        Playlist playlist = new Playlist();
        playlist.setNombre(request.nombre());
        playlist.setDescripcion(request.descripcion());
        playlist.setUsuario(usuario);

        return PlaylistResponse.desde(repository.save(playlist));
    }

    @Transactional(readOnly = true)
    public PlaylistResponse buscarPorId(Long id){
        Playlist playlist = repository.findById(id)
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe una playlist con ese ID: " + id));

        return PlaylistResponse.desde(playlist);
    }

    // Sergio aqui va Video: despues hago agregar y quitar videos
}
