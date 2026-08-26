package rs.it355.kvarovi.dto;

public class StatistikaPoTipuOpreme {

    private String tipOpreme;
    private long brojPrijava;
    private double prosecnoVremeResavanjaSati;

    public StatistikaPoTipuOpreme(String tipOpreme, long brojPrijava, double prosecnoVremeResavanjaSati) {
        this.tipOpreme = tipOpreme;
        this.brojPrijava = brojPrijava;
        this.prosecnoVremeResavanjaSati = prosecnoVremeResavanjaSati;
    }

    public String getTipOpreme() {
        return tipOpreme;
    }

    public long getBrojPrijava() {
        return brojPrijava;
    }

    public double getProsecnoVremeResavanjaSati() {
        return prosecnoVremeResavanjaSati;
    }
}
