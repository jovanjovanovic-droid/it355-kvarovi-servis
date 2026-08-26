package rs.it355.kvarovi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.it355.kvarovi.model.Oprema;

public interface OpremaRepository extends JpaRepository<Oprema, Long> {
}
