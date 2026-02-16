package andi.u5d11.exceptions;

import java.util.UUID;

public class NotFoundEmailException extends RuntimeException {
    public NotFoundEmailException(String email) {
        super("La risorsa con email " + email + " non è stata trovata!");
    }
}
