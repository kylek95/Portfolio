import java.util.Random;
import java.util.Scanner;

/** Guess a number between 1 and 100. The game tells you higher or lower. */
public class NumberGuess {
    public static void play(Scanner scanner) {
        int answer = new Random().nextInt(100) + 1;
        int tries = 0;
        System.out.println("I'm thinking of a number between 1 and 100.");
        while (true) {
            System.out.print("Your guess: ");
            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Please enter a number.");
                continue;
            }
            int guess = scanner.nextInt();
            tries++;
            if (guess < answer) {
                System.out.println("Higher!");
            } else if (guess > answer) {
                System.out.println("Lower!");
            } else {
                System.out.println("Correct! You got it in " + tries + " tries.");
                return;
            }
        }
    }

    public static void main(String[] args) {
        play(new Scanner(System.in));
    }
}
