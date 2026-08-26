package rs.it355.kvarovi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.it355.kvarovi.model.KomentarPrijave;

import java.util.List;

public interface KomentarPrijaveRepository extends JpaRepository<KomentarPrijave, Long> {

    List<KomentarPrijave> findByPrijavaIdOrderByDatumAsc(Long prijavaId);
}
