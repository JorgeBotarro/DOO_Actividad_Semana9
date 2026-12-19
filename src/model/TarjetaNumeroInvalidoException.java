package model;

/** Indica que un número de tarjeta no tiene un formato válido. */
public class TarjetaNumeroInvalidoException extends Exception {
    /** Crea la excepción con el número que no se pudo validar. */
    public TarjetaNumeroInvalidoException(String mensaje) {
        super(mensaje);
    }
}
