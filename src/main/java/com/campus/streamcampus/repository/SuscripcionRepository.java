package com.campus.streamcampus.repository;

import com.campus.streamcampus.entity.Suscripcion;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SuscripcionRepository extends JpaRepository<Suscripcion, Long> {

    boolean existsByUsuarioIdAndCanalId(Long usuarioId, Long canalId);

    Optional<Suscripcion> findByUsuarioIdAndCanalId(Long usuarioId, Long canalId);

    // Trae el canal en la misma consulta
    @EntityGraph(attributePaths = "canal")
    List<Suscripcion> findByUsuarioId(Long usuarioId);
}
