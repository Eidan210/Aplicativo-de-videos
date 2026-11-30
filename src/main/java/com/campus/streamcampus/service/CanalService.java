package com.campus.streamcampus.service;

import com.campus.streamcampus.dto.CanalRequest;
import com.campus.streamcampus.dto.CanalResponse;
import com.campus.streamcampus.entity.Canal;
import com.campus.streamcampus.entity.Usuario;
import com.campus.streamcampus.exception.ConflictoException;
import com.campus.streamcampus.exception.RecursoNoEncontradoException;
import com.campus.streamcampus.repository.CanalRepository;
import com.campus.streamcampus.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CanalService {

    private final CanalRepository repository;
    private final UsuarioRepository usuarioRepository;

    @Transactional
    public CanalResponse crear(CanalRequest request){
        Usuario usuario = usuarioRepository.findById(request.usuarioId())
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe un usuario con ese ID: " + request.usuarioId()));

        // Un usuario solo puede tener un canal
        if (repository.existsByUsuarioId(usuario.getId())){
            throw new ConflictoException("Este usuario ya tiene un canal");
        }
        if (repository.existsByNombre(request.nombre())){
            throw new ConflictoException("Ya existe un canal con ese nombre");
        }

        Canal canal = new Canal();
        canal.setNombre(request.nombre());
        canal.setDescripcion(request.descripcion());
        canal.setUsuario(usuario);

        return CanalResponse.desde(repository.save(canal));
    }

    @Transactional(readOnly = true)
    public CanalResponse buscarPorId(Long id){
        return CanalResponse.desde(obtener(id));
    }

    @Transactional(readOnly = true)
    public CanalResponse buscarPorUsuario(Long usuarioId){
        Canal canal = repository.findByUsuarioId(usuarioId)
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe un canal para el usuario con ID: " + usuarioId));

        return CanalResponse.desde(canal);
    }

    @Transactional
    public CanalResponse actualizar(Long id, CanalRequest request){
        Canal canal = obtener(id);

        if (!canal.getUsuario().getId().equals(request.usuarioId())){
            throw new ConflictoException("No se puede cambiar el dueño del canal");
        }
        if (repository.existsByNombreAndIdNot(request.nombre(), id)){
            throw new ConflictoException("Ya existe un canal con ese nombre");
        }

        canal.setNombre(request.nombre());
        canal.setDescripcion(request.descripcion());

        return CanalResponse.desde(canal);
    }

    private Canal obtener(Long id){
        return repository.findById(id)
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe un canal con ese ID: " + id));
    }
}
