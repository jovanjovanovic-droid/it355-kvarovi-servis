package rs.it355.kvarovi.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import rs.it355.kvarovi.dto.NovaPrijavaZahtev;
import rs.it355.kvarovi.exception.NevalidnaOperacijaException;
import rs.it355.kvarovi.exception.ResursNijePronadjenException;
import rs.it355.kvarovi.model.*;
import rs.it355.kvarovi.repository.KomentarPrijaveRepository;
import rs.it355.kvarovi.repository.OpremaRepository;
import rs.it355.kvarovi.repository.PrijavaKvaraRepository;
import rs.it355.kvarovi.repository.StatusIstorijaRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Jedinični testovi za centralnu poslovnu logiku PrijavaKvaraService,
 * sa mokovanim repozitorijumima (bez prave baze podataka).
 */
@ExtendWith(MockitoExtension.class)
class PrijavaKvaraServiceTest {

    @Mock
    private PrijavaKvaraRepository prijavaRepository;
    @Mock
    private OpremaRepository opremaRepository;
    @Mock
    private KomentarPrijaveRepository komentarRepository;
    @Mock
    private StatusIstorijaRepository statusIstorijaRepository;

    @InjectMocks
    private PrijavaKvaraService prijavaKvaraService;

    private Oprema oprema;
    private Korisnik korisnik;
    private Korisnik tehnicar;

    @BeforeEach
    void setUp() {
        oprema = new Oprema("Projektor Epson", "Projektor", "Sala 101", "INV-001");
        oprema.setId(1L);

        korisnik = new Korisnik("student1", "hash", "s1@fakultet.rs", "Marko Marković", Uloga.KORISNIK);
        korisnik.setId(10L);

        tehnicar = new Korisnik("tehnicar1", "hash", "t1@fakultet.rs", "Nikola Tehničarević", Uloga.TEHNICAR);
        tehnicar.setId(20L);
    }

    @Test
    void kreiranjePrijave_sacuvaPrijavuSaStatusomPrijavljeno() {
        NovaPrijavaZahtev zahtev = new NovaPrijavaZahtev();
        zahtev.setOpremaId(1L);
        zahtev.setOpis("Projektor ne pali.");
        zahtev.setPrioritet(Prioritet.VISOK);

        when(opremaRepository.findById(1L)).thenReturn(Optional.of(oprema));
        when(prijavaRepository.save(any(PrijavaKvara.class))).thenAnswer(inv -> inv.getArgument(0));

        PrijavaKvara rezultat = prijavaKvaraService.kreiraj(zahtev, korisnik);

        assertThat(rezultat.getStatus()).isEqualTo(StatusPrijave.PRIJAVLJENO);
        assertThat(rezultat.getOprema()).isEqualTo(oprema);
        assertThat(rezultat.getPrijavio()).isEqualTo(korisnik);
        verify(prijavaRepository, times(1)).save(any(PrijavaKvara.class));
    }

    @Test
    void kreiranjePrijave_baciGreskuAkoOpremaNePostoji() {
        NovaPrijavaZahtev zahtev = new NovaPrijavaZahtev();
        zahtev.setOpremaId(99L);
        zahtev.setOpis("Kvar");
        zahtev.setPrioritet(Prioritet.NIZAK);

        when(opremaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> prijavaKvaraService.kreiraj(zahtev, korisnik))
                .isInstanceOf(ResursNijePronadjenException.class);

        verify(prijavaRepository, never()).save(any());
    }

    @Test
    void promenaStatusa_izPrijavljenoUObradi_dozvoljenaIBelezeIstoriju() {
        PrijavaKvara prijava = new PrijavaKvara();
        prijava.setId(5L);
        prijava.setOprema(oprema);
        prijava.setPrijavio(korisnik);
        prijava.setStatus(StatusPrijave.PRIJAVLJENO);

        when(prijavaRepository.findById(5L)).thenReturn(Optional.of(prijava));

        PrijavaKvara rezultat = prijavaKvaraService.promeniStatus(5L, StatusPrijave.U_OBRADI, tehnicar);

        assertThat(rezultat.getStatus()).isEqualTo(StatusPrijave.U_OBRADI);
        verify(statusIstorijaRepository, times(1)).save(any(StatusIstorija.class));
    }

    @Test
    void promenaStatusa_izPrijavljenoUReseno_nijeDozvoljenaPreskaceUObradi() {
        PrijavaKvara prijava = new PrijavaKvara();
        prijava.setId(5L);
        prijava.setOprema(oprema);
        prijava.setPrijavio(korisnik);
        prijava.setStatus(StatusPrijave.PRIJAVLJENO);

        when(prijavaRepository.findById(5L)).thenReturn(Optional.of(prijava));

        assertThatThrownBy(() -> prijavaKvaraService.promeniStatus(5L, StatusPrijave.RESENO, tehnicar))
                .isInstanceOf(NevalidnaOperacijaException.class)
                .hasMessageContaining("nije dozvoljen");

        verify(statusIstorijaRepository, never()).save(any());
    }

    @Test
    void promenaStatusa_izZavrsenogStatusaNijeDozvoljena() {
        PrijavaKvara prijava = new PrijavaKvara();
        prijava.setId(7L);
        prijava.setOprema(oprema);
        prijava.setPrijavio(korisnik);
        prijava.setStatus(StatusPrijave.RESENO);

        when(prijavaRepository.findById(7L)).thenReturn(Optional.of(prijava));

        assertThatThrownBy(() -> prijavaKvaraService.promeniStatus(7L, StatusPrijave.U_OBRADI, tehnicar))
                .isInstanceOf(NevalidnaOperacijaException.class);
    }
}
