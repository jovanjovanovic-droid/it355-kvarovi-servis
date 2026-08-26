package rs.it355.kvarovi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rs.it355.kvarovi.dto.StatistikaPoTipuOpreme;
import rs.it355.kvarovi.service.StatistikaService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/statistika")
public class StatistikaController {

    private final StatistikaService statistikaService;

    public StatistikaController(StatistikaService statistikaService) {
        this.statistikaService = statistikaService;
    }

    @GetMapping("/po-tipu-opreme")
    public List<StatistikaPoTipuOpreme> poTipuOpreme() {
        return statistikaService.statistikaPoTipuOpreme();
    }

    @GetMapping("/pregled")
    public Map<String, Object> pregled() {
        return Map.of(
                "ukupnoNeresenih", statistikaService.ukupnoNerešenih(),
                "poTipuOpreme", statistikaService.statistikaPoTipuOpreme()
        );
    }
}
