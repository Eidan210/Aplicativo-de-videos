package com.campus.streamcampus.service;

import com.campus.streamcampus.dto.SuscripcionResponse;
import com.campus.streamcampus.entity.Canal;
import com.campus.streamcampus.entity.Suscripcion;
import com.campus.streamcampus.entity.Usuario;
import com.campus.streamcampus.exception.ConflictoException;
import com.campus.streamcampus.exception.RecursoNoEncontradoException;
import com.campus.streamcampus.repository.CanalRepository;
import com.campus.streamcampus.repository.SuscripcionRepository;
import com.campus.streamcampus.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SuscripcionService {

    private final SuscripcionRepository repository;
    private final UsuarioRepository usuarioRepository;
    private final CanalRepository canalRepository;

    @Transactional
    public SuscripcionResponse suscribir(Long canalId, Long usuarioId){
        Canal canal = canalRepository.findById(canalId)
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe un canal con ese ID: " + canalId));

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe un usuario con ese ID: " + usuarioId));

        if (repository.existsByUsuarioIdAndCanalId(usuarioId, canalId)){
            throw new ConflictoException("Ya estás suscrito a este canal");
        }

        Suscripcion suscripcion = new Suscripcion();
        suscripcion.setUsuario(usuario);
        suscripcion.setCanal(canal);

        return SuscripcionResponse.desde(repository.save(suscripcion));
    }

    @Transactional
    public void cancelar(Long canalId, Long usuarioId){
        Suscripcion suscripcion = repository.findByUsuarioIdAndCanalId(usuarioId, canalId)
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe una suscripción a ese canal"));

        repository.delete(suscripcion);
    }

    @Transactional(readOnly = true)
    public List<SuscripcionResponse> listarPorUsuario(Long usuarioId){
        if (!usuarioRepository.existsById(usuarioId)){
            throw new RecursoNoEncontradoException("No existe un usuario con ese ID: " + usuarioId);
        }

        return repository.findByUsuarioId(usuarioId).stream()
                .map(SuscripcionResponse::desde)
                .toList();
    }
}
