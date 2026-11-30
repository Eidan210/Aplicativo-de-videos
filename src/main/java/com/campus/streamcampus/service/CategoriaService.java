package com.campus.streamcampus.service;

import com.campus.streamcampus.dto.CategoriaRequest;
import com.campus.streamcampus.dto.CategoriaResponse;
import com.campus.streamcampus.entity.Categoria;
import com.campus.streamcampus.exception.ConflictoException;
import com.campus.streamcampus.exception.RecursoNoEncontradoException;
import com.campus.streamcampus.repository.CategoriaRepository;
import com.campus.streamcampus.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository repository;
    private final VideoRepository videoRepository;

    @Transactional
    public CategoriaResponse crear(CategoriaRequest request){
        Categoria categoria = new Categoria(request.nombre().strip());

        return CategoriaResponse.desde(repository.save(categoria));
    }

    @Transactional(readOnly = true)
    public List<CategoriaResponse> listar(){
        return repository.findAll().stream()
                .map(CategoriaResponse::desde)
                .toList();
    }

    @Transactional(readOnly = true)
    public CategoriaResponse buscarPorId(Long id){
        return CategoriaResponse.desde(obtener(id));
    }

    @Transactional
    public CategoriaResponse actualizar(Long id, CategoriaRequest request){
        Categoria categoria = obtener(id);
        categoria.actualizar(request.nombre().strip());

        return CategoriaResponse.desde(categoria);
    }

    @Transactional
    public void eliminar(Long id){
        Categoria categoria = obtener(id);

        if (videoRepository.existsByCategoriaId(id)){
            throw new ConflictoException("No se puede eliminar una categoria que tiene videos");
        }

        repository.delete(categoria);
    }

    private Categoria obtener(Long id){
        return repository.findById(id)
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe una categoria con ese ID: " + id));
    }
}
