package com.campus.streamcampus.service;

import com.campus.streamcampus.dto.VideoRequest;
import com.campus.streamcampus.dto.VideoResponse;
import com.campus.streamcampus.entity.Canal;
import com.campus.streamcampus.entity.Categoria;
import com.campus.streamcampus.entity.Video;
import com.campus.streamcampus.entity.Visibilidad;
import com.campus.streamcampus.exception.ConflictoException;
import com.campus.streamcampus.exception.RecursoNoEncontradoException;
import com.campus.streamcampus.repository.CanalRepository;
import com.campus.streamcampus.repository.CategoriaRepository;
import com.campus.streamcampus.repository.ComentarioRepository;
import com.campus.streamcampus.repository.ReaccionRepository;
import com.campus.streamcampus.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VideoService {

    private final VideoRepository repository;
    private final CategoriaRepository categoriaRepository;
    private final CanalRepository canalRepository;
    private final ComentarioRepository comentarioRepository;
    private final ReaccionRepository reaccionRepository;

    @Transactional
    public VideoResponse crear(VideoRequest request){
        Categoria categoria = obtenerCategoria(request.categoriaId());
        Canal canal = canalRepository.findById(request.canalId())
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe un canal con ese ID: " + request.canalId()));

        Video video = new Video(request.titulo().strip(), request.descripcion(), request.url(),
                request.duracion(), request.visibilidad(), categoria, canal);

        return VideoResponse.desde(repository.save(video));
    }

    // El listado solo muestra videos publicos; los no listados se ven por su ID
    @Transactional(readOnly = true)
    public List<VideoResponse> listar(Long categoriaId, Long canalId){
        return repository.buscar(Visibilidad.PUBLICO, categoriaId, canalId).stream()
                .map(VideoResponse::desde)
                .toList();
    }

    @Transactional(readOnly = true)
    public VideoResponse buscarPorId(Long id){
        return VideoResponse.desde(obtener(id));
    }

    @Transactional
    public VideoResponse actualizar(Long id, VideoRequest request){
        Video video = obtener(id);

        if (!video.getCanal().getId().equals(request.canalId())){
            throw new ConflictoException("No se puede cambiar el canal del video");
        }

        video.actualizar(request.titulo().strip(), request.descripcion(), request.url(),
                request.duracion(), request.visibilidad(), obtenerCategoria(request.categoriaId()));

        return VideoResponse.desde(video);
    }

    @Transactional
    public void eliminar(Long id){
        Video video = obtener(id);

        comentarioRepository.deleteByVideoId(id);
        reaccionRepository.deleteByVideoId(id);
        repository.delete(video);
    }

    @Transactional
    public VideoResponse sumarVista(Long id){
        if (repository.sumarVista(id) == 0){
            throw new RecursoNoEncontradoException("No existe un video con ese ID: " + id);
        }

        return VideoResponse.desde(obtener(id));
    }

    private Video obtener(Long id){
        return repository.findById(id)
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe un video con ese ID: " + id));
    }

    private Categoria obtenerCategoria(Long id){
        return categoriaRepository.findById(id)
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe una categoria con ese ID: " + id));
    }
}
