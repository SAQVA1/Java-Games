import java.util.*;
public class TicTacToe {
    private static final char EMPTY = ' ';
    private static final char X = 'X';
    private static final char O = 'O';

    private final char[] board = new char[9]; // indices 0..8
    private char current = X;
    private final boolean vsAI;
    private final char humanMark;
    private final char aiMark;
    private final Scanner in = new Scanner(System.in);

    public TicTacToe(boolean vsAI, char humanMark) {
        Arrays.fill(board, EMPTY);
        this.vsAI = vsAI;
        this.humanMark = humanMark;
        this.aiMark = (humanMark == X) ? O : X;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== TIC-TAC-TOE =====");
        System.out.println("1) Human vs Human\n2) Human vs Computer");
        int mode = askInt(sc, "Choose mode (1/2): ", 1, 2);
        boolean vsAI = (mode == 2);
        char human = X; // default
        if (vsAI) {
            System.out.println("Do you want to be X (go first) or O? (X/O)");
            human = askXO(sc);
        }

        while (true) {
            TicTacToe game = new TicTacToe(vsAI, human);
            game.play();
            System.out.print("Play again? (y/n): ");
            String ans = sc.next().trim().toLowerCase();
            if (!ans.startsWith("y")) break;
        }
        System.out.println("Thanks for playing!");
    }

    private static int askInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                int v = Integer.parseInt(s);
                if (v >= min && v <= max) return v;
            } catch (NumberFormatException ignored) {}
            System.out.printf("Please enter a number between %d and %d.%n", min, max);
        }
    }

    private static char askXO(Scanner sc) {
        while (true) {
            System.out.print("> ");
            String s = sc.nextLine().trim().toUpperCase();
            if (s.equals("X") || s.equals("O")) return s.charAt(0);
            System.out.println("Type X or O.");
        }
    }

    private void play() {
        while (true) {
            printBoard();
            if (vsAI && current == aiMark) {
                System.out.println("Computer is thinking...");
                int move = bestMove();
                board[move] = aiMark;
            } else {
                makeHumanMove();
            }

            if (isWin(current)) {
                printBoard();
                System.out.println((current == aiMark && vsAI) ? "Computer wins!" : (current + " wins!"));
                return;
            }
            if (isDraw()) {
                printBoard();
                System.out.println("It's a draw!");
                return;
            }
            current = other(current);
        }
    }

    private void makeHumanMove() {
        int move;
        while (true) {
            System.out.println("Enter your move as 1-9 (positions shown below):");
            printBoardWithIndices();
            System.out.print("> ");
            String s = in.nextLine().trim();
            try {
                move = Integer.parseInt(s) - 1; // user 1..9
                if (move >= 0 && move < 9 && board[move] == EMPTY) break;
            } catch (NumberFormatException ignored) {}
            System.out.println("Invalid move. Try again.");
        }
        board[move] = current;
    }

    private void printBoard() {
        System.out.println();
        for (int r = 0; r < 3; r++) {
            int i = r * 3;
            System.out.printf(" %c | %c | %c %n", disp(board[i]), disp(board[i+1]), disp(board[i+2]));
            if (r < 2) System.out.println("---+---+---");
        }
        System.out.println();
    }

    private void printBoardWithIndices() {
        for (int r = 0; r < 3; r++) {
            int i = r * 3;
            System.out.printf(" %s | %s | %s %n",
                    dispIdx(i), dispIdx(i+1), dispIdx(i+2));
            if (r < 2) System.out.println("---+---+---");
        }
    }

    private String dispIdx(int i) {
        return (board[i] == EMPTY) ? String.valueOf(i + 1) : String.valueOf(board[i]);
    }

    private char disp(char c) { return c == EMPTY ? ' ' : c; }

    private boolean isWin(char p) {
        int[][] lines = {
                {0,1,2},{3,4,5},{6,7,8}, 
                {0,3,6},{1,4,7},{2,5,8}, 
                {0,4,8},{2,4,6}          
        };
        for (int[] L : lines) {
            if (board[L[0]] == p && board[L[1]] == p && board[L[2]] == p) return true;
        }
        return false;
    }

    private boolean isDraw() {
        for (char c : board) if (c == EMPTY) return false;
        return !isWin(X) && !isWin(O);
    }

    private char other(char p) { return (p == X) ? O : X; }

    private int bestMove() {
        int bestScore = Integer.MIN_VALUE;
        int move = -1;
        for (int i = 0; i < 9; i++) {
            if (board[i] == EMPTY) {
                board[i] = aiMark;
                int score = minimax(false, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
                board[i] = EMPTY;
                if (score > bestScore) {
                    bestScore = score;
                    move = i;
                }
            }
        }
        return move;
    }

    private int minimax(boolean maximizing, int depth, int alpha, int beta) {
        if (isWin(aiMark)) return 10 - depth;
        if (isWin(humanMark)) return depth - 10;
        if (isDraw()) return 0;

        if (maximizing) {
            int best = Integer.MIN_VALUE;
            for (int i = 0; i < 9; i++) {
                if (board[i] == EMPTY) {
                    board[i] = aiMark;
                    best = Math.max(best, minimax(false, depth + 1, alpha, beta));
                    board[i] = EMPTY;
                    alpha = Math.max(alpha, best);
                    if (beta <= alpha) break; 
                }
            }
            return best;
        } else {
            int best = Integer.MAX_VALUE;
            for (int i = 0; i < 9; i++) {
                if (board[i] == EMPTY) {
                    board[i] = humanMark;
                    best = Math.min(best, minimax(true, depth + 1, alpha, beta));
                    board[i] = EMPTY;
                    beta = Math.min(beta, best);
                    if (beta <= alpha) break; 
                }
            }
            return best;
        }
    }
}
