package com.example.taas.nextupinfrastructure.error;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.example.taas.nextupinfrastructure.exceptions.NotFoundException;
import com.example.taas.nextupinfrastructure.exceptions.BadRequestException;
import com.example.taas.nextupinfrastructure.exceptions.ConflictException;

@RestControllerAdvice
public class GlobalErrorHandler {
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorDTO> handleNotFound(NotFoundException ex, HttpServletRequest req) {
        return toResponse(HttpStatus.NOT_FOUND, ex, req);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorDTO> handleBadRequest(BadRequestException ex, HttpServletRequest req) {
        return toResponse(HttpStatus.BAD_REQUEST, ex, req);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorDTO> handleConflict(ConflictException ex, HttpServletRequest req) {
        return toResponse(HttpStatus.CONFLICT, ex, req);
    }

    private ResponseEntity<ErrorDTO> toResponse(HttpStatus status, Exception ex, HttpServletRequest req) {
        return ResponseEntity.status(status).body(new ErrorDTO(
                status.value(),
                status.getReasonPhrase(),
                ex.getMessage(),
                req.getRequestURI()
        ));
    }
}
