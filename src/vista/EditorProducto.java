package vista;

import data.Gestor;
import model.Producto;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class EditorProducto extends Editor {
    Producto val;

    JTextField nombreTxt;
    JSpinner precioSpn;
    JSpinner stockSpn;
    JTextArea descripcionTxt;

    public EditorProducto(Producto val) {
        super();

        this.nombreTxt = new JTextField();
        this.precioSpn = new JSpinner(new SpinnerNumberModel(0, 0, null, 0.1d));
        this.stockSpn = new JSpinner(new SpinnerNumberModel(0, 0, null, 1));
        this.descripcionTxt = new JTextArea();

        setVal(val);
    }

    @Override
    protected void generarUI() {
        removeAll();
        invalidate();
        repaint();

        if (val.getId() == 0) {
            setLayout(new BorderLayout());
            JLabel msgLbl = new JLabel("Selecciona un Producto para editar...", SwingConstants.CENTER);
            msgLbl.setFont(msgLbl.getFont().deriveFont(Font.BOLD, 16));
            add(msgLbl, BorderLayout.CENTER);
        } else {
            recargarDatos();

            setLayout(new GridBagLayout());
            GridBagConstraints c = new GridBagConstraints();
            c.gridy = 0;

            addTitle("ID: " + val.getId(), 16, c);

            addSubEditor("Nombre", c, nombreTxt);
            addSubEditor("Precio", c, precioSpn);
            addSubEditor("Stock", c, stockSpn);
            addSubEditor("Descripcion", c, descripcionTxt);
            descripcionTxt.setRows(4);

            addButton("Guardar Cambios", c, _ -> {
                try {
                    this.val.setNombre(nombreTxt.getText());
                    this.val.setPrecio((Double) precioSpn.getValue());
                    this.val.setStock((Integer) stockSpn.getValue());
                    this.val.setDescripcion(descripcionTxt.getText());

                    Gestor.add(this.val);
                } catch (Exception e) {
                    System.out.println("Error al guardar cambios: " + e.getMessage());
                }
            });
        }

        validate();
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
        generarUI();
    }
}
