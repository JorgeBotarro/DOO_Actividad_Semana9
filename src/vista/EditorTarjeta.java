package vista;

import data.Gestor;
import model.Tarjeta;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class EditorTarjeta extends Editor {
    Tarjeta val;

    JTextField numeroTxt;

    public EditorTarjeta(Tarjeta t) {
        super();

        this.numeroTxt = new JTextField();

        setVal(t);
    }

    @Override
    protected void generarUI() {
        removeAll();
        invalidate();
        repaint();

        if (val.getId() == 0) {
            setLayout(new BorderLayout());
            JLabel msgLbl = new JLabel("Selecciona una Tarjeta para editar...", SwingConstants.CENTER);
            msgLbl.setFont(msgLbl.getFont().deriveFont(Font.BOLD, 16));
            add(msgLbl, BorderLayout.CENTER);
        } else {
            recargarDatos();

            setLayout(new GridBagLayout());
            GridBagConstraints c = new GridBagConstraints();
            c.gridy = 0;

            addTitle("ID: " + val.getId(), 16, c);

            addSubEditor("Numero", c, numeroTxt);

            addButton("Guardar Cambios", c, _ -> {
                try {
                    this.val.setNumero(numeroTxt.getText());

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
        numeroTxt.setText(val.getNumero());
    }

    public Tarjeta getVal() {
        return val;
    }

    public void setVal(Tarjeta v) {
        this.val = Objects.requireNonNullElseGet(v, Tarjeta::new);
        generarUI();
    }
}
