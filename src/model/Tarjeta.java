package model;

import data.Gestor;
import interfaces.Registrable;
import utils.Impresora;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Representa una tarjeta registrable y valida su número. */
public class Tarjeta implements Registrable {
    private Integer id = 0;
    public String numero;

    // Obtenido en: https://www.regular-expressions.info/creditcard.html
    private static final Pattern regex = Pattern.compile("(?:4[0-9]{12}(?:[0-9]{3})?|(?:5[1-5][0-9]{2}|222[1-9]|22[3-9][0-9]|2[3-6][0-9]{2}|27[01][0-9]|2720)[0-9]{12}|3[47][0-9]{13}|3(?:0[0-5]|[68][0-9])[0-9]{11}|6(?:011|5[0-9]{2})[0-9]{12}|(?:2131|1800|35\\d{3})\\d{11})$");

    /** Crea una tarjeta con un número predeterminado. */
    public Tarjeta() {
        setId(0);
        try {
            setNumero("4035948277509809");
        } catch (TarjetaNumeroInvalidoException _) {
        }
    }

    /** Crea una tarjeta con el número indicado. */
    public Tarjeta(String numero) throws TarjetaNumeroInvalidoException {
        setId(0);
        setNumero(numero);
    }

    /** Crea una copia de otra tarjeta. */
    public Tarjeta(Tarjeta t) throws TarjetaNumeroInvalidoException {
        setId(t.id);
        setNumero(t.getNumero());
    }

    /** Restaura los datos de la tarjeta desde sus partes serializadas. */
    @Override
    public Registrable deserializar(String[] partes) {
        if (partes.length < 3) {
            throw new IllegalArgumentException("Faltan partes para Tarjeta");
        }

        try {
            setId(Integer.parseInt(partes[1]));
            setNumero(partes[2]);
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }

        return this;
    }

    /** Registra esta tarjeta en el gestor. */
    @Override
    public void registrar() {
        Gestor.add(this);
    }

    /** Devuelve los datos de la tarjeta en formato serializado. */
    @Override
    public String getSerializado() {
        String datos = getId() + "|";
        datos += getNumero() + "|";
        return datos;
    }

    /** Devuelve los datos de la tarjeta en formato jerárquico. */
    @Override
    public String datosParaMostrar(int indentacion) {
        String datos = "";

        datos += Impresora.rama(indentacion, 0, 1) + "Tarjeta: [" + getId() + "]\n";
        datos += Impresora.rama(indentacion + 1, 1, 1) + "Numero: " + getNumero() + "\n";

        return datos;
    }

    /** Devuelve el identificador de la tarjeta. */
    @Override
    public Integer getId() {
        return id;
    }

    /** Asigna el identificador de la tarjeta. */
    @Override
    public void setId(Integer id) {
        this.id = id;
    }

    /** Devuelve el emoji que identifica a las tarjetas. */
    @Override
    public String getEmoji() {
        return "\uD83D\uDCB3";
    }

    /** Devuelve un resumen breve de la tarjeta. */
    @Override
    public String getResumen() {
        return getEmoji() + " " + getNumero();
    }

    /** Devuelve el número de la tarjeta. */
    public String getNumero() {
        return numero;
    }

    /** Asigna el número si tiene un formato válido. */
    public void setNumero(String numero) throws TarjetaNumeroInvalidoException {
        if (!validarNumero(numero)) {
            throw new TarjetaNumeroInvalidoException(numero);
        }
        this.numero = numero;
    }

    /** Comprueba si el número tiene un formato de tarjeta reconocido. */
    public static boolean validarNumero(String numero) throws TarjetaNumeroInvalidoException {
        Matcher matcher = regex.matcher(numero);
        return matcher.matches();
    }

    /** Devuelve una representación textual de la tarjeta. */
    @Override
    public String toString() {
        return "Tarjeta{" +
                "numero='" + numero + '\'' +
                '}';
    }
}
