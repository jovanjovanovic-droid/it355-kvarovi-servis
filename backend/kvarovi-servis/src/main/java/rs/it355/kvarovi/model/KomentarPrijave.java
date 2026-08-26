package rs.it355.kvarovi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

@Entity
@Table(name = "komentari_prijave")
public class KomentarPrijave {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "prijava_id")
    private PrijavaKvara prijava;

    @ManyToOne(optional = false)
    @JoinColumn(name = "autor_id")
    private Korisnik autor;

    @NotBlank
    @Column(length = 1000, nullable = false)
    private String tekst;

    @Column(nullable = false)
    private LocalDateTime datum;

    public KomentarPrijave() {
        this.datum = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PrijavaKvara getPrijava() {
        return prijava;
    }

    public void setPrijava(PrijavaKvara prijava) {
        this.prijava = prijava;
    }

    public Korisnik getAutor() {
        return autor;
    }

    public void setAutor(Korisnik autor) {
        this.autor = autor;
    }

    public String getTekst() {
        return tekst;
    }

    public void setTekst(String tekst) {
        this.tekst = tekst;
    }

    public LocalDateTime getDatum() {
        return datum;
    }

    public void setDatum(LocalDateTime datum) {
        this.datum = datum;
    }
}
