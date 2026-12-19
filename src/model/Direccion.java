package model;

import utils.Impresora;

/** Agrupa los datos que componen una dirección. */
public class Direccion {
    public String region;
    public String comuna;
    public String ciudad;
    public String calle;
    public int numero;

    /** Crea una dirección con valores predeterminados. */
    public Direccion() {
        setRegion("?");
        setComuna("?");
        setCiudad("?");
        setCalle("?");
        setNumero(1234);
    }

    /** Crea una dirección con los datos indicados. */
    public Direccion(String region, String comuna, String ciudad, String calle, int numero) throws IllegalArgumentException {
        setRegion(region);
        setComuna(comuna);
        setCiudad(ciudad);
        setCalle(calle);
        setNumero(numero);
    }

    /** Crea una copia de otra dirección. */
    public Direccion(Direccion d) {
        setRegion(d.getRegion());
        setComuna(d.getComuna());
        setCiudad(d.getCiudad());
        setCalle(d.getCalle());
        setNumero(d.getNumero());
    }

    /** Restaura los datos de la dirección desde sus partes serializadas. */
    public Direccion deserializar(String partes[]) {
        if (partes.length < 4) {
            throw new IllegalArgumentException("Faltan partes para Direccion");
        }

        try {
            setRegion(partes[0]);
            setComuna(partes[1]);
            setCiudad(partes[2]);
            setCalle(partes[3]);
            setNumero(Integer.parseInt(partes[4]));
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }

        return this;
    }

    /** Devuelve los datos de la dirección en formato serializado. */
    public String getSerializado() {
        String datos = "";
        datos += getRegion() + ";";
        datos += getComuna() + ";";
        datos += getCiudad() + ";";
        datos += getCalle() + ";";
        datos += getNumero() + "|";
        return datos;
    }

    /** Devuelve la dirección en formato jerárquico. */
    public String datosParaMostrar(int indentacion) {
        String datos = "";

        datos += Impresora.rama(indentacion, 0, 5) + "Direccion:\n";
        datos += Impresora.rama(indentacion + 1, 1, 5) + "Region: " + getRegion() + "\n";
        datos += Impresora.rama(indentacion + 1, 2, 5) + "Comuna: " + getComuna() + "\n";
        datos += Impresora.rama(indentacion + 1, 3, 5) + "Ciudad: " + getCiudad() + "\n";
        datos += Impresora.rama(indentacion + 1, 4, 5) + "Calle: " + getCalle() + "\n";
        datos += Impresora.rama(indentacion + 1, 5, 5) + "Numero: " + getNumero() + "\n";

        return datos;
    }

    /** Devuelve la región de la dirección. */
    public String getRegion() {
        return region;
    }

    /** Actualiza la región si su valor es válido. */
    public void setRegion(String region) {
        if (!validarRegion(region)) {
            throw new IllegalArgumentException("Region invalida");
        }
        this.region = region;
    }

    /** Devuelve la comuna de la dirección. */
    public String getComuna() {
        return comuna;
    }

    /** Actualiza la comuna si su valor es válido. */
    public void setComuna(String comuna) {
        if (!validarComuna(comuna)) {
            throw new IllegalArgumentException("Comuna invalida");
        }
        this.comuna = comuna;
    }

    /** Devuelve la ciudad de la dirección. */
    public String getCiudad() {
        return ciudad;
    }

    /** Actualiza la ciudad si su valor es válido. */
    public void setCiudad(String ciudad) {
        if (!validarCiudad(ciudad)) {
            throw new IllegalArgumentException("Ciudad invalida");
        }
        this.ciudad = ciudad;
    }

    /** Devuelve la calle de la dirección. */
    public String getCalle() {
        return calle;
    }

    /** Actualiza la calle si su valor es válido. */
    public void setCalle(String calle) {
        if (!validarCalle(calle)) {
            throw new IllegalArgumentException("Calle invalida");
        }
        this.calle = calle;
    }

    /** Devuelve el número de la dirección. */
    public int getNumero() {
        return numero;
    }

    /** Actualiza el número si es válido. */
    public void setNumero(int numero) {
        if (!validarNumero(numero)) {
            throw new IllegalArgumentException("Numero de casa invalido");
        }
        this.numero = numero;
    }

    /** Comprueba que la región no esté vacía. */
    public static boolean validarRegion(String region) {
        return !region.isEmpty();
    }

    /** Comprueba que la comuna no esté vacía. */
    public static boolean validarComuna(String comuna) {
        return !comuna.isEmpty();
    }

    /** Comprueba que la ciudad no esté vacía. */
    public static boolean validarCiudad(String ciudad) {
        return !ciudad.isEmpty();
    }

    /** Comprueba que la calle no esté vacía. */
    public static boolean validarCalle(String calle) {
        return !calle.isEmpty();
    }

    /** Comprueba que el número de la dirección sea positivo. */
    public static boolean validarNumero(Integer numero) {
        return numero > 0;
    }

    /** Devuelve una representación textual de la dirección. */
    @Override
    public String toString() {
        return "Direccion{" +
                "region='" + region + '\'' +
                ", comuna='" + comuna + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", calle='" + calle + '\'' +
                ", numero=" + numero +
                '}';
    }
}
