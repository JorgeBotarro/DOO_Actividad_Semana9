package vista;

import data.Gestor;
import model.Producto;

import javax.swing.*;
import java.util.Objects;

public class EditorProducto extends Editor {
    Producto val;

    JTextField nombreTxt = new JTextField();
    JSpinner precioSpn = new JSpinner(new SpinnerNumberModel(0, 0, null, 0.1d));
    JSpinner stockSpn = new JSpinner(new SpinnerNumberModel(0, 0, null, 1));
    JTextArea descripcionTxt = new JTextArea();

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

    @Override
    protected void generarUI() {
        beginFrame();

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

        endFrame();
    }

    @Override
    protected void recargarDatos() {
        nombreTxt.setText(val.getNombre());
        precioSpn.setValue(val.getPrecio());
        stockSpn.setValue(val.getStock());
        descripcionTxt.setText(val.getDescripcion());
    }

    public Producto getVal() {
        return val;
    }

    public void setVal(Producto v) {
        this.val = Objects.requireNonNullElseGet(v, Producto::new);
        recargarDatos();
        generarUI();
    }
}
