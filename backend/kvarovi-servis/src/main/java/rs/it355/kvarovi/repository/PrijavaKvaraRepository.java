package rs.it355.kvarovi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.it355.kvarovi.model.PrijavaKvara;
import rs.it355.kvarovi.model.StatusPrijave;

import java.util.List;

public interface PrijavaKvaraRepository extends JpaRepository<PrijavaKvara, Long> {

    List<PrijavaKvara> findByStatus(StatusPrijave status);

    List<PrijavaKvara> findByPrijavioId(Long korisnikId);

    List<PrijavaKvara> findByTehnicarId(Long tehnicarId);

    List<PrijavaKvara> findByOpremaId(Long opremaId);
}
