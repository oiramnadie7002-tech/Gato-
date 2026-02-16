package com.mycompany.gato.logic;

/**
 * Esta clase contiene toda la inteligencia del juego.
 * No sabe nada de botones ni colores, solo de reglas y matrices.
 */
public class GatoLogic {
    private String[][] tablero;
    private String turnoActual;
    private boolean juegoTerminado;

    public GatoLogic() {
        tablero = new String[3][3];
        reiniciar();
    }

    // Inicializa o limpia el tablero
    public void reiniciar() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = "";
            }
        }
        turnoActual = "X";
        juegoTerminado = false;
    }

    // Registra el movimiento en la matriz interna
    public boolean registrarMovimiento(int index) {
        int fila = index / 3;
        int col = index % 3;

        if (tablero[fila][col].equals("") && !juegoTerminado) {
            tablero[fila][col] = turnoActual;
            return true;
        }
        return false;
    }

    public void cambiarTurno() {
        turnoActual = (turnoActual.equals("X")) ? "O" : "X";
    }

    public String getTurnoActual() {
        return turnoActual;
    }

    // Lógica principal: Verifica si hay 3 en línea
    public boolean hayGanador() {
        // Verificar filas y columnas
        for (int i = 0; i < 3; i++) {
            if (verificarLinea(tablero[i][0], tablero[i][1], tablero[i][2])) return true; // Filas
            if (verificarLinea(tablero[0][i], tablero[1][i], tablero[2][i])) return true; // Columnas
        }
        // Verificar diagonales
        if (verificarLinea(tablero[0][0], tablero[1][1], tablero[2][2])) return true;
        if (verificarLinea(tablero[0][2], tablero[1][1], tablero[2][0])) return true;

        return false;
    }

    private boolean verificarLinea(String s1, String s2, String s3) {
        if (s1.equals("")) return false;
        return s1.equals(s2) && s2.equals(s3);
    }

    public boolean esEmpate() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j].equals("")) return false;
            }
        }
        return !hayGanador();
    }
}