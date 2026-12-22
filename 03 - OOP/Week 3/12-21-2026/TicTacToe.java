import java.util.Scanner;

public class TicTacToe {

    static char[][] board = {
            { ' ', ' ', ' ' },
            { ' ', ' ', ' ' },
            { ' ', ' ', ' ' }
    };

    static void display() {
        System.out.println("-------------");

        for (int i = 0; i < 3; i++) {
            System.out.print("| ");

            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }

            System.out.println();
            System.out.println("-------------");
        }
    }

    static boolean checkWin(char player) {

        // Check rows and columns
        for (int i = 0; i < 3; i++) {

            if (board[i][0] == player &&
                    board[i][1] == player &&
                    board[i][2] == player) {
                return true;
            }

            if (board[0][i] == player &&
                    board[1][i] == player &&
                    board[2][i] == player) {
                return true;
            }
        }

        // Check diagonals
        if (board[0][0] == player &&
                board[1][1] == player &&
                board[2][2] == player) {
            return true;
        }

        if (board[0][2] == player &&
                board[1][1] == player &&
                board[2][0] == player) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char player = 'X';
        int row, col;
        int moves = 0;

        while (moves < 9) {

            display();

            System.out.println("Player " + player + " turn");

            System.out.print("Enter row (0-2): ");
            row = sc.nextInt();

            System.out.print("Enter column (0-2): ");
            col = sc.nextInt();

            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Invalid position! Try again.");
                continue;
            }

            if (board[row][col] != ' ') {
                System.out.println("Position already occupied! Try again.");
                continue;
            }

            board[row][col] = player;
            moves++;

            if (checkWin(player)) {
                display();
                System.out.println("Player " + player + " Wins!");
                break;
            }

            if (moves == 9) {
                display();
                System.out.println("Game Draw!");
                break;
            }

            if (player == 'X') {
                player = 'O';
            } else {
                player = 'X';
            }
        }

        sc.close();
    }
}