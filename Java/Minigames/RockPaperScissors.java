import java.util.Random;
import java.util.Scanner;

/** Best of five rock paper scissors against the computer. */
public class RockPaperScissors {
    private static final String[] MOVES = {"rock", "paper", "scissors"};

    public static void play(Scanner scanner) {
        Random random = new Random();
        int playerWins = 0;
        int computerWins = 0;
        while (playerWins < 3 && computerWins < 3) {
            System.out.print("rock, paper, or scissors? ");
            String input = scanner.next().toLowerCase();
            int player = indexOf(input);
            if (player == -1) {
                System.out.println("Invalid move.");
                continue;
            }
            int computer = random.nextInt(3);
            System.out.println("Computer chose " + MOVES[computer] + ".");
            if (player == computer) {
                System.out.println("Tie!");
            } else if ((player + 1) % 3 == computer) {
                computerWins++;
                System.out.println("Computer wins the round.");
            } else {
                playerWins++;
                System.out.println("You win the round!");
            }
            System.out.println("Score: You " + playerWins + " - " + computerWins + " Computer");
        }
        System.out.println(playerWins == 3 ? "You win the match!" : "Computer wins the match.");
    }

    private static int indexOf(String move) {
        for (int i = 0; i < MOVES.length; i++) {
            if (MOVES[i].equals(move) || MOVES[i].charAt(0) == move.charAt(0) && move.length() == 1) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        play(new Scanner(System.in));
    }
}
