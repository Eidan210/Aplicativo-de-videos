package com.campus.streamcampus.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@Getter
@Setter
// Un usuario solo se suscribe una vez a cada canal
@Table(name = "suscripciones",
        uniqueConstraints = @UniqueConstraint(columnNames = {"usuario_id", "canal_id"}))
public class Suscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "canal_id", nullable = false)
    private Canal canal;

    @Column(name = "fecha_suscripcion", nullable = false, updatable = false)
    private LocalDateTime fechaSuscripcion;

    @PrePersist
    void alCrear(){
        this.fechaSuscripcion = LocalDateTime.now();
    }
}
