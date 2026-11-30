package com.campus.streamcampus.service;

import com.campus.streamcampus.dto.ComentarioRequest;
import com.campus.streamcampus.dto.ComentarioResponse;
import com.campus.streamcampus.entity.Comentario;
import com.campus.streamcampus.entity.Usuario;
import com.campus.streamcampus.entity.Video;
import com.campus.streamcampus.exception.RecursoNoEncontradoException;
import com.campus.streamcampus.repository.ComentarioRepository;
import com.campus.streamcampus.repository.UsuarioRepository;
import com.campus.streamcampus.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComentarioService {

    private final ComentarioRepository repository;
    private final VideoRepository videoRepository;
    private final UsuarioRepository usuarioRepository;

    @Transactional
    public ComentarioResponse crear(Long videoId, ComentarioRequest request){
        Video video = videoRepository.findById(videoId)
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe un video con ese ID: " + videoId));
        Usuario usuario = usuarioRepository.findById(request.usuarioId())
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe un usuario con ese ID: " + request.usuarioId()));

        Comentario comentario = new Comentario(request.contenido().strip(), video, usuario);

        return ComentarioResponse.desde(repository.save(comentario));
    }

    @Transactional(readOnly = true)
    public List<ComentarioResponse> listarPorVideo(Long videoId){
        if (!videoRepository.existsById(videoId)){
            throw new RecursoNoEncontradoException("No existe un video con ese ID: " + videoId);
        }

        return repository.findByVideoId(videoId).stream()
                .map(ComentarioResponse::desde)
                .toList();
    }

    @Transactional
    public void eliminar(Long id){
        Comentario comentario = repository.findById(id)
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe un comentario con ese ID: " + id));

        repository.delete(comentario);
    }
}
