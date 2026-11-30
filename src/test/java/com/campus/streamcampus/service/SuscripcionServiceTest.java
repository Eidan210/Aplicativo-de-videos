package com.campus.streamcampus.service;

import com.campus.streamcampus.entity.Canal;
import com.campus.streamcampus.entity.Usuario;
import com.campus.streamcampus.exception.ConflictoException;
import com.campus.streamcampus.repository.CanalRepository;
import com.campus.streamcampus.repository.SuscripcionRepository;
import com.campus.streamcampus.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class SuscripcionServiceTest {

    private final SuscripcionRepository repository = mock(SuscripcionRepository.class);
    private final UsuarioRepository usuarioRepository = mock(UsuarioRepository.class);
    private final CanalRepository canalRepository = mock(CanalRepository.class);
    private final SuscripcionService service = new SuscripcionService(repository, usuarioRepository, canalRepository);

    @Test
    void noPermiteSuscribirseDosVeces() {
        when(canalRepository.findById(1L)).thenReturn(Optional.of(new Canal()));
        when(usuarioRepository.findById(2L)).thenReturn(Optional.of(new Usuario()));
        when(repository.existsByUsuarioIdAndCanalId(2L, 1L)).thenReturn(true);

        assertThrows(ConflictoException.class, () -> service.suscribir(1L, 2L));

        verify(repository, never()).save(any());
    }
}
