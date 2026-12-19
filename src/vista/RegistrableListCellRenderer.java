package vista;

import interfaces.Registrable;

import javax.swing.*;
import java.awt.*;

public class RegistrableListCellRenderer extends DefaultListCellRenderer {
    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus)
    {
        Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

        if (c instanceof JLabel) { // it would work because DefaultListCellRenderer usually returns instance of JLabel
            ((JLabel)c).setText(((Registrable)value).getResumen());
        }

        return c;
    }
}
