package rs.it355.kvarovi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "korisnici")
public class Korisnik {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(unique = true, nullable = false)
    private String username;

    @NotBlank
    @Column(nullable = false)
    private String lozinka; // BCrypt heš, nikad plain text

    @Email
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank
    private String imePrezime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Uloga uloga;

    public Korisnik() {
    }

    public Korisnik(String username, String lozinka, String email, String imePrezime, Uloga uloga) {
        this.username = username;
        this.lozinka = lozinka;
        this.email = email;
        this.imePrezime = imePrezime;
        this.uloga = uloga;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getLozinka() {
        return lozinka;
    }

    public void setLozinka(String lozinka) {
        this.lozinka = lozinka;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getImePrezime() {
        return imePrezime;
    }

    public void setImePrezime(String imePrezime) {
        this.imePrezime = imePrezime;
    }

    public Uloga getUloga() {
        return uloga;
    }

    public void setUloga(Uloga uloga) {
        this.uloga = uloga;
    }
}
