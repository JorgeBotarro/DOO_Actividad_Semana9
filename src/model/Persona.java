package model;

import data.Gestor;
import interfaces.Registrable;
import utils.Impresora;

public class Persona implements Registrable {
    private Integer id;
    public String nombre;
    public String apellido;
    public Direccion direccion;
    public Rut rut;

    public Persona() {
        setId(0);
        setNombre("?");
        setApellido("?");
        setDireccion(new Direccion());
        setRut(new Rut());
    }

    public Persona(String nombre, String apellido, Direccion direccion, Rut rut) {
        setId(0);
        setNombre(nombre);
        setApellido(apellido);
        setDireccion(direccion);
        setRut(rut);
    }

    public Persona(Persona p) {
        setId(p.id);
        setNombre(p.nombre);
        setApellido(p.apellido);
        setDireccion(p.direccion);
        setRut(p.rut);
    }

    @Override
    public void registrar() {
        Gestor.add(this);
    }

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

    @Override
    public String getSerializado() {
        String datos = getId() + "|";
        datos += getNombre() + "|";
        datos += getApellido() + "|";
        datos += getDireccion().getSerializado();
        datos += getRut().getSerializado();
        return datos;
    }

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
        return "\uD83E\uDDD1";
    }

    @Override
    public String getResumen() {
        return getEmoji() + " " + getNombre() + " " + getApellido();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }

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
