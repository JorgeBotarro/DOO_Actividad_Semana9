package vista;

import data.Gestor;
import model.Cliente;
import model.Empleado;
import model.Persona;

import javax.swing.*;
import java.util.Objects;

/** Permite consultar y modificar los datos de una persona. */
public class EditorPersona extends Editor {
    Persona val;

    JTextField nombreTxt = new JTextField();
    JTextField apellidoTxt = new JTextField();
    JTextField direccionRegionTxt = new JTextField();
    JTextField direccionComunaTxt = new JTextField();
    JTextField direccionCiudadTxt = new JTextField();
    JTextField direccionCalleTxt = new JTextField();
    JSpinner direccionNumeroSpn = new JSpinner(new SpinnerNumberModel(1, 1, null, 1));
    JTextField rutTxt = new JTextField();
    // Subclase Cliente
    JSpinner clMesesSubscritoSpn = new JSpinner(new SpinnerNumberModel(0, 0, null, 1));
    // Subclase Empleado
    JTextField emEspecialidadTxt = new JTextField();

    /** Crea el editor y configura el guardado de los datos personales. */
    public EditorPersona(Persona p) {
        setVal(p);

        addOkListener(_ -> {
            try {
                this.val.setNombre(this.nombreTxt.getText());
                this.val.setApellido(this.apellidoTxt.getText());
                this.val.getDireccion().setRegion(this.direccionRegionTxt.getText());
                this.val.getDireccion().setComuna(this.direccionComunaTxt.getText());
                this.val.getDireccion().setCiudad(this.direccionCiudadTxt.getText());
                this.val.getDireccion().setCalle(this.direccionCiudadTxt.getText());
                this.val.getDireccion().setNumero((Integer) this.direccionNumeroSpn.getValue());
                this.val.getRut().setRut(this.rutTxt.getText());

                Gestor.replace(this.val);
            } catch (Exception e) {
                System.out.println("Error al guardar cambios: " + e.getMessage());
            }
        });
    }

    /** Construye los controles según el tipo de persona seleccionado. */
    @Override
    protected void frame() {
        this.topPnl.setVisible(val.getId() != 0);
        if (val.getId() == 0) {
            addBanner("Editor de Personas", "Selecciona una Persona para editar...");
        } else {
            addTitle("ID: " + val.getId(), 16);

            addSubEditor("Nombre", nombreTxt);
            addSubEditor("Apellido", apellidoTxt);
            addSubEditor("Region", direccionRegionTxt);
            addSubEditor("Comuna", direccionComunaTxt);
            addSubEditor("Ciudad", direccionCiudadTxt);
            addSubEditor("Calle", direccionCalleTxt);
            addSubEditor("Nº Casa", direccionNumeroSpn);
            addSubEditor("Rut", rutTxt);

            if (this.val instanceof Cliente sc) {
                addSubEditor("Meses Subscrito", clMesesSubscritoSpn);
            } else if (this.val instanceof Empleado sc) {
                addSubEditor("Especialidad", emEspecialidadTxt);
            }
        }
    }

    /** Carga en los controles los datos de la persona seleccionada. */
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

        if (this.val instanceof Cliente sc) {
            clMesesSubscritoSpn.setValue(sc.getMesesSubscrito());
        } else if (this.val instanceof Empleado sc) {
            emEspecialidadTxt.setText(sc.getEspecialidad());
        }
    }

    /** Devuelve la persona que está editando el formulario. */
    public Persona getVal() {
        return val;
    }

    /** Selecciona la persona y actualiza los controles del formulario. */
    public void setVal(Persona v) {
        this.val = Objects.requireNonNullElseGet(v, Persona::new);
        recargarDatos();
        regenerarUI();
    }
}
