package model;

/** Indica que un valor de RUT no tiene un formato válido. */
public class RutInvalidoException extends Exception {
    /** Crea la excepción con un mensaje descriptivo. */
    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }
}
