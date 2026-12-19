package vista;

import data.Gestor;
import model.Tarjeta;

import javax.swing.*;
import java.util.Objects;

public class EditorTarjeta extends Editor {
    Tarjeta val;

    JTextField numeroTxt = new JTextField();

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

    @Override
    protected void generarUI() {
        beginFrame();

        this.topPnl.setVisible(val.getId() != 0);
        if (val.getId() == 0) {
            addBanner("Editor de Tarjetas", "Selecciona una Tarjeta para editar...");
        } else {
            addTitle("ID: " + val.getId(), 16);

            addSubEditor("Numero", numeroTxt);
        }

        endFrame();
    }

    @Override
    protected void recargarDatos() {
        numeroTxt.setText(val.getNumero());
    }

    public Tarjeta getVal() {
        return val;
    }

    public void setVal(Tarjeta v) {
        this.val = Objects.requireNonNullElseGet(v, Tarjeta::new);
        recargarDatos();
        generarUI();
    }
}
