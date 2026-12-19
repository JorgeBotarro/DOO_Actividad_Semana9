package app;

import data.Gestor;
import interfaces.Registrable;
import model.*;
import vista.EditorPersona;
import vista.EditorProducto;
import vista.EditorTarjeta;
import vista.ListRegistrable;

import javax.swing.*;
import javax.swing.plaf.basic.BasicComboBoxRenderer;
import java.awt.*;
import java.util.Objects;

public class App extends JFrame {
    DefaultListModel<Registrable> personaModel = new DefaultListModel<>();
    DefaultListModel<Registrable> productoModel = new DefaultListModel<>();
    DefaultListModel<Registrable> tarjetaModel = new DefaultListModel<>();

    public App() throws HeadlessException {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                Gestor.serializar();
            }
        });
        Gestor.deserializar();

        // Test things...

        try {
            Producto pr1 = new Producto("Prod1", 123.4d, 6, "Descripcion de Prod1");
            Producto pr2 = new Producto("Prod2", 234.5d, 7, "Descripcion de Prod2");
            Producto pr3 = new Producto("Prod3", 345.6d, 8, "Descripcion de Prod3");

            pr1.registrar();
            pr2.registrar();
            pr3.registrar();

            Persona p1 = new Persona("Jorge1", "Botarro1", new Direccion("Valparaiso", "Valparaiso", "Valparaiso", "Etchegaray", 68), new Rut("19.357.933-7"));
            Persona p2 = new Persona("Jorge2", "Botarro2", new Direccion("Valparaiso", "Valparaiso", "Valparaiso", "Etchegaray", 69), new Rut("19.357.933-7"));
            Empleado em1 = new Empleado("Empleado", "Numero1", new Direccion("Valparaiso", "Valparaiso", "Valparaiso", "Etchegaray", 70), new Rut("19.357.933-7"), "Finanzas");
            Cliente cl1 = new Cliente("Cliente", "Numero1", new Direccion("Valparaiso", "Valparaiso", "Valparaiso", "Etchegaray", 71), new Rut("19.357.933-7"), 4.0d);

            p1.registrar();
            p2.registrar();
            em1.registrar();
            cl1.registrar();

            Tarjeta t1 = new Tarjeta();
            Tarjeta t2 = new Tarjeta();
            Tarjeta t3 = new Tarjeta();

            t1.registrar();
            t2.registrar();
            t3.registrar();

            for (Registrable r : Gestor.getView()) {
                System.out.print(r.datosParaMostrar(0));
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Done.

        Runnable resetModel = () -> {
            this.productoModel.removeAllElements();
            this.personaModel.removeAllElements();
            this.tarjetaModel.removeAllElements();

            for (Registrable r : Gestor.getView()) {
                if (r instanceof Producto) {
                    this.productoModel.addElement(r);
                }
                if (r instanceof Persona) {
                    this.personaModel.addElement(r);
                }
                if (r instanceof Tarjeta) {
                    this.tarjetaModel.addElement(r);
                }
            }
        };
        Gestor.addListener(resetModel);
        resetModel.run();

        setLayout(new BorderLayout(4, 4));
        setSize(new Dimension(640, 480));
        setMinimumSize(new Dimension(640, 480));

        JLabel title = new JLabel("Llanquihue Tour v9", JLabel.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 16));
        add(title, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane(JTabbedPane.TOP);
        {
            // Vista de Registrables
            tabs.addTab("Ordenes", generarOrdenesPanel());
            tabs.addTab("Productos", generarProductosPanel());
            tabs.addTab("Personas", generarPersonasPanel());
            tabs.addTab("Tarjetas", generarTarjetasPanel());

            tabs.setSelectedIndex(2);
        }
        add(tabs, BorderLayout.CENTER);
    }

    JPanel generarOrdenesPanel() {
        JPanel panel = new JPanel();
        {
            JLabel title = new JLabel("Listado de Ordenes de Productos", JLabel.CENTER);
            panel.add(title, BorderLayout.NORTH);
        }
        return panel;
    }

    JPanel generarProductosPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(4, 4));
        panel.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));

        Producto template = new Producto();
        template.setNombre("Nuevo Producto");
        template.setDescripcion("Recuerda editar este producto");
        ListRegistrable list = new ListRegistrable(template, productoModel);
        panel.add(list, BorderLayout.WEST);

        EditorProducto ed = new EditorProducto(new Producto());
        JScrollPane edScr = new JScrollPane(ed);
        panel.add(edScr, BorderLayout.CENTER);

        list.addSelectionListener(() -> {
            ed.setVal(Objects.requireNonNullElseGet((Producto) list.getSelected(), Producto::new));
        });

        ed.addCloseListener(_ -> {
            list.clearSelection();
        });

        return panel;
    }

    JPanel generarPersonasPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(4, 4));
        panel.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));

        JPanel sidePnl = new JPanel();
        sidePnl.setLayout(new BorderLayout(4, 4));

        // Subclass selector
        Persona[] templates = {
                new Persona(),
                new Cliente(),
                new Empleado(),
        };
        templates[0].setNombre("Persona");
        templates[0].setApellido(" ");
        templates[1].setNombre("Cliente");
        templates[1].setApellido(" ");
        templates[2].setNombre("Empleado");
        templates[2].setApellido(" ");

        ListRegistrable list = new ListRegistrable(templates[0], personaModel);
        sidePnl.add(list, BorderLayout.CENTER);

        JComboBox<Persona> comboBox = new JComboBox<>();
        for (Persona s : templates) {
            comboBox.addItem(s);
        }
        comboBox.setSelectedIndex(0);
        comboBox.setEditable(false);
        comboBox.addActionListener(e -> {
            if (e.getSource() == comboBox) {
                Persona p = (Persona) comboBox.getSelectedItem();
                if (p != null) {
                    list.setTemplate(p);
                }
            }
        });
        comboBox.setRenderer(new BasicComboBoxRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (c instanceof JLabel) {
                    ((JLabel) c).setText(((Persona) value).getResumen());
                }
                return c;
            }
        });
        sidePnl.add(comboBox, BorderLayout.SOUTH);

        panel.add(sidePnl, BorderLayout.WEST);

        EditorPersona ed = new EditorPersona(new Persona());
        JScrollPane edScr = new JScrollPane(ed);
        panel.add(edScr, BorderLayout.CENTER);

        list.addSelectionListener(() -> {
            ed.setVal(Objects.requireNonNullElseGet((Persona) list.getSelected(), Persona::new));
        });

        ed.addCloseListener(_ -> {
            list.clearSelection();
        });

        return panel;
    }

    JPanel generarTarjetasPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(4, 4));
        panel.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));

        Tarjeta template = new Tarjeta();
        ListRegistrable list = new ListRegistrable(template, tarjetaModel);
        panel.add(list, BorderLayout.WEST);

        EditorTarjeta ed = new EditorTarjeta(new Tarjeta());
        JScrollPane edScr = new JScrollPane(ed);
        panel.add(edScr, BorderLayout.CENTER);

        list.addSelectionListener(() -> {
            ed.setVal(Objects.requireNonNullElseGet((Tarjeta) list.getSelected(), Tarjeta::new));
        });

        ed.addCloseListener(_ -> {
            list.clearSelection();
        });

        return panel;
    }
}
