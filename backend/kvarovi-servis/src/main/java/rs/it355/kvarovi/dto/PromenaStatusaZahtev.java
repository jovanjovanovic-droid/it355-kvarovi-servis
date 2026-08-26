package rs.it355.kvarovi.dto;

import jakarta.validation.constraints.NotNull;
import rs.it355.kvarovi.model.StatusPrijave;

public class PromenaStatusaZahtev {

    @NotNull
    private StatusPrijave noviStatus;

    public StatusPrijave getNoviStatus() {
        return noviStatus;
    }

    public void setNoviStatus(StatusPrijave noviStatus) {
        this.noviStatus = noviStatus;
    }
}
