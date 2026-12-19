package vista;

import data.Gestor;
import interfaces.Registrable;
import model.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/** Muestra y permite gestionar una lista de elementos registrables. */
public class ListRegistrable extends JPanel {
    Registrable template;
    JList<Registrable> list;
    ListModel<Registrable> model;
    List<Runnable> selListeners = new ArrayList<>();
    List<Runnable> addListeners = new ArrayList<>();
    List<Runnable> remListeners = new ArrayList<>();

    JButton addBtn;
    JButton removeBtn;

    /** Crea la lista con una plantilla y un modelo de datos. */
    public ListRegistrable(Registrable template, ListModel<Registrable> model) {
        setModel(model);

        setLayout(new BorderLayout(4, 4));

        list = new JList<>(model);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setCellRenderer(new RegistrableListCellRenderer());
        JScrollPane listScr = new JScrollPane(list);
        add(listScr, BorderLayout.CENTER);

        JPanel btnPnl = new JPanel();
        btnPnl.setLayout(new FlowLayout(FlowLayout.LEFT));
        addBtn = new JButton("+");
        btnPnl.add(addBtn);

        removeBtn = new JButton("-");
        removeBtn.setEnabled(false);
        btnPnl.add(removeBtn);

        add(btnPnl, BorderLayout.SOUTH);

        setTemplate(template);

        removeBtn.addActionListener(e -> {
            Registrable rp = list.getSelectedValue();
            if (rp != null) {
                Gestor.remove(rp.getId());
                for (Runnable remListener : remListeners) {
                    remListener.run();
                }
            }
        });

        list.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                removeBtn.setEnabled(list.getSelectedValue() != null);
                for (Runnable l : selListeners) {
                    l.run();
                }
            }
        });
    }

    /** Cambia la plantilla usada para crear nuevos elementos. */
    public void setTemplate(Registrable template) {
        this.template = template;

        for (ActionListener l : addBtn.getActionListeners()) {
            addBtn.removeActionListener(l);
        }
        addBtn.addActionListener(_ -> {
            Registrable nr = null;

            try {
                if (this.template instanceof Persona tmp) {
                    if (tmp instanceof Cliente cl) {
                        nr = new Cliente(cl);
                    } else if (tmp instanceof Empleado em) {
                        nr = new Empleado(em);
                    } else {
                        nr = new Persona(tmp);
                    }
                } else if (this.template instanceof Producto pr) {
                    nr = new Producto(pr);
                } else if (this.template instanceof Tarjeta tj) {
                    nr = new Tarjeta(tj);
                }
            } catch (Exception _) {
            }

            if (nr != null) {
                nr.registrar();
                for (Runnable addListener : addListeners) {
                    addListener.run();
                }
            }
        });
    }

    /** Asigna el modelo que contiene los elementos de la lista. */
    public void setModel(ListModel<Registrable> model) {
        this.model = model;
    }

    /** Devuelve el elemento seleccionado en la lista. */
    public Registrable getSelected() {
        return list.getSelectedValue();
    }

    /** Registra una acción que se ejecuta al agregar un elemento. */
    public void addAddListener(Runnable listener) {
        addListeners.add(listener);
    }

    /** Registra una acción que se ejecuta al eliminar un elemento. */
    public void addRemoveListener(Runnable listener) {
        remListeners.add(listener);
    }

    /** Registra una acción que se ejecuta al cambiar la selección. */
    public void addSelectionListener(Runnable listener) {
        selListeners.add(listener);
    }

    /** Quita la selección actual de la lista. */
    public void clearSelection() {
        list.clearSelection();
    }
}
