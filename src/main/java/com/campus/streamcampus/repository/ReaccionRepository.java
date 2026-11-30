package com.campus.streamcampus.repository;

import com.campus.streamcampus.entity.Reaccion;
import com.campus.streamcampus.entity.TipoReaccion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReaccionRepository extends JpaRepository<Reaccion, Long> {

    long countByVideoIdAndTipo(Long videoId, TipoReaccion tipo);

    Optional<Reaccion> findByUsuarioIdAndVideoId(Long usuarioId, Long videoId);

    void deleteByVideoId(Long videoId);
}
