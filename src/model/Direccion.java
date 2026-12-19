package model;

import utils.Impresora;

public class Direccion {
    public String region;
    public String comuna;
    public String ciudad;
    public String calle;
    public int numero;

    public Direccion() {
        setRegion("?");
        setComuna("?");
        setCiudad("?");
        setCalle("?");
        setNumero(1234);
    }

    public Direccion(String region, String comuna, String ciudad, String calle, int numero) throws IllegalArgumentException {
        setRegion(region);
        setComuna(comuna);
        setCiudad(ciudad);
        setCalle(calle);
        setNumero(numero);
    }

    public Direccion(Direccion d) {
        setRegion(d.getRegion());
        setComuna(d.getComuna());
        setCiudad(d.getCiudad());
        setCalle(d.getCalle());
        setNumero(d.getNumero());
    }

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

    public String getSerializado() {
        String datos = "";
        datos += getRegion() + ";";
        datos += getComuna() + ";";
        datos += getCiudad() + ";";
        datos += getCalle() + ";";
        datos += getNumero() + "|";
        return datos;
    }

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

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        if (!validarRegion(region)) {
            throw new IllegalArgumentException("Region invalida");
        }
        this.region = region;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        if (!validarComuna(comuna)) {
            throw new IllegalArgumentException("Comuna invalida");
        }
        this.comuna = comuna;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        if (!validarCiudad(ciudad)) {
            throw new IllegalArgumentException("Ciudad invalida");
        }
        this.ciudad = ciudad;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        if (!validarCalle(calle)) {
            throw new IllegalArgumentException("Calle invalida");
        }
        this.calle = calle;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        if (!validarNumero(numero)) {
            throw new IllegalArgumentException("Numero de casa invalido");
        }
        this.numero = numero;
    }

    public static boolean validarRegion(String region) {
        return !region.isEmpty();
    }

    public static boolean validarComuna(String comuna) {
        return !comuna.isEmpty();
    }

    public static boolean validarCiudad(String ciudad) {
        return !ciudad.isEmpty();
    }

    public static boolean validarCalle(String calle) {
        return !calle.isEmpty();
    }

    public static boolean validarNumero(Integer numero) {
        return numero > 0;
    }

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
