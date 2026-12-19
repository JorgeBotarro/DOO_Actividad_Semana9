package model;

import data.Gestor;
import interfaces.Registrable;
import utils.Impresora;

/** Representa un producto que puede almacenarse en el gestor. */
public class Producto implements Registrable {
    private Integer id;
    public String nombre;
    public Double precio;
    public Integer stock;
    public String descripcion;

    /** Crea un producto con valores predeterminados. */
    public Producto() {
        setId(0);
        setNombre("?");
        setPrecio(0.0);
        setStock(0);
        setDescripcion("?");
    }

    /** Crea un producto con los datos indicados. */
    public Producto(String nombre, Double precio, Integer stock, String descripcion) {
        setId(0);
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.descripcion = descripcion;
    }

    /** Crea una copia de otro producto. */
    public Producto(Producto p) {
        setId(p.id);
        setNombre(p.getNombre());
        setPrecio(p.getPrecio());
        setStock(p.getStock());
        setDescripcion(p.getDescripcion());
    }

    /** Registra este producto en el gestor. */
    @Override
    public void registrar() {
        Gestor.add(this);
    }

    /** Restaura los datos del producto desde sus partes serializadas. */
    @Override
    public Registrable deserializar(String[] partes) {
        if (partes.length < 5) {
            throw new IllegalArgumentException("Faltan partes para Producto");
        }

        try {
            setId(Integer.parseInt(partes[1]));
            setNombre(partes[2]);
            setPrecio(Double.parseDouble(partes[3]));
            setStock(Integer.parseInt(partes[4]));
            setDescripcion(partes[5]);
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }

        return this;
    }

    /** Devuelve los datos del producto en formato serializado. */
    @Override
    public String getSerializado() {
        String datos = getId() + "|";
        datos += getNombre() + "|";
        datos += getPrecio() + "|";
        datos += getStock() + "|";
        datos += getDescripcion() + "|";
        return datos;
    }

    /** Devuelve los datos del producto en formato jerárquico. */
    @Override
    public String datosParaMostrar(int indentacion) {
        String datos = "";

        datos += Impresora.rama(indentacion, 0, 4) + "Producto: [" + getId() + "]\n";
        datos += Impresora.rama(indentacion + 1, 1, 4) + "Nombre: " + getNombre() + "\n";
        datos += Impresora.rama(indentacion + 1, 2, 4) + "Precio: " + getPrecio() + "\n";
        datos += Impresora.rama(indentacion + 1, 3, 4) + "Stock: " + getStock() + "\n";
        datos += Impresora.rama(indentacion + 1, 4, 4) + "Descripcion: " + getDescripcion() + "\n";

        return datos;
    }

    /** Devuelve el identificador del producto. */
    @Override
    public Integer getId() {
        return id;
    }

    /** Asigna el identificador del producto. */
    @Override
    public void setId(Integer id) {
        this.id = id;
    }

    /** Devuelve el emoji que identifica a los productos. */
    @Override
    public String getEmoji() {
        return "\uD83D\uDCE6";
    }

    /** Devuelve un resumen breve del producto. */
    @Override
    public String getResumen() {
        return getEmoji() + " " + getNombre() + " (" + getStock() + ")";
    }

    /** Devuelve el nombre del producto. */
    public String getNombre() {
        return nombre;
    }

    /** Actualiza el nombre del producto. */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** Devuelve el precio del producto. */
    public Double getPrecio() {
        return precio;
    }

    /** Actualiza el precio del producto. */
    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    /** Devuelve las unidades disponibles del producto. */
    public Integer getStock() {
        return stock;
    }

    /** Actualiza las unidades disponibles del producto. */
    public void setStock(Integer stock) {
        this.stock = stock;
    }

    /** Devuelve la descripción del producto. */
    public String getDescripcion() {
        return descripcion;
    }

    /** Actualiza la descripción del producto. */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /** Devuelve una representación textual del producto. */
    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
