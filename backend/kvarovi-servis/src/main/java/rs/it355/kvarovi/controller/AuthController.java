package rs.it355.kvarovi.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rs.it355.kvarovi.dto.JwtOdgovor;
import rs.it355.kvarovi.dto.LoginZahtev;
import rs.it355.kvarovi.dto.RegistracijaZahtev;
import rs.it355.kvarovi.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/registracija")
    public ResponseEntity<JwtOdgovor> registracija(@Valid @RequestBody RegistracijaZahtev zahtev) {
        return ResponseEntity.ok(authService.registruj(zahtev));
    }

    @PostMapping("/login")
    public ResponseEntity<JwtOdgovor> login(@Valid @RequestBody LoginZahtev zahtev) {
        return ResponseEntity.ok(authService.prijaviSe(zahtev));
    }
}
