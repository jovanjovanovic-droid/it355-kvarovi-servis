package rs.it355.kvarovi.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import rs.it355.kvarovi.dto.NovaPrijavaZahtev;
import rs.it355.kvarovi.dto.PromenaStatusaZahtev;
import rs.it355.kvarovi.exception.ResursNijePronadjenException;
import rs.it355.kvarovi.model.Korisnik;
import rs.it355.kvarovi.model.KomentarPrijave;
import rs.it355.kvarovi.model.PrijavaKvara;
import rs.it355.kvarovi.model.StatusIstorija;
import rs.it355.kvarovi.repository.KorisnikRepository;
import rs.it355.kvarovi.service.PrijavaKvaraService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/prijave")
public class PrijavaKvaraController {

    private final PrijavaKvaraService prijavaService;
    private final KorisnikRepository korisnikRepository;

    public PrijavaKvaraController(PrijavaKvaraService prijavaService, KorisnikRepository korisnikRepository) {
        this.prijavaService = prijavaService;
        this.korisnikRepository = korisnikRepository;
    }

    /** Izvlači ulogovanog Korisnika (entitet) iz Spring Security konteksta. */
    private Korisnik trenutniKorisnik(Authentication auth) {
        return korisnikRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new ResursNijePronadjenException("Ulogovani korisnik ne postoji u bazi."));
    }

    @GetMapping
    public List<PrijavaKvara> sve() {
        return prijavaService.sve();
    }

    @GetMapping("/{id}")
    public PrijavaKvara jedna(@PathVariable Long id) {
        return prijavaService.nadji(id);
    }

    @PostMapping
    public ResponseEntity<PrijavaKvara> kreiraj(@Valid @RequestBody NovaPrijavaZahtev zahtev,
                                                 Authentication auth) {
        Korisnik korisnik = trenutniKorisnik(auth);
        return ResponseEntity.ok(prijavaService.kreiraj(zahtev, korisnik));
    }

    @PostMapping("/{id}/preuzmi")
    @PreAuthorize("hasAnyRole('TEHNICAR','ADMIN')")
    public ResponseEntity<PrijavaKvara> preuzmi(@PathVariable Long id, Authentication auth) {
        Korisnik tehnicar = trenutniKorisnik(auth);
        return ResponseEntity.ok(prijavaService.preuzmi(id, tehnicar));
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('TEHNICAR','ADMIN')")
    public ResponseEntity<PrijavaKvara> promeniStatus(@PathVariable Long id,
                                                       @Valid @RequestBody PromenaStatusaZahtev zahtev,
                                                       Authentication auth) {
        Korisnik izvrsilac = trenutniKorisnik(auth);
        return ResponseEntity.ok(prijavaService.promeniStatus(id, zahtev.getNoviStatus(), izvrsilac));
    }

    @PostMapping("/{id}/komentari")
    public ResponseEntity<KomentarPrijave> dodajKomentar(@PathVariable Long id,
                                                          @RequestBody Map<String, String> telo,
                                                          Authentication auth) {
        Korisnik autor = trenutniKorisnik(auth);
        String tekst = telo.getOrDefault("tekst", "");
        return ResponseEntity.ok(prijavaService.dodajKomentar(id, tekst, autor));
    }

    @GetMapping("/{id}/komentari")
    public List<KomentarPrijave> komentari(@PathVariable Long id) {
        return prijavaService.komentari(id);
    }

    @GetMapping("/{id}/istorija")
    public List<StatusIstorija> istorija(@PathVariable Long id) {
        return prijavaService.istorijaStatusa(id);
    }
}
