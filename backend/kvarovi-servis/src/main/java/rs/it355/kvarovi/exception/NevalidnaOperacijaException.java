package rs.it355.kvarovi.exception;

public class NevalidnaOperacijaException extends RuntimeException {
    public NevalidnaOperacijaException(String poruka) {
        super(poruka);
    }
}
