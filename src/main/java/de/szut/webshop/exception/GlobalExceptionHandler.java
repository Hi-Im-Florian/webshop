package de.szut.webshop.exception;

import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({EntityNotFoundException.class, MethodArgumentNotValidException.class, Exception.class})
    public ResponseEntity<ProblemDetail> handleAllExceptions(Exception ex, HttpServletRequest request) {
        ProblemDetail detail = switch (ex) {
            case EntityNotFoundException e ->
                    createProblemDetail(HttpStatus.NOT_FOUND, e, request, "Entity not found");
            case MethodArgumentNotValidException e -> handleValidationException(e, request);
            default -> createProblemDetail(HttpStatus.INTERNAL_SERVER_ERROR, ex, request, "Internal server error");
        };
        return ResponseEntity.status(detail.getStatus()).body(detail);
    }

    private ProblemDetail createProblemDetail(HttpStatus status, Exception ex, HttpServletRequest request, String title) {
        String message = ex != null && ex.getMessage() != null ? ex.getMessage() : title;
        ProblemDetail detail = ProblemDetail.forStatusAndDetail(status, message);
        detail.setTitle(title);
        detail.setInstance(URI.create(request.getRequestURI()));
        return detail;
    }

    private ProblemDetail handleValidationException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        ProblemDetail detail = createProblemDetail(HttpStatus.BAD_REQUEST, ex, request, "Validation failed");
        detail.setDetail("One or more fields are invalid");
        List<ValidationErrorMessage> errors = ex.getBindingResult().getFieldErrors().stream()
                .map(fe -> new ValidationErrorMessage(fe.getField(), fe.getDefaultMessage()))
                .toList();
        detail.setProperty("errors", errors);
        return detail;
    }
}
