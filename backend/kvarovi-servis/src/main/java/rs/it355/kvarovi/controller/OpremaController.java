package rs.it355.kvarovi.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rs.it355.kvarovi.model.Oprema;
import rs.it355.kvarovi.service.OpremaService;

import java.util.List;

@RestController
@RequestMapping("/api/oprema")
public class OpremaController {

    private final OpremaService opremaService;

    public OpremaController(OpremaService opremaService) {
        this.opremaService = opremaService;
    }

    @GetMapping
    public List<Oprema> sve() {
        return opremaService.sve();
    }

    @GetMapping("/{id}")
    public Oprema jedna(@PathVariable Long id) {
        return opremaService.nadji(id);
    }

    @PostMapping
    public ResponseEntity<Oprema> dodaj(@Valid @RequestBody Oprema oprema) {
        return ResponseEntity.ok(opremaService.dodaj(oprema));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Oprema> azuriraj(@PathVariable Long id, @Valid @RequestBody Oprema oprema) {
        return ResponseEntity.ok(opremaService.azuriraj(id, oprema));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> obrisi(@PathVariable Long id) {
        opremaService.obrisi(id);
        return ResponseEntity.noContent().build();
    }
}
