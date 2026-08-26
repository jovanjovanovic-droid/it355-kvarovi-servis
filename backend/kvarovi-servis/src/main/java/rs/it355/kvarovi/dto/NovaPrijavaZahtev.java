package rs.it355.kvarovi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import rs.it355.kvarovi.model.Prioritet;

public class NovaPrijavaZahtev {

    @NotNull
    private Long opremaId;

    @NotBlank
    private String opis;

    @NotNull
    private Prioritet prioritet;

    public Long getOpremaId() {
        return opremaId;
    }

    public void setOpremaId(Long opremaId) {
        this.opremaId = opremaId;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public Prioritet getPrioritet() {
        return prioritet;
    }

    public void setPrioritet(Prioritet prioritet) {
        this.prioritet = prioritet;
    }
}
