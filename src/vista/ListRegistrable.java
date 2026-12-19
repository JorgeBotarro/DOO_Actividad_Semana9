package vista;

import data.Gestor;
import interfaces.Registrable;
import model.Persona;
import model.Producto;
import model.Tarjeta;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ListRegistrable extends JPanel {
    Registrable template;
    JList<Registrable> list;
    ListModel<Registrable> model;
    List<Runnable> selListeners = new ArrayList<>();
    List<Runnable> addListeners = new ArrayList<>();
    List<Runnable> remListeners = new ArrayList<>();

    public ListRegistrable(Registrable template, ListModel<Registrable> model) {
        this.template = template;
        this.model = model;

        setLayout(new BorderLayout(4, 4));

        list = new JList<>(model);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setCellRenderer(new RegistrableListCellRenderer());
        JScrollPane listScr = new JScrollPane(list);
        add(listScr, BorderLayout.CENTER);

        JPanel btnPnl = new JPanel();
        btnPnl.setLayout(new FlowLayout(FlowLayout.LEFT));
        JButton addBtn = new JButton("+");
        btnPnl.add(addBtn);

        JButton removeBtn = new JButton("-");
        removeBtn.setEnabled(false);
        btnPnl.add(removeBtn);

        add(btnPnl, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            Registrable nr = null;

            try {
                if (template instanceof Persona) {
                    nr = new Persona((Persona) template);
                } else if (template instanceof Producto) {
                    nr = new Producto((Producto) template);
                } else if (template instanceof Tarjeta) {
                    nr = new Tarjeta((Tarjeta) template);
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

    public Registrable getSelected() {
        return list.getSelectedValue();
    }

    public void addAddListener(Runnable listener) {
        addListeners.add(listener);
    }

    public void addRemoveListener(Runnable listener) {
        remListeners.add(listener);
    }

    public void addSelectionListener(Runnable listener) {
        selListeners.add(listener);
    }

    public void clearSelection() {
        list.clearSelection();
    }
}
