package rs.it355.kvarovi.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rs.it355.kvarovi.exception.ResursNijePronadjenException;
import rs.it355.kvarovi.model.Oprema;
import rs.it355.kvarovi.repository.OpremaRepository;

import java.util.List;

@Service
public class OpremaService {

    private final OpremaRepository opremaRepository;

    public OpremaService(OpremaRepository opremaRepository) {
        this.opremaRepository = opremaRepository;
    }

    public List<Oprema> sve() {
        return opremaRepository.findAll();
    }

    public Oprema nadji(Long id) {
        return opremaRepository.findById(id)
                .orElseThrow(() -> new ResursNijePronadjenException("Oprema sa id " + id + " ne postoji."));
    }

    @Transactional
    public Oprema dodaj(Oprema oprema) {
        return opremaRepository.save(oprema);
    }

    @Transactional
    public Oprema azuriraj(Long id, Oprema izmene) {
        Oprema oprema = nadji(id);
        oprema.setNaziv(izmene.getNaziv());
        oprema.setTip(izmene.getTip());
        oprema.setLokacija(izmene.getLokacija());
        oprema.setInventarniBroj(izmene.getInventarniBroj());
        return oprema;
    }

    @Transactional
    public void obrisi(Long id) {
        if (!opremaRepository.existsById(id)) {
            throw new ResursNijePronadjenException("Oprema sa id " + id + " ne postoji.");
        }
        opremaRepository.deleteById(id);
    }
}
