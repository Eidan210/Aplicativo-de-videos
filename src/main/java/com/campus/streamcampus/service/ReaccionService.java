package com.campus.streamcampus.service;

import com.campus.streamcampus.dto.ReaccionConteoResponse;
import com.campus.streamcampus.dto.ReaccionRequest;
import com.campus.streamcampus.dto.ReaccionResponse;
import com.campus.streamcampus.entity.Reaccion;
import com.campus.streamcampus.entity.TipoReaccion;
import com.campus.streamcampus.entity.Usuario;
import com.campus.streamcampus.entity.Video;
import com.campus.streamcampus.exception.RecursoNoEncontradoException;
import com.campus.streamcampus.repository.ReaccionRepository;
import com.campus.streamcampus.repository.UsuarioRepository;
import com.campus.streamcampus.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReaccionService {

    private final ReaccionRepository repository;
    private final VideoRepository videoRepository;
    private final UsuarioRepository usuarioRepository;

    // Un usuario tiene una sola reaccion por video: si ya existe solo cambia el tipo
    @Transactional
    public ReaccionResponse reaccionar(Long videoId, ReaccionRequest request){
        Video video = videoRepository.findById(videoId)
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe un video con ese ID: " + videoId));
        Usuario usuario = usuarioRepository.findById(request.usuarioId())
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe un usuario con ese ID: " + request.usuarioId()));

        Reaccion reaccion = repository.findByUsuarioIdAndVideoId(usuario.getId(), video.getId())
                .orElse(null);

        if (reaccion == null){
            reaccion = repository.save(new Reaccion(request.tipo(), video, usuario));
        } else {
            reaccion.cambiarTipo(request.tipo());
        }

        return ReaccionResponse.desde(reaccion);
    }

    @Transactional
    public void quitar(Long videoId, Long usuarioId){
        Reaccion reaccion = repository.findByUsuarioIdAndVideoId(usuarioId, videoId)
                .orElseThrow(()-> new RecursoNoEncontradoException("El usuario no ha reaccionado a este video"));

        repository.delete(reaccion);
    }

    @Transactional(readOnly = true)
    public ReaccionConteoResponse contar(Long videoId){
        if (!videoRepository.existsById(videoId)){
            throw new RecursoNoEncontradoException("No existe un video con ese ID: " + videoId);
        }

        return new ReaccionConteoResponse(
                videoId,
                repository.countByVideoIdAndTipo(videoId, TipoReaccion.LIKE),
                repository.countByVideoIdAndTipo(videoId, TipoReaccion.DISLIKE)
        );
    }
}
