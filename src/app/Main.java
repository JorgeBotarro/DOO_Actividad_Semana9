package app;

import javax.swing.*;

public class Main {
    void main() {
        SwingUtilities.invokeLater(() -> new App().setVisible(true));
    }
}
