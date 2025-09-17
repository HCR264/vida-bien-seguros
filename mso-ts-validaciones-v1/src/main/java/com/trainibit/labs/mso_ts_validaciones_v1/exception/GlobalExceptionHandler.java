package com.trainibit.labs.mso_ts_validaciones_v1.exception;

import com.trainibit.labs.mso_ts_validaciones_v1.dto.response.ErrorValidationError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler extends RuntimeException {

    @ExceptionHandler(ErrorValidacionException.class)
    public ResponseEntity<ErrorValidationError> handleErrorValidacionException(ErrorValidacionException e) {
        ErrorValidationError error = new ErrorValidationError(401, e.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
    }
}
