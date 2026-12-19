package model;

import interfaces.Registrable;
import utils.Impresora;

/** Representa a una persona que trabaja en una especialidad. */
public class Empleado extends Persona {
    private String especialidad;

    /** Crea un empleado con una especialidad predeterminada. */
    public Empleado() {
        setEspecialidad("Ninguna");
    }

    /** Crea un empleado con la especialidad indicada. */
    public Empleado(String especialidad) {
        setEspecialidad(especialidad);
    }

    /** Crea un empleado a partir de los datos de una persona. */
    public Empleado(Persona persona) {
        super(persona);
        setEspecialidad("Ninguna");
    }

    /** Crea un empleado a partir de una persona y su especialidad. */
    public Empleado(Persona persona, String especialidad) {
        super(persona);
        setEspecialidad(especialidad);
    }

    /** Crea una copia de otro empleado. */
    public Empleado(Empleado cliente) {
        super(cliente);
        setEspecialidad(cliente.getEspecialidad());
    }

    /** Crea un empleado con sus datos personales y especialidad. */
    public Empleado(String nombre, String apellido, Direccion direccion, Rut rut, String especialidad) {
        super(nombre, apellido, direccion, rut);
        setEspecialidad(especialidad);
    }

    /** Restaura los datos del empleado desde sus partes serializadas. */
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

    /** Devuelve los datos personales y de especialidad serializados. */
    @Override
    public String getSerializado() {
        String datos = super.getSerializado();
        datos += getEspecialidad() + "|";
        return datos;
    }

    /** Devuelve el emoji que identifica a los empleados. */
    @Override
    public String getEmoji() {
        return "\uD83D\uDE4B";
    }

    /** Devuelve los datos del empleado en formato jerárquico. */
    @Override
    public String datosParaMostrar(int indentacion) {
        String datos = "";

        datos += Impresora.rama(indentacion, 0, 2) + "Empleado: [" + getId() + "]\n";
        datos += Impresora.rama(indentacion + 1, 1, 2) + "Especialidad: " + getEspecialidad() + "\n";
        datos += super.datosParaMostrar(indentacion + 1);

        return datos;
    }

    /** Devuelve la especialidad del empleado. */
    public String getEspecialidad() {
        return this.especialidad;
    }

    /** Actualiza la especialidad del empleado. */
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    /** Devuelve una representación textual del empleado. */
    @Override
    public String toString() {
        return "Cliente{" +
                "especialidad=" + especialidad +
                "} " + super.toString();
    }
}
