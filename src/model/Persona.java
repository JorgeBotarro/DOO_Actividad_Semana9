package model;

import data.Gestor;
import interfaces.Registrable;
import utils.Impresora;

/** Representa a una persona y permite registrarla y serializarla. */
public class Persona implements Registrable {
    private Integer id;
    public String nombre;
    public String apellido;
    public Direccion direccion;
    public Rut rut;

    /** Crea una persona con valores predeterminados. */
    public Persona() {
        setId(0);
        setNombre("?");
        setApellido("?");
        setDireccion(new Direccion());
        setRut(new Rut());
    }

    /** Crea una persona con sus datos personales. */
    public Persona(String nombre, String apellido, Direccion direccion, Rut rut) {
        setId(0);
        setNombre(nombre);
        setApellido(apellido);
        setDireccion(direccion);
        setRut(rut);
    }

    /** Crea una copia de otra persona. */
    public Persona(Persona p) {
        setId(p.id);
        setNombre(p.nombre);
        setApellido(p.apellido);
        setDireccion(p.direccion);
        setRut(p.rut);
    }

    /** Registra esta persona en el gestor. */
    @Override
    public void registrar() {
        Gestor.add(this);
    }

    /** Restaura los datos de la persona desde sus partes serializadas. */
    @Override
    public Registrable deserializar(String[] partes) {
        if (partes.length < 6) {
            throw new IllegalArgumentException("Faltan partes para Persona");
        }

        try {
            setId(Integer.parseInt(partes[1]));
            setNombre(partes[2]);
            setApellido(partes[3]);
            this.direccion.deserializar(partes[4].split(";"));
            setRut(new Rut(partes[5]));
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }

        return this;
    }

    /** Devuelve los datos de la persona en formato serializado. */
    @Override
    public String getSerializado() {
        String datos = getId() + "|";
        datos += getNombre() + "|";
        datos += getApellido() + "|";
        datos += getDireccion().getSerializado();
        datos += getRut().getSerializado();
        return datos;
    }

    /** Devuelve los datos de la persona en formato jerárquico. */
    @Override
    public String datosParaMostrar(int indentacion) {
        String datos = "";

        datos += Impresora.rama(indentacion, 0, 4) + "Persona: [" + getId() + "]\n";
        datos += Impresora.rama(indentacion + 1, 1, 4) + "Nombre: " + getNombre() + "\n";
        datos += Impresora.rama(indentacion + 1, 2, 4) + "Apellido: " + getApellido() + "\n";
        datos += getDireccion().datosParaMostrar(indentacion + 1);
        datos += Impresora.rama(indentacion + 1, 4, 4) + "Rut: " + getRut().getRut() + "\n";

        return datos;
    }

    /** Devuelve el identificador de la persona. */
    @Override
    public Integer getId() {
        return id;
    }

    /** Asigna el identificador de la persona. */
    @Override
    public void setId(Integer id) {
        this.id = id;
    }

    /** Devuelve el emoji que identifica a las personas. */
    @Override
    public String getEmoji() {
        return "\uD83E\uDDD1";
    }

    /** Devuelve un resumen breve de la persona. */
    @Override
    public String getResumen() {
        return getEmoji() + " " + getNombre() + " " + getApellido();
    }

    /** Devuelve el nombre de la persona. */
    public String getNombre() {
        return nombre;
    }

    /** Actualiza el nombre de la persona. */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** Devuelve el apellido de la persona. */
    public String getApellido() {
        return apellido;
    }

    /** Actualiza el apellido de la persona. */
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    /** Devuelve la dirección de la persona. */
    public Direccion getDireccion() {
        return direccion;
    }

    /** Actualiza la dirección de la persona. */
    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    /** Devuelve el RUT de la persona. */
    public Rut getRut() {
        return rut;
    }

    /** Actualiza el RUT de la persona. */
    public void setRut(Rut rut) {
        this.rut = rut;
    }

    /** Devuelve una representación textual de la persona. */
    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", direccion=" + direccion +
                ", rut=" + rut +
                '}';
    }
}
