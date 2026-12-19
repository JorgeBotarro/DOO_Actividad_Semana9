package model;

import interfaces.Registrable;
import utils.Impresora;

/** Representa a una persona registrada como cliente. */
public class Cliente extends Persona {
    private Double mesesSubscrito;

    /** Crea un cliente con los valores predeterminados. */
    public Cliente() {
        setMesesSubscrito(0.0d);
    }

    /** Crea un cliente con la cantidad de meses indicada. */
    public Cliente(Double mesesSubscrito) {
        setMesesSubscrito(mesesSubscrito);
    }

    /** Crea un cliente a partir de una persona. */
    public Cliente(Persona persona) {
        super(persona);
        setMesesSubscrito(0.0d);
    }

    /** Crea un cliente a partir de una persona y sus meses de suscripción. */
    public Cliente(Persona persona, Double mesesSubscrito) {
        super(persona);
        setMesesSubscrito(mesesSubscrito);
    }

    /** Crea una copia de otro cliente. */
    public Cliente(Cliente cliente) {
        super(cliente);
        setMesesSubscrito(cliente.getMesesSubscrito());
    }

    /** Crea un cliente con sus datos personales y meses de suscripción. */
    public Cliente(String nombre, String apellido, Direccion direccion, Rut rut, Double mesesSubscrito) {
        super(nombre, apellido, direccion, rut);
        setMesesSubscrito(mesesSubscrito);
    }

    /** Restaura los datos del cliente desde sus partes serializadas. */
    @Override
    public Registrable deserializar(String[] partes) {
        super.deserializar(partes);
        if (partes.length < 7) {
            throw new IllegalArgumentException("Faltan partes para Cliente");
        }

        try {
            setMesesSubscrito(Double.parseDouble(partes[6]));
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }

        return this;
    }

    /** Devuelve los datos personales y de suscripción serializados. */
    @Override
    public String getSerializado() {
        String datos = super.getSerializado();
        datos += getMesesSubscrito() + "|";
        return datos;
    }

    /** Devuelve el emoji que identifica a los clientes. */
    @Override
    public String getEmoji() {
        return "\uD83E\uDD29";
    }

    /** Devuelve los datos del cliente en formato jerárquico. */
    @Override
    public String datosParaMostrar(int indentacion) {
        String datos = "";

        datos += Impresora.rama(indentacion, 0, 2) + "Cliente: [" + getId() + "]\n";
        datos += Impresora.rama(indentacion + 1, 1, 2) + "Meses Subscrito: " + getMesesSubscrito() + "\n";
        datos += super.datosParaMostrar(indentacion + 1);

        return datos;
    }

    /** Devuelve los meses de suscripción del cliente. */
    public Double getMesesSubscrito() {
        return mesesSubscrito;
    }

    /** Actualiza los meses de suscripción del cliente. */
    public void setMesesSubscrito(Double mesesSubscrito) {
        this.mesesSubscrito = mesesSubscrito;
    }

    /** Devuelve una representación textual del cliente. */
    @Override
    public String toString() {
        return "Cliente{" +
                "mesesSubscrito=" + mesesSubscrito +
                "} " + super.toString();
    }
}
