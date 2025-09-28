package com.example.CoreProject.Core.Exceptions;

import com.example.CoreProject.Core.Results.DataResult;
import com.example.CoreProject.Core.Results.Result;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.ArrayList;
import java.util.List;

/**
 * Global exception handler - Tüm uygulama genelindeki hataları yakalar
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<DataResult<Object>> handleBusinessException(BusinessException ex) {
        DataResult<Object> result = DataResult.errorData(ex.getMessage());
        return ResponseEntity.badRequest().body(result);
    }

    @ExceptionHandler(ValidationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<DataResult<Object>> handleValidationException(ValidationException ex) {
        DataResult<Object> result = DataResult.errorData(ex.getMessage());
        return ResponseEntity.badRequest().body(result);
    }

    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<DataResult<Object>> handleNotFoundException(NotFoundException ex) {
        DataResult<Object> result = DataResult.errorData(ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<DataResult<Object>> handleValidationErrors(MethodArgumentNotValidException ex) {
        List<String> errors = new ArrayList<>();

        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.add(fieldName + ": " + errorMessage);
        });

        DataResult<Object> result = DataResult.errorData("Validation hatası", errors);
        return ResponseEntity.badRequest().body(result);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<DataResult<Object>> handleIllegalArgumentException(IllegalArgumentException ex) {
        DataResult<Object> result = DataResult.errorData("Geçersiz parametre: " + ex.getMessage());
        return ResponseEntity.badRequest().body(result);
    }

    @ExceptionHandler(NullPointerException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<DataResult<Object>> handleNullPointerException(NullPointerException ex) {
        DataResult<Object> result = DataResult.errorData("Beklenmeyen bir hata oluştu. Lütfen tekrar deneyin.");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(result);
    }

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<DataResult<Object>> handleRuntimeException(RuntimeException ex) {
        DataResult<Object> result = DataResult.errorData("Sistem hatası: " + ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(result);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<DataResult<Object>> handleGenericException(Exception ex) {
        DataResult<Object> result = DataResult.errorData("Beklenmeyen bir hata oluştu: " + ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(result);
    }
}
