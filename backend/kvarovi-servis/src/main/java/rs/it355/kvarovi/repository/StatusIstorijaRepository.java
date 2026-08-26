package rs.it355.kvarovi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.it355.kvarovi.model.StatusIstorija;

import java.util.List;

public interface StatusIstorijaRepository extends JpaRepository<StatusIstorija, Long> {

    List<StatusIstorija> findByPrijavaIdOrderByDatumPromeneAsc(Long prijavaId);
}
