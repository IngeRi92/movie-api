package com.example.movies_api.exception;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.orm.jpa.JpaSystemException;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleNotFound(ResourceNotFoundException ex) {
        return new ErrorResponse(ex.getMessage(), null);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleIllegalArgument(IllegalArgumentException ex) {
        return new ErrorResponse(ex.getMessage(), null);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errors.putIfAbsent(error.getField(), error.getDefaultMessage()));
        return new ErrorResponse("Validation failed", errors);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        return new ErrorResponse("Invalid parameter: " + ex.getName(), null);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleMissingParam(MissingServletRequestParameterException ex) {
        return new ErrorResponse("Missing query parameter: " + ex.getParameterName(), null);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleNotReadable(HttpMessageNotReadableException ex) {
        String message = ex.getMessage();

        if (message != null && message.contains("id")) {
            return new ErrorResponse("Field 'id' is read-only and cannot be set", null);
        }

        if (message != null && message.contains("birthDate")) {
            return new ErrorResponse("Invalid birthDate format. Use ISO 8601 format (YYYY-MM-DD)", null);
        }

        if (message != null && message.contains("LocalDate")) {
            return new ErrorResponse("Invalid date format. Use ISO 8601 format (YYYY-MM-DD)", null);
        }

        return new ErrorResponse("Malformed JSON request", null);
    }

    @ExceptionHandler(BadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleBadRequest(BadRequestException ex) {
        return new ErrorResponse(ex.getMessage(), null);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleDataIntegrity(DataIntegrityViolationException ex) {
        return new ErrorResponse("Database constraint violated (maybe duplicate value).", null);
    }

    @ExceptionHandler(jakarta.validation.ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleBeanValidation(jakarta.validation.ConstraintViolationException ex) {
        Map<String, String> errors = new LinkedHashMap<>();

        ex.getConstraintViolations().forEach(v -> {
            String path = v.getPropertyPath().toString();
            String field = path.contains(".") ? path.substring(path.lastIndexOf('.') + 1) : path;
            errors.put(field, v.getMessage());
        });

        return new ErrorResponse("Validation failed", errors);
    }

    @ExceptionHandler(TransactionSystemException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleTxValidation(TransactionSystemException ex) {
        Throwable cause = ex.getMostSpecificCause();

        while (cause != null) {
            if (cause instanceof jakarta.validation.ConstraintViolationException ve) {
                Map<String, String> errors = new LinkedHashMap<>();
                ve.getConstraintViolations().forEach(v -> {
                    String path = v.getPropertyPath().toString();
                    String field = path.contains(".") ? path.substring(path.lastIndexOf('.') + 1) : path;
                    errors.put(field, v.getMessage());
                });
                return new ErrorResponse("Validation failed", errors);
            }
            cause = cause.getCause();
        }

        return new ErrorResponse("Validation failed", null);
    }

    @ExceptionHandler(JpaSystemException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleJpaSystem(JpaSystemException ex) {
        Throwable cause = ex.getMostSpecificCause();

        while (cause != null) {
            if (cause instanceof jakarta.validation.ConstraintViolationException ve) {
                Map<String, String> errors = new LinkedHashMap<>();
                ve.getConstraintViolations().forEach(v -> {
                    String path = v.getPropertyPath().toString();
                    String field = path.contains(".") ? path.substring(path.lastIndexOf('.') + 1) : path;
                    errors.put(field, v.getMessage());
                });
                return new ErrorResponse("Validation failed", errors);
            }
            cause = cause.getCause();
        }

        String msg = ex.getMostSpecificCause() != null ? ex.getMostSpecificCause().getMessage() : ex.getMessage();
        if (msg != null && msg.contains("SQLITE_CONSTRAINT_UNIQUE")) {
            return new ErrorResponse("Database constraint violated (duplicate value).", null);
        }

        return new ErrorResponse("Database constraint violated.", null);
    }

    @ExceptionHandler(org.hibernate.exception.ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleHibernateConstraint(org.hibernate.exception.ConstraintViolationException ex) {
        return new ErrorResponse("Database constraint violated (maybe duplicate value).", null);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse handleAny(Exception ex) {
        return new ErrorResponse("Unexpected error occurred.", null);
    }

    public record ErrorResponse(String message, Map<String, String> fieldErrors) {
    }
}
