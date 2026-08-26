package rs.it355.kvarovi.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginZahtev {

    @NotBlank
    private String username;

    @NotBlank
    private String lozinka;

    public LoginZahtev() {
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
}
