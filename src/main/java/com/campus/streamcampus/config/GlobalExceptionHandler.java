package com.campus.streamcampus.config;

import com.campus.streamcampus.dto.ErrorResponse;
import com.campus.streamcampus.exception.ConflictoException;
import com.campus.streamcampus.exception.RecursoNoEncontradoException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 400: datos inválidos en el body
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> datosInvalidos(MethodArgumentNotValidException ex, HttpServletRequest request){
        Map<String, String> errores = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errores.put(error.getField(), error.getDefaultMessage()));

        return responder(HttpStatus.BAD_REQUEST, "Datos inválidos", request, errores);
    }

    // 400: falta un parámetro en la URL
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponse> faltaParametro(MissingServletRequestParameterException ex, HttpServletRequest request){
        return responder(HttpStatus.BAD_REQUEST, "Falta el parámetro: " + ex.getParameterName(), request, Map.of());
    }

    // 404: no existe
    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<ErrorResponse> noEncontrado(RecursoNoEncontradoException ex, HttpServletRequest request){
        return responder(HttpStatus.NOT_FOUND, ex.getMessage(), request, Map.of());
    }

    // 409: choca con algo que ya existe
    @ExceptionHandler(ConflictoException.class)
    public ResponseEntity<ErrorResponse> conflicto(ConflictoException ex, HttpServletRequest request){
        return responder(HttpStatus.CONFLICT, ex.getMessage(), request, Map.of());
    }

    // 409: la base de datos rechazó el registro (unique o llave foránea)
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> integridad(DataIntegrityViolationException ex, HttpServletRequest request){
        return responder(HttpStatus.CONFLICT, "El registro ya existe o está en uso", request, Map.of());
    }

    // Sergio aqui van tus excepciones

    private ResponseEntity<ErrorResponse> responder(HttpStatus status, String mensaje,
                                                    HttpServletRequest request, Map<String, String> errores){
        ErrorResponse body = new ErrorResponse(LocalDateTime.now(), status.value(), status.getReasonPhrase(),
                mensaje, request.getRequestURI(), errores);

        return ResponseEntity.status(status).body(body);
    }
}
