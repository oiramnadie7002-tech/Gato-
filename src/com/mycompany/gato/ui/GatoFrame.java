package com.mycompany.gato.ui;

import com.mycompany.gato.logic.GatoLogic;
import javax.swing.*;
import java.awt.*;

public class GatoFrame extends JFrame {
    private JButton[] botones = new JButton[9];
    private JButton btnReiniciar;
    private GatoLogic logica;

    public GatoFrame() {
        logica = new GatoLogic();
        initUI();
    }

    private void initUI() {
        setTitle("Gato Pro - TicTacToe");
        setSize(450, 500); // Un poco más alto para el botón
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10)); // Espacio entre tablero y botón
        setLocationRelativeTo(null);

        // 1. Panel para el Tablero (Cuadrícula 3x3)
        JPanel panelTablero = new JPanel(new GridLayout(3, 3, 5, 5));
        panelTablero.setBackground(new Color(30, 30, 30));

        for (int i = 0; i < 9; i++) {
            final int index = i;
            botones[i] = new JButton("");
            botones[i].setFont(new Font("Arial", Font.BOLD, 50));
            botones[i].setBackground(Color.WHITE);
            botones[i].setFocusPainted(false);
            botones[i].addActionListener(e -> ejecutarJugada(index));
            panelTablero.add(botones[i]);
        }

        // 2. Botón de Reiniciar (Abajo)
        btnReiniciar = new JButton("Reiniciar Juego");
        btnReiniciar.setFont(new Font("Arial", Font.BOLD, 18));
        btnReiniciar.setBackground(new Color(70, 130, 180)); // Azul acero
        btnReiniciar.setForeground(Color.WHITE);
        btnReiniciar.addActionListener(e -> reiniciarTodo());

        // 3. Agregar componentes al JFrame
        add(panelTablero, BorderLayout.CENTER);
        add(btnReiniciar, BorderLayout.SOUTH);
    }

    private void ejecutarJugada(int index) {
        if (logica.registrarMovimiento(index)) {
            String jugadorActual = logica.getTurnoActual();
            botones[index].setText(jugadorActual);
            botones[index].setForeground(jugadorActual.equals("X") ? Color.BLUE : Color.RED);

            if (logica.hayGanador()) {
                JOptionPane.showMessageDialog(this, "¡Ganó " + jugadorActual + "!");
                // No reiniciamos automático para que el usuario use el botón si quiere
            } else if (logica.esEmpate()) {
                JOptionPane.showMessageDialog(this, "¡Empate!");
            } else {
                logica.cambiarTurno();
            }
        }
    }

    private void reiniciarTodo() {
        logica.reiniciar();
        for (JButton b : botones) {
            b.setText("");
        }
    }
}