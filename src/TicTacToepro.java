import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToepro extends JFrame {
    private TicTacToePanel gamePanel;

    public TicTacToepro() {
        setTitle("Tic-Tac-Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        
        gamePanel = new TicTacToePanel();
        add(gamePanel);
        
        pack();
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicTacToepro());
    }
}

class TicTacToePanel extends JPanel {
    private static final int GRID_SIZE = 3;
    private static final int BUTTON_SIZE = 80;
    private static final int GAP = 5;
    private static final Color COLOR_X = new Color(0, 102, 204);     // Azul
    private static final Color COLOR_O = new Color(204, 0, 0);       // Rojo
    private static final Color COLOR_EMPTY = new Color(240, 240, 240);
    private static final Color COLOR_BORDER = new Color(50, 50, 50);
    private static final Font FONT = new Font("Arial", Font.BOLD, 32);
    
    private JButton[][] buttons;
    private char[][] board;
    private char currentPlayer;
    private boolean gameOver;
    private JButton resetButton;
    private JLabel statusLabel;

    public TicTacToePanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(200, 200, 200));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel superior para título y estado
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(200, 200, 200));
        statusLabel = new JLabel("Turno: X");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 16));
        topPanel.add(statusLabel, BorderLayout.WEST);
        add(topPanel, BorderLayout.NORTH);

        // Panel central para el tablero
        JPanel boardPanel = new JPanel(new GridLayout(GRID_SIZE, GRID_SIZE, GAP, GAP));
        boardPanel.setBackground(new Color(200, 200, 200));
        
        buttons = new JButton[GRID_SIZE][GRID_SIZE];
        board = new char[GRID_SIZE][GRID_SIZE];

        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                buttons[i][j] = new JButton();
                buttons[i][j].setPreferredSize(new Dimension(BUTTON_SIZE, BUTTON_SIZE));
                buttons[i][j].setFont(FONT);
                buttons[i][j].setFocusPainted(false);
                buttons[i][j].setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 2));
                buttons[i][j].setBackground(COLOR_EMPTY);
                buttons[i][j].setOpaque(true);
                
                int row = i;
                int col = j;
                buttons[i][j].addActionListener(e -> onButtonClicked(row, col));
                
                boardPanel.add(buttons[i][j]);
                board[i][j] = ' ';
            }
        }
        add(boardPanel, BorderLayout.CENTER);

        // Panel inferior para botón de reinicio
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(200, 200, 200));
        resetButton = new JButton("Reiniciar Juego");
        resetButton.setFont(new Font("Arial", Font.BOLD, 14));
        resetButton.setPreferredSize(new Dimension(150, 40));
        resetButton.addActionListener(e -> resetGame());
        bottomPanel.add(resetButton);
        add(bottomPanel, BorderLayout.SOUTH);

        currentPlayer = 'X';
        gameOver = false;
    }

    private void onButtonClicked(int row, int col) {
        if (gameOver) {
            return;
        }

        if (board[row][col] != ' ') {
            JOptionPane.showMessageDialog(this, 
                "Esta celda ya está ocupada. Intenta de nuevo.",
                "Movimiento inválido",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        board[row][col] = currentPlayer;
        updateButtonAppearance(row, col);

        if (checkWin(currentPlayer)) {
            gameOver = true;
            statusLabel.setText("¡El jugador " + currentPlayer + " ganó!");
            JOptionPane.showMessageDialog(this,
                "¡Felicidades! El jugador " + currentPlayer + " ganó la partida.",
                "Fin del Juego",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        if (isBoardFull()) {
            gameOver = true;
            statusLabel.setText("¡Empate!");
            JOptionPane.showMessageDialog(this,
                "¡El juego terminó en empate!",
                "Fin del Juego",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        statusLabel.setText("Turno: " + currentPlayer);
    }

    private void updateButtonAppearance(int row, int col) {
        JButton button = buttons[row][col];
        button.setText(String.valueOf(currentPlayer));
        
        if (currentPlayer == 'X') {
            button.setForeground(COLOR_X);
        } else {
            button.setForeground(COLOR_O);
        }
        
        button.setEnabled(false);
    }

    private boolean checkWin(char player) {
        // Verificar filas
        for (int i = 0; i < GRID_SIZE; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                return true;
            }
        }

        // Verificar columnas
        for (int j = 0; j < GRID_SIZE; j++) {
            if (board[0][j] == player && board[1][j] == player && board[2][j] == player) {
                return true;
            }
        }

        // Verificar diagonal principal
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
        }

        // Verificar diagonal secundaria
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }

        return false;
    }

    private boolean isBoardFull() {
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    private void resetGame() {
        currentPlayer = 'X';
        gameOver = false;
        statusLabel.setText("Turno: X");

        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                board[i][j] = ' ';
                buttons[i][j].setText("");
                buttons[i][j].setBackground(COLOR_EMPTY);
                buttons[i][j].setForeground(Color.BLACK);
                buttons[i][j].setEnabled(true);
            }
        }
    }
}
