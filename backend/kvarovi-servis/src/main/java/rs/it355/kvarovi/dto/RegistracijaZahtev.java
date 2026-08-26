package rs.it355.kvarovi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import rs.it355.kvarovi.model.Uloga;

public class RegistracijaZahtev {

    @NotBlank
    private String username;

    @NotBlank
    @Size(min = 6, message = "Lozinka mora imati bar 6 karaktera.")
    private String lozinka;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String imePrezime;

    private Uloga uloga = Uloga.KORISNIK; // podrazumevano - obican korisnik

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
