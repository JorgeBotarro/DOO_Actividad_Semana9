package model;

import data.Gestor;
import interfaces.Registrable;
import utils.Impresora;

public class Producto implements Registrable {
    private Integer id;
    public String nombre;
    public Double precio;
    public Integer stock;
    public String descripcion;

    public Producto() {
        setId(0);
        setNombre("?");
        setPrecio(0.0);
        setStock(0);
        setDescripcion("?");
    }

    public Producto(String nombre, Double precio, Integer stock, String descripcion) {
        setId(0);
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.descripcion = descripcion;
    }

    public Producto(Producto p) {
        setId(p.id);
        setNombre(p.getNombre());
        setPrecio(p.getPrecio());
        setStock(p.getStock());
        setDescripcion(p.getDescripcion());
    }

    @Override
    public void registrar() {
        Gestor.add(this);
    }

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
        return "\uD83D\uDCE6";
    }

    @Override
    public String getResumen() {
        return getEmoji() + " " + getNombre() + " (" + getStock() + ")";
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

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
