package com.campus.streamcampus.service;

import com.campus.streamcampus.dto.UsuarioRequest;
import com.campus.streamcampus.dto.UsuarioResponse;
import com.campus.streamcampus.entity.Usuario;
import com.campus.streamcampus.exception.ConflictoException;
import com.campus.streamcampus.exception.RecursoNoEncontradoException;
import com.campus.streamcampus.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Base64;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;

    @Transactional
    public UsuarioResponse crear(UsuarioRequest request){
        if (repository.existsByEmail(request.email())){
            throw new ConflictoException("Ya existe un usuario con ese email");
        }

        Usuario usuario = new Usuario();
        copiarDatos(request, usuario);

        return UsuarioResponse.desde(repository.save(usuario));
    }

    @Transactional(readOnly = true)
    public UsuarioResponse buscarPorId(Long id){
        return UsuarioResponse.desde(obtener(id));
    }

    @Transactional
    public UsuarioResponse actualizar(Long id, UsuarioRequest request){
        Usuario usuario = obtener(id);

        if (repository.existsByEmailAndIdNot(request.email(), id)){
            throw new ConflictoException("Ya existe un usuario con ese email");
        }

        copiarDatos(request, usuario);

        return UsuarioResponse.desde(usuario);
    }

    private Usuario obtener(Long id){
        return repository.findById(id)
                .orElseThrow(()-> new RecursoNoEncontradoException("No existe un usuario con ese ID: " + id));
    }

    private void copiarDatos(UsuarioRequest request, Usuario usuario){
        usuario.setNombre(request.nombre());
        usuario.setEmail(request.email());
        usuario.setPassword(cifrar(request.password()));
    }

    // La contraseña no se guarda en texto plano: queda como salt:hash
    private String cifrar(String password){
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        try {
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 600_000, 256);
            byte[] hash = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();

            Base64.Encoder base64 = Base64.getEncoder();
            return base64.encodeToString(salt) + ":" + base64.encodeToString(hash);
        } catch (GeneralSecurityException e){
            throw new IllegalStateException("No se pudo cifrar la contraseña", e);
        }
    }
}
