package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class Editor extends JPanel {
    public Editor() {
        super();
    }

    protected void generarUI() {
        removeAll();
        invalidate();
        repaint();

        setLayout(new BorderLayout(4, 4));
        JLabel msgLbl = new JLabel("<html>Implementa generarUI()<br/>para reemplazarme</html>");
        msgLbl.setFont(msgLbl.getFont().deriveFont(Font.BOLD, 16));
        add(msgLbl, BorderLayout.CENTER);

        validate();
    }

    protected void recargarDatos() {
        System.out.println("@Override este metodo en la subclase");
    }

    protected void addTitle(String title, int size, GridBagConstraints c) {
        c.gridx = 0;
        c.gridwidth = 2;
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLbl = new JLabel(title, SwingConstants.CENTER);
        titleLbl.setFont(titleLbl.getFont().deriveFont(Font.BOLD, size));
        add(titleLbl, c);

        ++c.gridy;
    }

    protected void addButton(String label, GridBagConstraints c, ActionListener onClick) {
        c.gridwidth = 2;

        c.gridx = 0;
        c.fill = GridBagConstraints.BOTH;
        JButton btn = new JButton(label);
        btn.addActionListener(onClick);
        add(btn, c);

        ++c.gridy;
    }

    protected void addSubEditor(String label, GridBagConstraints c, JComponent comp) {
        c.gridwidth = 1;

        c.gridx = 0;
        c.fill = GridBagConstraints.BOTH;
        add(new JLabel(label), c);

        if (comp != null) {
            c.gridx = 1;
            add(comp, c);
        }

        ++c.gridy;
    }

}
