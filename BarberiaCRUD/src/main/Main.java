package main;

import javax.swing.SwingUtilities;
import vista.VistaCliente;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VistaCliente v = new VistaCliente();
            v.setLocationRelativeTo(null); // Centrar ventana
            v.setVisible(true);
        });
    }
}