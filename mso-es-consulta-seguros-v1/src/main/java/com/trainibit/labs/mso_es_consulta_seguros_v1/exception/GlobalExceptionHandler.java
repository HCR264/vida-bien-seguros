package com.trainibit.labs.mso_es_consulta_seguros_v1.exception;

import com.trainibit.labs.mso_es_consulta_seguros_v1.dto.response.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler extends RuntimeException {

    @ExceptionHandler(IdentificadorInvalidoException.class)
    public ResponseEntity<ErrorResponse> handleIdentificadorInvalidoException(IdentificadorInvalidoException e) {
        ErrorResponse error = new ErrorResponse(400, e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(IdentificadorNoEncontradoException.class)
    public ResponseEntity<ErrorResponse> handleIdentificadorNoEncontroException(IdentificadorNoEncontradoException e) {
        ErrorResponse error = new ErrorResponse(404, e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
