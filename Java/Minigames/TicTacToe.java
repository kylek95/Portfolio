import java.util.Scanner;

/** Tic tac toe against an unbeatable minimax computer opponent. */
public class TicTacToe {
    private static final int[][] LINES = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
        {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
        {0, 4, 8}, {2, 4, 6}
    };

    public static void play(Scanner scanner) {
        char[] board = "123456789".toCharArray();
        System.out.println("You are X. Pick a square 1-9.");
        while (true) {
            print(board);
            System.out.print("Your move: ");
            String input = scanner.next();
            int move = input.length() == 1 ? input.charAt(0) - '1' : -1;
            if (move < 0 || move > 8 || !open(board, move)) {
                System.out.println("Invalid square.");
                continue;
            }
            board[move] = 'X';
            if (finished(board)) {
                return;
            }
            board[bestMove(board)] = 'O';
            if (finished(board)) {
                return;
            }
        }
    }

    private static boolean finished(char[] board) {
        char w = winner(board);
        if (w != ' ' || full(board)) {
            print(board);
            System.out.println(w == 'X' ? "You win!" : w == 'O' ? "Computer wins." : "It's a draw.");
            return true;
        }
        return false;
    }

    private static int bestMove(char[] board) {
        int best = -1;
        int bestScore = Integer.MIN_VALUE;
        for (int i = 0; i < 9; i++) {
            if (open(board, i)) {
                char saved = board[i];
                board[i] = 'O';
                int score = minimax(board, false);
                board[i] = saved;
                if (score > bestScore) {
                    bestScore = score;
                    best = i;
                }
            }
        }
        return best;
    }

    private static int minimax(char[] board, boolean computerTurn) {
        char w = winner(board);
        if (w == 'O') return 1;
        if (w == 'X') return -1;
        if (full(board)) return 0;
        int best = computerTurn ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        for (int i = 0; i < 9; i++) {
            if (open(board, i)) {
                char saved = board[i];
                board[i] = computerTurn ? 'O' : 'X';
                int score = minimax(board, !computerTurn);
                board[i] = saved;
                best = computerTurn ? Math.max(best, score) : Math.min(best, score);
            }
        }
        return best;
    }

    private static boolean open(char[] board, int i) {
        return board[i] != 'X' && board[i] != 'O';
    }

    private static boolean full(char[] board) {
        for (int i = 0; i < 9; i++) {
            if (open(board, i)) return false;
        }
        return true;
    }

    private static char winner(char[] board) {
        for (int[] line : LINES) {
            char a = board[line[0]];
            if ((a == 'X' || a == 'O') && a == board[line[1]] && a == board[line[2]]) {
                return a;
            }
        }
        return ' ';
    }

    private static void print(char[] b) {
        System.out.println();
        System.out.println(" " + b[0] + " | " + b[1] + " | " + b[2]);
        System.out.println("---+---+---");
        System.out.println(" " + b[3] + " | " + b[4] + " | " + b[5]);
        System.out.println("---+---+---");
        System.out.println(" " + b[6] + " | " + b[7] + " | " + b[8]);
        System.out.println();
    }

    public static void main(String[] args) {
        play(new Scanner(System.in));
    }
}
