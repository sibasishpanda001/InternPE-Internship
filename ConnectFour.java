import java.util.Scanner;

public class ConnectFour {
    private static final int ROWS = 6;
    private static final int COLUMNS = 7;
    private static final char EMPTY = '-';
    private static final char PLAYER_ONE = 'X';
    private static final char PLAYER_TWO = 'O';

    private static char[][] board = new char[ROWS][COLUMNS];
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeBoard();
        printBoard();
        boolean gameWon = false;
        char currentPlayer = PLAYER_ONE;

        while (!gameWon && !isBoardFull()) {
            System.out.println("Player " + (currentPlayer == PLAYER_ONE ? "1" : "2") + "'s turn (" + currentPlayer + ")");
            int column = getPlayerMove(currentPlayer);
            int row = dropPiece(currentPlayer, column);
            printBoard();

            if (checkWin(currentPlayer, row, column)) {
                System.out.println("Player " + (currentPlayer == PLAYER_ONE ? "1" : "2") + " wins!");
                gameWon = true;
            } else {
                currentPlayer = (currentPlayer == PLAYER_ONE) ? PLAYER_TWO : PLAYER_ONE;
            }
        }

        if (!gameWon) {
            System.out.println("It's a tie!");
        }
    }

    private static void initializeBoard() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                board[i][j] = EMPTY;
            }
        }
    }

    private static void printBoard() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    private static int getPlayerMove(char player) {
        int column;
        do {
            System.out.print("Enter a column (1-" + COLUMNS + "): ");
            column = scanner.nextInt() - 1;
        } while (column < 0 || column >= COLUMNS || board[0][column] != EMPTY);
        return column;
    }

    private static int dropPiece(char player, int column) {
        for (int i = ROWS - 1; i >= 0; i--) {
            if (board[i][column] == EMPTY) {
                board[i][column] = player;
                return i;
            }
        }
        return -1;
    }

    private static boolean checkWin(char player, int row, int column) {
        return (checkDirection(player, row, column, 1, 0) + checkDirection(player, row, column, -1, 0) >= 3 || // horizontal
                checkDirection(player, row, column, 0, 1) + checkDirection(player, row, column, 0, -1) >= 3 || // vertical
                checkDirection(player, row, column, 1, 1) + checkDirection(player, row, column, -1, -1) >= 3 || // diagonal /
                checkDirection(player, row, column, 1, -1) + checkDirection(player, row, column, -1, 1) >= 3);  // diagonal \
    }

    private static int checkDirection(char player, int row, int column, int rowDelta, int colDelta) {
        int count = 0;
        int r = row + rowDelta;
        int c = column + colDelta;
        while (r >= 0 && r < ROWS && c >= 0 && c < COLUMNS && board[r][c] == player) {
            count++;
            r += rowDelta;
            c += colDelta;
        }
        return count;
    }

    private static boolean isBoardFull() {
        for (int j = 0; j < COLUMNS; j++) {
            if (board[0][j] == EMPTY) {
                return false;
            }
        }
        return true;
    }
}