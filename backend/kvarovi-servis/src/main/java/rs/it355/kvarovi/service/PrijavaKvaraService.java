package rs.it355.kvarovi.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rs.it355.kvarovi.dto.NovaPrijavaZahtev;
import rs.it355.kvarovi.exception.NevalidnaOperacijaException;
import rs.it355.kvarovi.exception.ResursNijePronadjenException;
import rs.it355.kvarovi.model.*;
import rs.it355.kvarovi.repository.KomentarPrijaveRepository;
import rs.it355.kvarovi.repository.OpremaRepository;
import rs.it355.kvarovi.repository.PrijavaKvaraRepository;
import rs.it355.kvarovi.repository.StatusIstorijaRepository;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Centralna poslovna logika sistema: kreiranje prijava, promena statusa
 * kroz životni ciklus (uz automatsko logovanje u StatusIstorija), dodela
 * tehničara i dodavanje komentara.
 */
@Service
public class PrijavaKvaraService {

    /**
     * Dozvoljeni prelazi statusa - poslovno pravilo koje sprečava
     * nelogične skokove (npr. iz PRIJAVLJENO direktno u RESENO bez obrade).
     */
    private static final Map<StatusPrijave, Set<StatusPrijave>> DOZVOLJENI_PRELAZI = Map.of(
            StatusPrijave.PRIJAVLJENO, Set.of(StatusPrijave.U_OBRADI, StatusPrijave.ODBIJENO),
            StatusPrijave.U_OBRADI, Set.of(StatusPrijave.RESENO, StatusPrijave.ODBIJENO),
            StatusPrijave.RESENO, Set.of(),
            StatusPrijave.ODBIJENO, Set.of()
    );

    private final PrijavaKvaraRepository prijavaRepository;
    private final OpremaRepository opremaRepository;
    private final KomentarPrijaveRepository komentarRepository;
    private final StatusIstorijaRepository statusIstorijaRepository;

    public PrijavaKvaraService(PrijavaKvaraRepository prijavaRepository,
                                OpremaRepository opremaRepository,
                                KomentarPrijaveRepository komentarRepository,
                                StatusIstorijaRepository statusIstorijaRepository) {
        this.prijavaRepository = prijavaRepository;
        this.opremaRepository = opremaRepository;
        this.komentarRepository = komentarRepository;
        this.statusIstorijaRepository = statusIstorijaRepository;
    }

    public List<PrijavaKvara> sve() {
        return prijavaRepository.findAll();
    }

    public PrijavaKvara nadji(Long id) {
        return prijavaRepository.findById(id)
                .orElseThrow(() -> new ResursNijePronadjenException("Prijava sa id " + id + " ne postoji."));
    }

    @Transactional
    public PrijavaKvara kreiraj(NovaPrijavaZahtev zahtev, Korisnik prijavio) {
        Oprema oprema = opremaRepository.findById(zahtev.getOpremaId())
                .orElseThrow(() -> new ResursNijePronadjenException("Oprema sa id " + zahtev.getOpremaId() + " ne postoji."));

        PrijavaKvara prijava = new PrijavaKvara();
        prijava.setOprema(oprema);
        prijava.setPrijavio(prijavio);
        prijava.setOpis(zahtev.getOpis());
        prijava.setPrioritet(zahtev.getPrioritet());
        prijava.setStatus(StatusPrijave.PRIJAVLJENO);

        return prijavaRepository.save(prijava);
    }

    /**
     * Tehničar preuzima prijavu - dodeljuje se kao odgovorni tehničar
     * i status prelazi u U_OBRADI.
     */
    @Transactional
    public PrijavaKvara preuzmi(Long prijavaId, Korisnik tehnicar) {
        PrijavaKvara prijava = nadji(prijavaId);
        prijava.setTehnicar(tehnicar);
        return promeniStatus(prijava, StatusPrijave.U_OBRADI, tehnicar);
    }

    /**
     * Menja status prijave, poštujući dozvoljene prelaze definisane
     * poslovnim pravilom, i pri svakoj promeni upisuje zapis u
     * StatusIstorija (audit log / osnova za statistiku).
     */
    @Transactional
    public PrijavaKvara promeniStatus(Long prijavaId, StatusPrijave noviStatus, Korisnik izvrsilac) {
        PrijavaKvara prijava = nadji(prijavaId);
        return promeniStatus(prijava, noviStatus, izvrsilac);
    }

    private PrijavaKvara promeniStatus(PrijavaKvara prijava, StatusPrijave noviStatus, Korisnik izvrsilac) {
        StatusPrijave stariStatus = prijava.getStatus();

        if (stariStatus == noviStatus) {
            return prijava; // nema promene
        }

        Set<StatusPrijave> dozvoljeni = DOZVOLJENI_PRELAZI.getOrDefault(stariStatus, Set.of());
        if (!dozvoljeni.contains(noviStatus)) {
            throw new NevalidnaOperacijaException(
                    "Prelaz iz statusa " + stariStatus + " u " + noviStatus + " nije dozvoljen.");
        }

        prijava.setStatus(noviStatus);
        if (noviStatus == StatusPrijave.RESENO) {
            prijava.setDatumZavrsetka(java.time.LocalDateTime.now());
        }

        statusIstorijaRepository.save(new StatusIstorija(prijava, stariStatus, noviStatus, izvrsilac));

        return prijava;
    }

    @Transactional
    public KomentarPrijave dodajKomentar(Long prijavaId, String tekst, Korisnik autor) {
        PrijavaKvara prijava = nadji(prijavaId);

        KomentarPrijave komentar = new KomentarPrijave();
        komentar.setPrijava(prijava);
        komentar.setAutor(autor);
        komentar.setTekst(tekst);

        return komentarRepository.save(komentar);
    }

    public List<KomentarPrijave> komentari(Long prijavaId) {
        return komentarRepository.findByPrijavaIdOrderByDatumAsc(prijavaId);
    }

    public List<StatusIstorija> istorijaStatusa(Long prijavaId) {
        return statusIstorijaRepository.findByPrijavaIdOrderByDatumPromeneAsc(prijavaId);
    }
}
