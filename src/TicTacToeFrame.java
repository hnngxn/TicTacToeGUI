import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeFrame extends JFrame {

    private static final int ROW = 3;
    private static final int COL = 3;

    private String[][] board = new String[ROW][COL];
    private TicTacToeTile[][] tiles = new TicTacToeTile[ROW][COL];

    private String player = "X";
    private int moveCnt = 0;

    private final int MOVES_FOR_WIN = 5;
    private final int MOVES_FOR_TIE = 7;

    public TicTacToeFrame() {
        setTitle("Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create the 3x3 board panel
        JPanel boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(ROW, COL));

        // ONE listener instance shared by all tiles
        TileListener listener = new TileListener();

        for (int row = 0; row < ROW; row++) {
            for (int col = 0; col < COL; col++) {
                tiles[row][col] = new TicTacToeTile(row, col);
                tiles[row][col].setText(" ");
                tiles[row][col].setFont(new Font("Arial", Font.BOLD, 60));
                tiles[row][col].setPreferredSize(new Dimension(100, 100));
                tiles[row][col].addActionListener(listener);
                boardPanel.add(tiles[row][col]);
            }
        }

        // Quit button at the bottom
        JButton quitBtn = new JButton("Quit");
        quitBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Thanks for playing!");
            System.exit(0);
        });

        add(boardPanel, BorderLayout.CENTER);
        add(quitBtn, BorderLayout.SOUTH);

        clearBoard();

        pack();
        setVisible(true);
    }

    // -------------------------------------------------------
    // Inner class: one listener for all 9 tile buttons
    // -------------------------------------------------------
    private class TileListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            TicTacToeTile tile = (TicTacToeTile) e.getSource();
            int row = tile.getRow();
            int col = tile.getCol();

            // Block invalid moves
            if (!isValidMove(row, col)) {
                JOptionPane.showMessageDialog(TicTacToeFrame.this,
                        "Invalid move! That square is already taken.",
                        "Invalid Move",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Make the move
            board[row][col] = player;
            tiles[row][col].setText(player);
            moveCnt++;

            // Check for a win (earliest possible is move 5)
            if (moveCnt >= MOVES_FOR_WIN && isWin(player)) {
                JOptionPane.showMessageDialog(TicTacToeFrame.this,
                        "Player " + player + " wins!",
                        "We have a winner!",
                        JOptionPane.INFORMATION_MESSAGE);
                askPlayAgain();
                return;
            }

            // Check for a tie (earliest possible is move 7)
            if (moveCnt >= MOVES_FOR_TIE && isTie()) {
                JOptionPane.showMessageDialog(TicTacToeFrame.this,
                        "It's a Tie!",
                        "Tie Game",
                        JOptionPane.INFORMATION_MESSAGE);
                askPlayAgain();
                return;
            }

            // Switch player
            player = player.equals("X") ? "O" : "X";
        }
    }

    // -------------------------------------------------------
    // Helper methods
    // -------------------------------------------------------
    private void clearBoard() {
        moveCnt = 0;
        player = "X";
        for (int row = 0; row < ROW; row++) {
            for (int col = 0; col < COL; col++) {
                board[row][col] = " ";
                if (tiles[row][col] != null) {
                    tiles[row][col].setText(" ");
                }
            }
        }
    }

    private boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    private void askPlayAgain() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Would you like to play again?",
                "Play Again?",
                JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            clearBoard();
        } else {
            JOptionPane.showMessageDialog(this, "Thanks for playing!");
            System.exit(0);
        }
    }

    // -------------------------------------------------------
    // Win / Tie logic (copied from TicTacToe.java, static removed)
    // -------------------------------------------------------
    private boolean isWin(String player) {
        if (isColWin(player) || isRowWin(player) || isDiagnalWin(player)) {
            return true;
        }
        return false;
    }

    private boolean isColWin(String player) {
        for (int col = 0; col < COL; col++) {
            if (board[0][col].equals(player) &&
                    board[1][col].equals(player) &&
                    board[2][col].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private boolean isRowWin(String player) {
        for (int row = 0; row < ROW; row++) {
            if (board[row][0].equals(player) &&
                    board[row][1].equals(player) &&
                    board[row][2].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private boolean isDiagnalWin(String player) {
        if (board[0][0].equals(player) &&
                board[1][1].equals(player) &&
                board[2][2].equals(player)) {
            return true;
        }
        if (board[0][2].equals(player) &&
                board[1][1].equals(player) &&
                board[2][0].equals(player)) {
            return true;
        }
        return false;
    }

    private boolean isTie() {
        boolean xFlag = false;
        boolean oFlag = false;

        // Check rows
        for (int row = 0; row < ROW; row++) {
            xFlag = false;
            oFlag = false;
            if (board[row][0].equals("X") || board[row][1].equals("X") || board[row][2].equals("X"))
                xFlag = true;
            if (board[row][0].equals("O") || board[row][1].equals("O") || board[row][2].equals("O"))
                oFlag = true;
            if (!(xFlag && oFlag))
                return false;
        }

        // Check columns
        for (int col = 0; col < COL; col++) {
            xFlag = false;
            oFlag = false;
            if (board[0][col].equals("X") || board[1][col].equals("X") || board[2][col].equals("X"))
                xFlag = true;
            if (board[0][col].equals("O") || board[1][col].equals("O") || board[2][col].equals("O"))
                oFlag = true;
            if (!(xFlag && oFlag))
                return false;
        }

        // Check diagonal top-left to bottom-right
        xFlag = false;
        oFlag = false;
        if (board[0][0].equals("X") || board[1][1].equals("X") || board[2][2].equals("X"))
            xFlag = true;
        if (board[0][0].equals("O") || board[1][1].equals("O") || board[2][2].equals("O"))
            oFlag = true;
        if (!(xFlag && oFlag))
            return false;

        // Check diagonal top-right to bottom-left
        xFlag = false;
        oFlag = false;
        if (board[0][2].equals("X") || board[1][1].equals("X") || board[2][0].equals("X"))
            xFlag = true;
        if (board[0][2].equals("O") || board[1][1].equals("O") || board[2][0].equals("O"))
            oFlag = true;
        if (!(xFlag && oFlag))
            return false;

        return true;
    }
}