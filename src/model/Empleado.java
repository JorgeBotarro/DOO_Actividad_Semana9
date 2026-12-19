package model;

import interfaces.Registrable;
import utils.Impresora;

public class Empleado extends Persona {
    private String especialidad;

    public Empleado() {
        setEspecialidad("Ninguna");
    }

    public Empleado(String especialidad) {
        setEspecialidad(especialidad);
    }

    public Empleado(Persona persona) {
        super(persona);
        setEspecialidad("Ninguna");
    }

    public Empleado(Persona persona, String especialidad) {
        super(persona);
        setEspecialidad(especialidad);
    }

    public Empleado(Empleado cliente) {
        super(cliente);
        setEspecialidad(cliente.getEspecialidad());
    }

    public Empleado(String nombre, String apellido, Direccion direccion, Rut rut, String especialidad) {
        super(nombre, apellido, direccion, rut);
        setEspecialidad(especialidad);
    }

    @Override
    public Registrable deserializar(String[] partes) {
        super.deserializar(partes);
        if (partes.length < 7) {
            throw new IllegalArgumentException("Faltan partes para Cliente");
        }

        try {
            setEspecialidad(partes[6]);
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }

        return this;
    }

    @Override
    public String getSerializado() {
        String datos = super.getSerializado();
        datos += getEspecialidad() + "|";
        return datos;
    }

    @Override
    public String getEmoji() {
        return "\uD83D\uDE4B";
    }

    @Override
    public String datosParaMostrar(int indentacion) {
        String datos = "";

        datos += Impresora.rama(indentacion, 0, 2) + "Empleado: [" + getId() + "]\n";
        datos += Impresora.rama(indentacion + 1, 1, 2) + "Especialidad: " + getEspecialidad() + "\n";
        datos += super.datosParaMostrar(indentacion + 1);

        return datos;
    }

    public String getEspecialidad() {
        return this.especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "especialidad=" + especialidad +
                "} " + super.toString();
    }
}
