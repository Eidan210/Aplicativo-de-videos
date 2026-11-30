package com.campus.streamcampus.repository;

import com.campus.streamcampus.entity.Comentario;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {

    @EntityGraph(attributePaths = "usuario")
    List<Comentario> findByVideoId(Long videoId);

    void deleteByVideoId(Long videoId);
}
