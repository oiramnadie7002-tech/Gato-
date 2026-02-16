package com.mycompany.gato.main;

import com.mycompany.gato.ui.GatoFrame; // CONEXIÓN: Importa la ventana
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Creamos la ventana y la hacemos visible
            GatoFrame pantalla = new GatoFrame();
            pantalla.setVisible(true);
        });
    }
}