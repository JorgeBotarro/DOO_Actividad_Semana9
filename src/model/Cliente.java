package model;

import utils.Impresora;

public class Cliente extends Persona {
    private Double mesesSubscrito;

    public Cliente() {
        setMesesSubscrito(0.0d);
    }

    public Cliente(Double mesesSubscrito) {
        setMesesSubscrito(mesesSubscrito);
    }

    public Cliente(Persona persona) {
        super(persona);
        setMesesSubscrito(0.0d);
    }

    public Cliente(Persona persona, Double mesesSubscrito) {
        super(persona);
        setMesesSubscrito(mesesSubscrito);
    }

    public Cliente(Cliente cliente) {
        super(cliente);
        setMesesSubscrito(cliente.getMesesSubscrito());
    }

    public Cliente(String nombre, String apellido, Direccion direccion, Rut rut, Double mesesSubscrito) {
        super(nombre, apellido, direccion, rut);
        setMesesSubscrito(mesesSubscrito);
    }

    @Override
    public String getEmoji() {
        return "\uD83E\uDD29";
    }

    @Override
    public String datosParaMostrar(int indentacion) {
        String datos = "";

        datos += Impresora.rama(indentacion, 0, 2) + "Cliente: [" + getId() + "]\n";
        datos += Impresora.rama(indentacion + 1, 1, 2) + "Meses Subscrito: " + getMesesSubscrito() + "\n";
        datos += super.datosParaMostrar(indentacion + 1);

        return datos;
    }

    public Double getMesesSubscrito() {
        return mesesSubscrito;
    }

    public void setMesesSubscrito(Double mesesSubscrito) {
        this.mesesSubscrito = mesesSubscrito;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "mesesSubscrito=" + mesesSubscrito +
                "} " + super.toString();
    }
}
