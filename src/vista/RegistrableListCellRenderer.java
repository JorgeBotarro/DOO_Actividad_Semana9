package vista;

import interfaces.Registrable;

import javax.swing.*;
import java.awt.*;

/** Renderiza elementos registrables como resúmenes en una lista Swing. */
public class RegistrableListCellRenderer extends DefaultListCellRenderer {
    /** Configura la celda para mostrar el resumen del elemento. */
    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
        Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

        if (c instanceof JLabel) {
            ((JLabel) c).setText(((Registrable) value).getResumen());
        }

        return c;
    }
}
