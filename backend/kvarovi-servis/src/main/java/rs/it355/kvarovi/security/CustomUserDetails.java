package rs.it355.kvarovi.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import rs.it355.kvarovi.model.Korisnik;

import java.util.List;

/**
 * Pretvara naš Korisnik entitet u Spring Security-jev UserDetails,
 * sa ROLE_ prefiksom na osnovu polja uloga (RBAC).
 */
public class CustomUserDetails extends User {

    private final Long korisnikId;
    private final String imePrezime;

    public CustomUserDetails(Korisnik korisnik) {
        super(korisnik.getUsername(), korisnik.getLozinka(), mapAuthorities(korisnik));
        this.korisnikId = korisnik.getId();
        this.imePrezime = korisnik.getImePrezime();
    }

    private static List<GrantedAuthority> mapAuthorities(Korisnik korisnik) {
        return List.of(new SimpleGrantedAuthority("ROLE_" + korisnik.getUloga().name()));
    }

    public Long getKorisnikId() {
        return korisnikId;
    }

    public String getImePrezime() {
        return imePrezime;
    }
}
