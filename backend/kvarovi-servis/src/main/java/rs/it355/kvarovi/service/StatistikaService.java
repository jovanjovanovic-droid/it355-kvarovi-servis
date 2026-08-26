package rs.it355.kvarovi.service;

import org.springframework.stereotype.Service;
import rs.it355.kvarovi.dto.StatistikaPoTipuOpreme;
import rs.it355.kvarovi.model.PrijavaKvara;
import rs.it355.kvarovi.model.StatusPrijave;
import rs.it355.kvarovi.repository.PrijavaKvaraRepository;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Izračunava statistiku o kvarovima grupisanu po tipu opreme:
 * broj prijava i prosečno vreme rešavanja (u satima). Ovo predstavlja
 * "posebnu funkcionalnost" ovog projekta.
 */
@Service
public class StatistikaService {

    private final PrijavaKvaraRepository prijavaRepository;

    public StatistikaService(PrijavaKvaraRepository prijavaRepository) {
        this.prijavaRepository = prijavaRepository;
    }

    public List<StatistikaPoTipuOpreme> statistikaPoTipuOpreme() {
        List<PrijavaKvara> sve = prijavaRepository.findAll();

        Map<String, List<PrijavaKvara>> poTipu = sve.stream()
                .collect(Collectors.groupingBy(p -> p.getOprema().getTip()));

        return poTipu.entrySet().stream()
                .map(entry -> {
                    String tip = entry.getKey();
                    List<PrijavaKvara> prijave = entry.getValue();

                    double prosek = prijave.stream()
                            .filter(p -> p.getStatus() == StatusPrijave.RESENO && p.getDatumZavrsetka() != null)
                            .mapToDouble(this::satiIzmedjuPrijaveIResenja)
                            .average()
                            .orElse(0.0);

                    return new StatistikaPoTipuOpreme(tip, prijave.size(), Math.round(prosek * 100.0) / 100.0);
                })
                .sorted(Comparator.comparing(StatistikaPoTipuOpreme::getTipOpreme))
                .toList();
    }

    private double satiIzmedjuPrijaveIResenja(PrijavaKvara prijava) {
        LocalDateTime pocetak = prijava.getDatumPrijave();
        LocalDateTime kraj = prijava.getDatumZavrsetka();
        return Duration.between(pocetak, kraj).toMinutes() / 60.0;
    }

    public long ukupnoNerešenih() {
        return prijavaRepository.findAll().stream()
                .filter(p -> p.getStatus() == StatusPrijave.PRIJAVLJENO || p.getStatus() == StatusPrijave.U_OBRADI)
                .count();
    }
}
