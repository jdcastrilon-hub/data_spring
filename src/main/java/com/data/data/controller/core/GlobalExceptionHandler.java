package com.data.data.controller.core;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.data.data.pojos.core.ApiError;
import com.data.data.pojos.core.ApiResponse;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        List<ApiError> errors = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> new ApiError("VALIDATION_ERROR", error.getField(), error.getDefaultMessage()))
                .collect(Collectors.toList());

        ApiResponse<?> response = new ApiResponse<>("error", "Error de validación.", null, errors);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<?>> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
        String errorMessage = "Error de integridad de datos.";
        
        // Puedes intentar extraer el mensaje de la base de datos para hacerlo más específico
        String dbMessage = ex.getMostSpecificCause().getMessage();
        System.out.println("****************************");
        System.out.println(dbMessage);
        if (dbMessage != null && dbMessage.contains("violates unique constraint")) {
            errorMessage = "Ya existe un registro con el mismo valor. Por favor, revisa la información.";
        }else if(dbMessage != null && dbMessage.contains("el valor nulo en la columna")) {
            errorMessage = "Esta registrando un valor null";
        }

        ApiError apiError = new ApiError("ERROR_SQL", "SQL", errorMessage);
        List<ApiError> errors = Collections.singletonList(apiError);

        ApiResponse<?> response = new ApiResponse<>("error", "Error al guardar el registro.", null, errors);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

}
