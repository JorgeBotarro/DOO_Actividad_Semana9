package model;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Representa un RUT y valida su formato antes de asignarlo. */
public class Rut {
    private String rut;

    // Obtenido en: https://stackoverflow.com/a/75872442
    private static final Pattern regex = Pattern.compile("^([1-9]|[1-9]\\d|[1-9]\\d{2})(\\.\\d{3})*-([\\dkK])$");

    /** Crea un RUT con un valor predeterminado. */
    public Rut() {
        try {
            setRut("1.111.111-1");
        } catch (RutInvalidoException _) {
        }
    }

    /** Crea un RUT con el valor indicado. */
    public Rut(String rut) throws RutInvalidoException {
        setRut(rut);
    }

    /** Crea una copia de otro RUT. */
    public Rut(Rut r) throws RutInvalidoException {
        setRut(r.getRut());
    }

    /** Devuelve el RUT en formato serializado. */
    public String getSerializado() {
        String datos = "";
        datos += getRut() + "|";
        return datos;
    }

    /** Devuelve el valor del RUT. */
    public String getRut() {
        return rut;
    }

    /** Asigna el valor del RUT si tiene un formato válido. */
    public void setRut(String rut) throws RutInvalidoException {
        if (!validarRut(rut)) {
            throw new RutInvalidoException(rut + " no es un RUT valido.");
        }

        this.rut = rut;
    }

    /** Comprueba si el valor tiene un formato de RUT válido. */
    public static boolean validarRut(String rut) throws RutInvalidoException {
        Matcher matcher = regex.matcher(rut);
        return matcher.matches();
    }

    /** Devuelve una representación textual del RUT. */
    @Override
    public String toString() {
        return "Rut{" +
                "rut='" + rut + '\'' +
                '}';
    }
}
