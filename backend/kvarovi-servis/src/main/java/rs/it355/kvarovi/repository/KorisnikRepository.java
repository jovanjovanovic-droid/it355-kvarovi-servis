package rs.it355.kvarovi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.it355.kvarovi.model.Korisnik;
import rs.it355.kvarovi.model.Uloga;

import java.util.List;
import java.util.Optional;

public interface KorisnikRepository extends JpaRepository<Korisnik, Long> {

    Optional<Korisnik> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    List<Korisnik> findByUloga(Uloga uloga);
}
