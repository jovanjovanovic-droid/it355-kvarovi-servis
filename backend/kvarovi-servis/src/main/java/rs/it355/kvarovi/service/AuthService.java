package rs.it355.kvarovi.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rs.it355.kvarovi.dto.JwtOdgovor;
import rs.it355.kvarovi.dto.LoginZahtev;
import rs.it355.kvarovi.dto.RegistracijaZahtev;
import rs.it355.kvarovi.exception.NevalidnaOperacijaException;
import rs.it355.kvarovi.model.Korisnik;
import rs.it355.kvarovi.repository.KorisnikRepository;
import rs.it355.kvarovi.security.CustomUserDetails;
import rs.it355.kvarovi.security.JwtUtil;

@Service
public class AuthService {

    private final KorisnikRepository korisnikRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthService(KorisnikRepository korisnikRepository, PasswordEncoder passwordEncoder,
                        AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.korisnikRepository = korisnikRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @Transactional
    public JwtOdgovor registruj(RegistracijaZahtev zahtev) {
        if (korisnikRepository.existsByUsername(zahtev.getUsername())) {
            throw new NevalidnaOperacijaException("Korisničko ime je već zauzeto.");
        }
        if (korisnikRepository.existsByEmail(zahtev.getEmail())) {
            throw new NevalidnaOperacijaException("Email je već registrovan.");
        }

        Korisnik korisnik = new Korisnik(
                zahtev.getUsername(),
                passwordEncoder.encode(zahtev.getLozinka()), // lozinka se NIKAD ne čuva kao plain text
                zahtev.getEmail(),
                zahtev.getImePrezime(),
                zahtev.getUloga()
        );
        korisnikRepository.save(korisnik);

        CustomUserDetails userDetails = new CustomUserDetails(korisnik);
        String token = jwtUtil.generisiToken(userDetails);
        return new JwtOdgovor(token, korisnik.getUsername(), korisnik.getUloga().name());
    }

    public JwtOdgovor prijaviSe(LoginZahtev zahtev) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(zahtev.getUsername(), zahtev.getLozinka())
        );

        Korisnik korisnik = korisnikRepository.findByUsername(zahtev.getUsername())
                .orElseThrow(() -> new NevalidnaOperacijaException("Korisnik ne postoji."));

        CustomUserDetails userDetails = new CustomUserDetails(korisnik);
        String token = jwtUtil.generisiToken(userDetails);
        return new JwtOdgovor(token, korisnik.getUsername(), korisnik.getUloga().name());
    }
}
