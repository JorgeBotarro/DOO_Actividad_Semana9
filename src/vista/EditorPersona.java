package vista;

import data.Gestor;
import model.Persona;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class EditorPersona extends Editor {
    Persona val;

    JTextField nombreTxt;
    JTextField apellidoTxt;
    JTextField direccionRegionTxt;
    JTextField direccionComunaTxt;
    JTextField direccionCiudadTxt;
    JTextField direccionCalleTxt;
    JSpinner direccionNumeroSpn;
    JTextField rutTxt;

    public EditorPersona(Persona p) {
        super();

        this.nombreTxt = new JTextField();
        this.apellidoTxt = new JTextField();
        this.direccionRegionTxt = new JTextField();
        this.direccionComunaTxt = new JTextField();
        this.direccionCiudadTxt = new JTextField();
        this.direccionCalleTxt = new JTextField();
        this.direccionNumeroSpn = new JSpinner(new SpinnerNumberModel(1, 1, null, 1));
        this.rutTxt = new JTextField();

        setVal(p);
    }

    @Override
    protected void generarUI() {
        removeAll();
        invalidate();
        repaint();

        if (val.getId() == 0) {
            setLayout(new BorderLayout());
            JLabel msgLbl = new JLabel("Selecciona una Persona para editar...", SwingConstants.CENTER);
            msgLbl.setFont(msgLbl.getFont().deriveFont(Font.BOLD, 16));
            add(msgLbl, BorderLayout.CENTER);
        } else {
            recargarDatos();

            setLayout(new GridBagLayout());
            GridBagConstraints c = new GridBagConstraints();
            c.gridy = 0;

            addTitle("ID: " + val.getId(), 16, c);

            addSubEditor("Nombre", c, nombreTxt);
            addSubEditor("Apellido", c, apellidoTxt);
            addSubEditor("Region", c, direccionRegionTxt);
            addSubEditor("Comuna", c, direccionComunaTxt);
            addSubEditor("Ciudad", c, direccionCiudadTxt);
            addSubEditor("Calle", c, direccionCalleTxt);
            addSubEditor("Nº Casa", c, direccionNumeroSpn);
            addSubEditor("Rut", c, rutTxt);

            addButton("Guardar Cambios", c, _ -> {
                try {
                    this.val.setNombre(this.nombreTxt.getText());
                    this.val.setApellido(this.apellidoTxt.getText());
                    this.val.getDireccion().setRegion(this.direccionRegionTxt.getText());
                    this.val.getDireccion().setComuna(this.direccionComunaTxt.getText());
                    this.val.getDireccion().setCiudad(this.direccionCiudadTxt.getText());
                    this.val.getDireccion().setCalle(this.direccionCiudadTxt.getText());
                    this.val.getDireccion().setNumero((Integer) this.direccionNumeroSpn.getValue());
                    this.val.getRut().setRut(this.rutTxt.getText());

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
        nombreTxt.setText(val.getNombre());
        apellidoTxt.setText(val.getApellido());
        direccionRegionTxt.setText(val.getDireccion().getRegion());
        direccionComunaTxt.setText(val.getDireccion().getComuna());
        direccionCiudadTxt.setText(val.getDireccion().getCiudad());
        direccionCalleTxt.setText(val.getDireccion().getCalle());
        direccionNumeroSpn.setValue(val.getDireccion().getNumero());
        rutTxt.setText(val.getRut().getRut());
    }

    public Persona getVal() {
        return val;
    }

    public void setVal(Persona v) {
        this.val = Objects.requireNonNullElseGet(v, Persona::new);
        generarUI();
    }
}
