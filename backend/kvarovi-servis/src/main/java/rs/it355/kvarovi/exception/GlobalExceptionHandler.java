package rs.it355.kvarovi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResursNijePronadjenException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(ResursNijePronadjenException ex) {
        return telo(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(NevalidnaOperacijaException.class)
    public ResponseEntity<Map<String, Object>> handleInvalid(NevalidnaOperacijaException ex) {
        return telo(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<Map<String, Object>> handleAuth(AuthenticationException ex) {
        return telo(HttpStatus.UNAUTHORIZED, "Pogrešno korisničko ime ili lozinka.");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex) {
        String poruka = ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .orElse("Nevalidan zahtev.");
        return telo(HttpStatus.BAD_REQUEST, poruka);
    }

    private ResponseEntity<Map<String, Object>> telo(HttpStatus status, String poruka) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", status.value());
        body.put("poruka", poruka);
        return ResponseEntity.status(status).body(body);
    }
}
