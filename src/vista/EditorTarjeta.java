package vista;

import data.Gestor;
import model.Tarjeta;

import javax.swing.*;
import java.util.Objects;

/** Permite consultar y modificar el número de una tarjeta. */
public class EditorTarjeta extends Editor {
    Tarjeta val;

    JTextField numeroTxt = new JTextField();

    /** Crea el editor y configura el guardado del número de tarjeta. */
    public EditorTarjeta(Tarjeta t) {
        setVal(t);

        addOkListener(_ -> {
            try {
                this.val.setNumero(numeroTxt.getText());

                Gestor.replace(this.val);
            } catch (Exception e) {
                System.out.println("Error al guardar cambios: " + e.getMessage());
            }
        });
    }

    /** Construye los controles para editar la tarjeta seleccionada. */
    @Override
    protected void frame() {
        this.topPnl.setVisible(val.getId() != 0);
        if (val.getId() == 0) {
            addBanner("Editor de Tarjetas", "Selecciona una Tarjeta para editar...");
        } else {
            addTitle("ID: " + val.getId(), 16);

            addSubEditor("Numero", numeroTxt);
        }
    }

    /** Carga en el control el número de la tarjeta seleccionada. */
    @Override
    protected void recargarDatos() {
        numeroTxt.setText(val.getNumero());
    }

    /** Devuelve la tarjeta que está editando el formulario. */
    public Tarjeta getVal() {
        return val;
    }

    /** Selecciona la tarjeta y actualiza los controles del formulario. */
    public void setVal(Tarjeta v) {
        this.val = Objects.requireNonNullElseGet(v, Tarjeta::new);
        recargarDatos();
        regenerarUI();
    }
}
