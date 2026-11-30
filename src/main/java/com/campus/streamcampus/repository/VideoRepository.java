package com.campus.streamcampus.repository;

import com.campus.streamcampus.entity.Video;
import com.campus.streamcampus.entity.Visibilidad;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface VideoRepository extends JpaRepository<Video, Long> {

    @Override
    @EntityGraph(attributePaths = {"categoria", "canal"})
    Optional<Video> findById(Long id);

    // Los filtros son opcionales: si llegan en null no se aplican
    @EntityGraph(attributePaths = {"categoria", "canal"})
    @Query("""
            select v from Video v
            where v.visibilidad = :visibilidad
              and (:categoriaId is null or v.categoria.id = :categoriaId)
              and (:canalId is null or v.canal.id = :canalId)
            """)
    List<Video> buscar(Visibilidad visibilidad, Long categoriaId, Long canalId);

    boolean existsByCategoriaId(Long categoriaId);

    // Suma en la base de datos para no perder vistas con peticiones simultaneas
    @Modifying(clearAutomatically = true)
    @Query("update Video v set v.vistas = v.vistas + 1 where v.id = :id")
    int sumarVista(Long id);
}
