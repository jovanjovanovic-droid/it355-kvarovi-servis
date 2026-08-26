package rs.it355.kvarovi.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import rs.it355.kvarovi.model.Korisnik;
import rs.it355.kvarovi.model.Oprema;
import rs.it355.kvarovi.model.Uloga;
import rs.it355.kvarovi.repository.KorisnikRepository;
import rs.it355.kvarovi.repository.OpremaRepository;

/**
 * Pri prvom pokretanju (kad je baza prazna) kreira nekoliko demo naloga
 * i komada opreme, kako bi aplikacija bila odmah upotrebljiva za testiranje
 * i odbranu, bez ručnog unosa kroz H2 konzolu.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final KorisnikRepository korisnikRepository;
    private final OpremaRepository opremaRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(KorisnikRepository korisnikRepository, OpremaRepository opremaRepository,
                            PasswordEncoder passwordEncoder) {
        this.korisnikRepository = korisnikRepository;
        this.opremaRepository = opremaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (korisnikRepository.count() > 0) {
            return; // podaci vec postoje, ne diraj
        }

        korisnikRepository.save(new Korisnik("admin", passwordEncoder.encode("admin123"),
                "admin@fakultet.rs", "Administrator Sistema", Uloga.ADMIN));

        korisnikRepository.save(new Korisnik("tehnicar1", passwordEncoder.encode("tehnicar123"),
                "tehnicar1@fakultet.rs", "Nikola Tehničarević", Uloga.TEHNICAR));

        korisnikRepository.save(new Korisnik("student1", passwordEncoder.encode("student123"),
                "student1@fakultet.rs", "Marko Marković", Uloga.KORISNIK));

        opremaRepository.save(new Oprema("Računar #14", "Računar", "Laboratorija 214", "INV-1014"));
        opremaRepository.save(new Oprema("Projektor Epson", "Projektor", "Amfiteatar A", "INV-2001"));
        opremaRepository.save(new Oprema("Klima Gree 12", "Klima uređaj", "Kabinet 105", "INV-3005"));
    }
}
