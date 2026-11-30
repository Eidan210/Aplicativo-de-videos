package com.campus.streamcampus.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "reacciones",
        uniqueConstraints = @UniqueConstraint(columnNames = {"usuario_id", "video_id"}))
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Reaccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoReaccion tipo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "video_id", nullable = false)
    private Video video;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    public Reaccion(TipoReaccion tipo, Video video, Usuario usuario) {
        this.tipo = tipo;
        this.video = video;
        this.usuario = usuario;
    }

    public void cambiarTipo(TipoReaccion tipo) {
        this.tipo = tipo;
    }
}
