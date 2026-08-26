package rs.it355.kvarovi.dto;

public class JwtOdgovor {

    private String token;
    private String username;
    private String uloga;

    public JwtOdgovor(String token, String username, String uloga) {
        this.token = token;
        this.username = username;
        this.uloga = uloga;
    }

    public String getToken() {
        return token;
    }

    public String getUsername() {
        return username;
    }

    public String getUloga() {
        return uloga;
    }
}
