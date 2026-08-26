package rs.it355.kvarovi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "oprema")
public class Oprema {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String naziv;

    @NotBlank
    private String tip; // npr. "Računar", "Projektor", "Klima uređaj"

    private String lokacija;

    @Column(unique = true)
    private String inventarniBroj;

    public Oprema() {
    }

    public Oprema(String naziv, String tip, String lokacija, String inventarniBroj) {
        this.naziv = naziv;
        this.tip = tip;
        this.lokacija = lokacija;
        this.inventarniBroj = inventarniBroj;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public String getLokacija() {
        return lokacija;
    }

    public void setLokacija(String lokacija) {
        this.lokacija = lokacija;
    }

    public String getInventarniBroj() {
        return inventarniBroj;
    }

    public void setInventarniBroj(String inventarniBroj) {
        this.inventarniBroj = inventarniBroj;
    }
}
