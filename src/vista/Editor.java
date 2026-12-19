package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class Editor extends JPanel {
    protected JPanel panel = new JPanel();
    protected GridBagConstraints c = new GridBagConstraints();

    protected JPanel topPnl = new JPanel();
    protected JButton closeBtn = new JButton("❌");
    protected JButton okBtn = new JButton("✅");

    public Editor() {
        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);

        topPnl.setLayout(new FlowLayout(FlowLayout.RIGHT));

        okBtn.setEnabled(false);
        okBtn.setPreferredSize(new Dimension(24, 24));
        topPnl.add(okBtn);

        closeBtn.setEnabled(false);
        closeBtn.setPreferredSize(new Dimension(24, 24));
        topPnl.add(closeBtn);

        add(topPnl, BorderLayout.NORTH);
    }

    protected void beginFrame() {
        this.panel.removeAll();
        this.panel.invalidate();
        this.panel.repaint();

        this.panel.setLayout(new GridBagLayout());
        this.c = new GridBagConstraints();
        this.c.fill = GridBagConstraints.BOTH;
        this.c.gridx = 0;
        this.c.gridy = 0;
    }

    protected void frame() {
        addBanner("Implementa frame()", "para reemplazar este banner por defecto...");
    }

    protected void endFrame() {
        this.panel.validate();
    }

    protected void regenerarUI() {
        beginFrame();
        frame();
        endFrame();
    }

    protected void recargarDatos() {
        System.out.println("@Override este método en la subclase");
    }

    protected void addBanner(String title, String msg) {
        this.c.gridwidth = 2;

        this.c.gridx = 0;
        this.c.fill = GridBagConstraints.BOTH;
        JLabel titleLbl = new JLabel(title, SwingConstants.CENTER);
        titleLbl.setFont(titleLbl.getFont().deriveFont(Font.BOLD, 18));
        this.panel.add(titleLbl, this.c);
        ++this.c.gridy;

        JLabel msgLbl = new JLabel(msg, SwingConstants.CENTER);
        msgLbl.setFont(msgLbl.getFont().deriveFont(Font.BOLD, 14));
        this.panel.add(msgLbl, this.c);
        ++this.c.gridy;
    }

    protected void addTitle(String title, int size) {
        this.c.gridwidth = 2;

        this.c.gridx = 0;
        this.c.fill = GridBagConstraints.BOTH;
        JLabel titleLbl = new JLabel(title, SwingConstants.CENTER);
        titleLbl.setFont(titleLbl.getFont().deriveFont(Font.BOLD, size));
        this.panel.add(titleLbl, this.c);

        ++this.c.gridy;
    }

    protected void addButton(String label, ActionListener onClick) {
        this.c.gridwidth = 2;

        this.c.gridx = 0;
        this.c.fill = GridBagConstraints.BOTH;
        JButton btn = new JButton(label);
        btn.addActionListener(onClick);
        this.panel.add(btn, this.c);

        ++this.c.gridy;
    }

    protected void addSubEditor(String label, JComponent comp) {
        this.c.gridwidth = 1;

        this.c.gridx = 0;
        this.c.fill = GridBagConstraints.BOTH;
        this.panel.add(new JLabel(label), this.c);

        if (comp != null) {
            this.c.gridx = 1;
            this.panel.add(comp, this.c);
        }

        ++this.c.gridy;
    }

    public void addCloseListener(ActionListener l) {
        closeBtn.setEnabled(true);
        closeBtn.addActionListener(l);
    }

    public void addOkListener(ActionListener l) {
        okBtn.setEnabled(true);
        okBtn.addActionListener(l);
    }

    public JPanel getPanel() {
        return this.panel;
    }

}
