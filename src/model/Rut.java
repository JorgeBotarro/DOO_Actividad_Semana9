package model;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Rut {
    private String rut;

    // Obtenido en: https://stackoverflow.com/a/75872442
    private static final Pattern regex = Pattern.compile("^([1-9]|[1-9]\\d|[1-9]\\d{2})(\\.\\d{3})*-([\\dkK])$");

    public Rut() {
        try {
            setRut("1.111.111-1");
        } catch (RutInvalidoException _) {
        }
    }

    public Rut(String rut) throws RutInvalidoException {
        setRut(rut);
    }

    public Rut(Rut r) throws RutInvalidoException {
        setRut(r.getRut());
    }

    public String getSerializado() {
        String datos = "";
        datos += getRut() + "|";
        return datos;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) throws RutInvalidoException {
        if (!validarRut(rut)) {
            throw new RutInvalidoException(rut + " no es un RUT valido.");
        }

        this.rut = rut;
    }

    public static boolean validarRut(String rut) throws RutInvalidoException {
        Matcher matcher = regex.matcher(rut);
        return matcher.matches();
    }

    @Override
    public String toString() {
        return "Rut{" +
                "rut='" + rut + '\'' +
                '}';
    }
}
