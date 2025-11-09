package com.smartordermanagement.paymentservice.Exception;

import com.smartordermanagement.paymentservice.Model.ErrorDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

//@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handle validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDto<Map<String, String>>> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String field = ((FieldError) error).getField();
            String message = error.getDefaultMessage();
            errors.put(field, message);
        });

        return ResponseEntity.badRequest()
                .body(new ErrorDto<>(HttpStatus.BAD_REQUEST.value(),
                        "Validation failed", errors));
    }

    @ExceptionHandler(PaymentNotFoundException.class)
    public ResponseEntity<ErrorDto<String>> handlePaymentNotFound(PaymentNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorDto<>(HttpStatus.NOT_FOUND.value(),
                        ex.getMessage(), null));
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto<String>> handleAllExceptions(HttpServletRequest request, Exception ex) {
        String uri = request.getRequestURI();

        if (uri.contains("/swagger") || uri.contains("/v3/api-docs") || uri.contains("/webjars")) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorDto<>(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        "Internal server error: " + ex.getMessage(), null));
    }
}
