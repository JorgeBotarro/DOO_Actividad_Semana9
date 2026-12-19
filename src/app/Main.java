package app;

import javax.swing.*;

/** Punto de entrada que inicia la interfaz gráfica. */
public class Main {
    /** Abre la ventana principal en el hilo de eventos de Swing. */
    void main() {
        SwingUtilities.invokeLater(() -> new App().setVisible(true));
    }
}
