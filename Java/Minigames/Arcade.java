import java.util.Scanner;

/** Menu that launches any of the minigames in this folder. */
public class Arcade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println();
            System.out.println("=== Minigame Arcade ===");
            System.out.println("1. Number Guess");
            System.out.println("2. Rock Paper Scissors");
            System.out.println("3. Hangman");
            System.out.println("4. Tic Tac Toe");
            System.out.println("5. Blackjack");
            System.out.println("q. Quit");
            System.out.print("Choose a game: ");
            if (!scanner.hasNext()) {
                return;
            }
            switch (scanner.next().toLowerCase()) {
                case "1": NumberGuess.play(scanner); break;
                case "2": RockPaperScissors.play(scanner); break;
                case "3": Hangman.play(scanner); break;
                case "4": TicTacToe.play(scanner); break;
                case "5": Blackjack.play(scanner); break;
                case "q": System.out.println("Thanks for playing!"); return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}
