package vista;

import data.Gestor;
import model.Producto;

import javax.swing.*;
import java.util.Objects;

/** Permite consultar y modificar los datos de un producto. */
public class EditorProducto extends Editor {
    Producto val;

    JTextField nombreTxt = new JTextField();
    JSpinner precioSpn = new JSpinner(new SpinnerNumberModel(0, 0, null, 0.1d));
    JSpinner stockSpn = new JSpinner(new SpinnerNumberModel(0, 0, null, 1));
    JTextArea descripcionTxt = new JTextArea();

    /** Crea el editor y configura el guardado de los datos del producto. */
    public EditorProducto(Producto val) {
        setVal(val);

        addOkListener(_ -> {
            try {
                this.val.setNombre(nombreTxt.getText());
                this.val.setPrecio((Double) precioSpn.getValue());
                this.val.setStock((Integer) stockSpn.getValue());
                this.val.setDescripcion(descripcionTxt.getText());

                Gestor.replace(this.val);
            } catch (Exception e) {
                System.out.println("Error al guardar cambios: " + e.getMessage());
            }
        });
    }

    /** Construye los controles para editar el producto seleccionado. */
    @Override
    protected void frame() {
        this.topPnl.setVisible(val.getId() != 0);
        if (val.getId() == 0) {
            addBanner("Editor de Productos", "Selecciona un Producto para editar...");
        } else {
            addTitle("ID: " + val.getId(), 16);

            addSubEditor("Nombre", nombreTxt);
            addSubEditor("Precio", precioSpn);
            addSubEditor("Stock", stockSpn);
            addSubEditor("Descripcion", descripcionTxt);
            descripcionTxt.setRows(4);
        }
    }

    /** Carga en los controles los datos del producto seleccionado. */
    @Override
    protected void recargarDatos() {
        nombreTxt.setText(val.getNombre());
        precioSpn.setValue(val.getPrecio());
        stockSpn.setValue(val.getStock());
        descripcionTxt.setText(val.getDescripcion());
    }

    /** Devuelve el producto que está editando el formulario. */
    public Producto getVal() {
        return val;
    }

    /** Selecciona el producto y actualiza los controles del formulario. */
    public void setVal(Producto v) {
        this.val = Objects.requireNonNullElseGet(v, Producto::new);
        recargarDatos();
        regenerarUI();
    }
}
