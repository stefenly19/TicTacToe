import java.util.Scanner;

public class TicTacToe {
    private static char[][] board = new char[3][3];
    private static char currentPlayer = 'X';
    private static String playerLabel = "A";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        resetBoard();

        String greeting = """
                +--------------------------------------+
                |        WELCOME TO TIC TAC TOE        |
                +--------------------------------------+
                |     PLAYER A (X) vs PLAYER B (O)     |
                +......................................+
                """;
        System.out.println(greeting);
        while (true) {
            displayBoard();
            System.out.println("=> Player " + playerLabel + " (" + currentPlayer + ")");
            System.out.print("[+] Enter row (1-3) and col (1-3): ");

            int row, col;
            try {
                row = scanner.nextInt() - 1;
                col = scanner.nextInt() - 1;
            } catch (Exception e) {
                System.out.println("Invalid input! Use numbers 1, 2, or 3.");
                scanner.nextLine();
                continue;
            }

            if (isValidMove(row, col)) {
                board[row][col] = currentPlayer;

                if (checkWin()) {
                    displayBoard();
                    System.out.println("🎉 PLAYER " + playerLabel + " WINS!");
                    handleReset();
                } else if (isBoardFull()) {
                    displayBoard();
                    System.out.println("🤝 DRAW! Resetting game...");
                    handleReset();
                } else {
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                    playerLabel = (playerLabel.equals("A")) ? "B" : "A";
                }
            } else {
                System.out.println("⚠️ Invalid move! Try again.");
            }
        }
    }

    private static void handleReset() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        resetBoard();
        currentPlayer = 'X';
        playerLabel = "A";
        System.out.println("\n--- NEW GAME STARTED ---");
    }

    private static void resetBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) board[i][j] = '-';
        }
    }

    private static void displayBoard() {
        for (int i = 0; i < 3; i++) {
            System.out.println("-------------");
            for (int j = 0; j < 3; j++) {
                System.out.print("| " + board[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println("-------------");
    }

    private static boolean isValidMove(int r, int c) {
        return (r >= 0 && r < 3 && c >= 0 && c < 3 && board[r][c] == '-');
    }

    private static boolean isBoardFull() {
        for (char[] row : board) {
            for (char cell : row) {
                if (cell == '-') return false;
            }
        }
        return true;
    }

    private static boolean checkWin() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != '-' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) return true;
            if (board[0][i] != '-' && board[0][i] == board[1][i] && board[1][i] == board[2][i]) return true;
        }
        return (board[1][1] != '-' &&
                ((board[0][0] == board[1][1] && board[1][1] == board[2][2]) ||
                        (board[0][2] == board[1][1] && board[1][1] == board[2][0])));
    }
}