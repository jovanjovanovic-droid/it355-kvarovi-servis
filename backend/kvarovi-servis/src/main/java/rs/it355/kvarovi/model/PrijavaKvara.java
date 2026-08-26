package rs.it355.kvarovi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

@Entity
@Table(name = "prijave_kvara")
public class PrijavaKvara {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "oprema_id")
    private Oprema oprema;

    @ManyToOne(optional = false)
    @JoinColumn(name = "prijavio_id")
    private Korisnik prijavio;

    @ManyToOne
    @JoinColumn(name = "tehnicar_id")
    private Korisnik tehnicar; // dodeljuje se kad neko od tehničara preuzme prijavu

    @NotBlank
    @Column(length = 2000)
    private String opis;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Prioritet prioritet;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusPrijave status;

    @Column(nullable = false)
    private LocalDateTime datumPrijave;

    private LocalDateTime datumZavrsetka;

    public PrijavaKvara() {
        this.status = StatusPrijave.PRIJAVLJENO;
        this.datumPrijave = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Oprema getOprema() {
        return oprema;
    }

    public void setOprema(Oprema oprema) {
        this.oprema = oprema;
    }

    public Korisnik getPrijavio() {
        return prijavio;
    }

    public void setPrijavio(Korisnik prijavio) {
        this.prijavio = prijavio;
    }

    public Korisnik getTehnicar() {
        return tehnicar;
    }

    public void setTehnicar(Korisnik tehnicar) {
        this.tehnicar = tehnicar;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public Prioritet getPrioritet() {
        return prioritet;
    }

    public void setPrioritet(Prioritet prioritet) {
        this.prioritet = prioritet;
    }

    public StatusPrijave getStatus() {
        return status;
    }

    public void setStatus(StatusPrijave status) {
        this.status = status;
    }

    public LocalDateTime getDatumPrijave() {
        return datumPrijave;
    }

    public void setDatumPrijave(LocalDateTime datumPrijave) {
        this.datumPrijave = datumPrijave;
    }

    public LocalDateTime getDatumZavrsetka() {
        return datumZavrsetka;
    }

    public void setDatumZavrsetka(LocalDateTime datumZavrsetka) {
        this.datumZavrsetka = datumZavrsetka;
    }
}
