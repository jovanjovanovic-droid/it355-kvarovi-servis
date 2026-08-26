package rs.it355.kvarovi.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Beleži svaku promenu statusa jedne prijave kvara. Ovo je osnova
 * "posebne funkcionalnosti" projekta: praćenje životnog ciklusa prijave
 * kroz vreme i statistika o brzini rešavanja kvarova po tipu opreme.
 */
@Entity
@Table(name = "status_istorija")
public class StatusIstorija {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "prijava_id")
    private PrijavaKvara prijava;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusPrijave stariStatus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusPrijave noviStatus;

    @ManyToOne(optional = false)
    @JoinColumn(name = "promenio_id")
    private Korisnik promenio;

    @Column(nullable = false)
    private LocalDateTime datumPromene;

    public StatusIstorija() {
        this.datumPromene = LocalDateTime.now();
    }

    public StatusIstorija(PrijavaKvara prijava, StatusPrijave stariStatus,
                           StatusPrijave noviStatus, Korisnik promenio) {
        this.prijava = prijava;
        this.stariStatus = stariStatus;
        this.noviStatus = noviStatus;
        this.promenio = promenio;
        this.datumPromene = LocalDateTime.now();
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

    public StatusPrijave getStariStatus() {
        return stariStatus;
    }

    public void setStariStatus(StatusPrijave stariStatus) {
        this.stariStatus = stariStatus;
    }

    public StatusPrijave getNoviStatus() {
        return noviStatus;
    }

    public void setNoviStatus(StatusPrijave noviStatus) {
        this.noviStatus = noviStatus;
    }

    public Korisnik getPromenio() {
        return promenio;
    }

    public void setPromenio(Korisnik promenio) {
        this.promenio = promenio;
    }

    public LocalDateTime getDatumPromene() {
        return datumPromene;
    }

    public void setDatumPromene(LocalDateTime datumPromene) {
        this.datumPromene = datumPromene;
    }
}
