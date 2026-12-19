package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/** Panel base que organiza controles y acciones de los editores. */
public class Editor extends JPanel {
    protected JPanel panel = new JPanel();
    protected GridBagConstraints c = new GridBagConstraints();

    protected JPanel topPnl = new JPanel();
    protected JButton closeBtn = new JButton("❌");
    protected JButton okBtn = new JButton("✅");

    /** Inicializa la estructura común de un editor. */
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

    /** Limpia el contenido y prepara el diseño del formulario. */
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

    /** Añade el contenido predeterminado del formulario. */
    protected void frame() {
        addBanner("Implementa frame()", "para reemplazar este banner por defecto...");
    }

    /** Finaliza la actualización del contenido del formulario. */
    protected void endFrame() {
        this.panel.validate();
    }

    /** Reconstruye la interfaz usando los métodos de preparación y diseño. */
    protected void regenerarUI() {
        beginFrame();
        frame();
        endFrame();
    }

    /** Recarga los datos mostrados; las subclases definen su comportamiento. */
    protected void recargarDatos() {
        System.out.println("@Override este método en la subclase");
    }

    /** Añade un título y un mensaje informativo al formulario. */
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

    /** Añade un título centrado al formulario. */
    protected void addTitle(String title, int size) {
        this.c.gridwidth = 2;

        this.c.gridx = 0;
        this.c.fill = GridBagConstraints.BOTH;
        JLabel titleLbl = new JLabel(title, SwingConstants.CENTER);
        titleLbl.setFont(titleLbl.getFont().deriveFont(Font.BOLD, size));
        this.panel.add(titleLbl, this.c);

        ++this.c.gridy;
    }

    /** Añade un botón al formulario y enlaza su acción. */
    protected void addButton(String label, ActionListener onClick) {
        this.c.gridwidth = 2;

        this.c.gridx = 0;
        this.c.fill = GridBagConstraints.BOTH;
        JButton btn = new JButton(label);
        btn.addActionListener(onClick);
        this.panel.add(btn, this.c);

        ++this.c.gridy;
    }

    /** Añade una etiqueta y un componente al formulario. */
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

    /** Habilita el botón de cierre y registra su acción. */
    public void addCloseListener(ActionListener l) {
        closeBtn.setEnabled(true);
        closeBtn.addActionListener(l);
    }

    /** Habilita el botón de confirmación y registra su acción. */
    public void addOkListener(ActionListener l) {
        okBtn.setEnabled(true);
        okBtn.addActionListener(l);
    }

    /** Devuelve el panel que contiene los controles del editor. */
    public JPanel getPanel() {
        return this.panel;
    }

}
