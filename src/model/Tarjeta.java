package model;

import data.Gestor;
import interfaces.Registrable;
import utils.Impresora;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Tarjeta implements Registrable {
    private Integer id = 0;
    public String numero;

    // Obtenido en: https://www.regular-expressions.info/creditcard.html
    private static final Pattern regex = Pattern.compile("(?:4[0-9]{12}(?:[0-9]{3})?|(?:5[1-5][0-9]{2}|222[1-9]|22[3-9][0-9]|2[3-6][0-9]{2}|27[01][0-9]|2720)[0-9]{12}|3[47][0-9]{13}|3(?:0[0-5]|[68][0-9])[0-9]{11}|6(?:011|5[0-9]{2})[0-9]{12}|(?:2131|1800|35\\d{3})\\d{11})$");

    public Tarjeta() {
        setId(0);
        try {
            setNumero("4035948277509809");
        } catch (TarjetaNumeroInvalidoException _) {
        }
    }

    public Tarjeta(String numero) throws TarjetaNumeroInvalidoException {
        setId(0);
        setNumero(numero);
    }

    public Tarjeta(Tarjeta t) throws TarjetaNumeroInvalidoException {
        setId(t.id);
        setNumero(t.getNumero());
    }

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

    @Override
    public void registrar() {
        Gestor.add(this);
    }

    @Override
    public String getSerializado() {
        String datos = getId() + "|";
        datos += getNumero() + "|";
        return datos;
    }

    @Override
    public String datosParaMostrar(int indentacion) {
        String datos = "";

        datos += Impresora.rama(indentacion, 0, 1) + "Tarjeta: [" + getId() + "]\n";
        datos += Impresora.rama(indentacion + 1, 1, 1) + "Numero: " + getNumero() + "\n";

        return datos;
    }

    @Override
    public Integer getId() {
        return id;
    }

    @Override
    public void setId(Integer id) {
        this.id = id;
    }

    @Override
    public String getEmoji() {
        return "\uD83D\uDCB3";
    }

    @Override
    public String getResumen() {
        return getEmoji() + " " + getNumero();
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) throws TarjetaNumeroInvalidoException {
        if (!validarNumero(numero)) {
            throw new TarjetaNumeroInvalidoException(numero);
        }
        this.numero = numero;
    }

    public static boolean validarNumero(String numero) throws TarjetaNumeroInvalidoException {
        Matcher matcher = regex.matcher(numero);
        return matcher.matches();
    }

    @Override
    public String toString() {
        return "Tarjeta{" +
                "numero='" + numero + '\'' +
                '}';
    }
}
