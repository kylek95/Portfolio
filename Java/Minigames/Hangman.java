import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

/** Classic hangman with a built in word list. */
public class Hangman {
    private static final String[] WORDS = {
        "java", "python", "variable", "function", "iterator", "recursion",
        "hashmap", "queue", "stack", "array", "compiler", "algorithm",
        "portfolio", "keyboard", "debugger", "interface", "pointer", "binary"
    };
    private static final String[] STAGES = {
        "  +---+\n      |\n      |\n      |\n     ===",
        "  +---+\n  O   |\n      |\n      |\n     ===",
        "  +---+\n  O   |\n  |   |\n      |\n     ===",
        "  +---+\n  O   |\n /|   |\n      |\n     ===",
        "  +---+\n  O   |\n /|\\  |\n      |\n     ===",
        "  +---+\n  O   |\n /|\\  |\n /    |\n     ===",
        "  +---+\n  O   |\n /|\\  |\n / \\  |\n     ==="
    };

    public static void play(Scanner scanner) {
        String word = WORDS[new Random().nextInt(WORDS.length)];
        Set<Character> guessed = new HashSet<>();
        int misses = 0;
        while (true) {
            System.out.println(STAGES[misses]);
            String shown = mask(word, guessed);
            System.out.println("Word: " + shown);
            if (!shown.contains("_")) {
                System.out.println("You saved him! The word was " + word + ".");
                return;
            }
            if (misses == STAGES.length - 1) {
                System.out.println("Game over. The word was " + word + ".");
                return;
            }
            System.out.print("Guess a letter: ");
            String input = scanner.next().toLowerCase();
            char letter = input.charAt(0);
            if (!Character.isLetter(letter) || !guessed.add(letter)) {
                System.out.println("Invalid or repeated guess.");
                continue;
            }
            if (word.indexOf(letter) == -1) {
                misses++;
                System.out.println("Nope!");
            }
        }
    }

    private static String mask(String word, Set<Character> guessed) {
        StringBuilder sb = new StringBuilder();
        for (char c : word.toCharArray()) {
            sb.append(guessed.contains(c) ? c : '_').append(' ');
        }
        return sb.toString().trim();
    }

    public static void main(String[] args) {
        play(new Scanner(System.in));
    }
}
