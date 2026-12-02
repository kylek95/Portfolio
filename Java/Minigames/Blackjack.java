import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/** Simple blackjack: hit or stand against a dealer who hits until 17. */
public class Blackjack {
    private static final String[] RANKS = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
    private static final String[] SUITS = {"S", "H", "D", "C"};

    public static void play(Scanner scanner) {
        List<String> deck = new ArrayList<>();
        for (String suit : SUITS) {
            for (String rank : RANKS) {
                deck.add(rank + suit);
            }
        }
        Collections.shuffle(deck);

        List<String> player = new ArrayList<>();
        List<String> dealer = new ArrayList<>();
        player.add(deck.remove(0));
        dealer.add(deck.remove(0));
        player.add(deck.remove(0));
        dealer.add(deck.remove(0));

        System.out.println("Dealer shows: " + dealer.get(0) + " ??");
        while (true) {
            System.out.println("Your hand: " + player + " (" + total(player) + ")");
            if (total(player) > 21) {
                System.out.println("Bust! Dealer wins.");
                return;
            }
            if (total(player) == 21) {
                break;
            }
            System.out.print("(h)it or (s)tand? ");
            String input = scanner.next().toLowerCase();
            if (input.startsWith("h")) {
                player.add(deck.remove(0));
            } else if (input.startsWith("s")) {
                break;
            }
        }

        while (total(dealer) < 17) {
            dealer.add(deck.remove(0));
        }
        int p = total(player);
        int d = total(dealer);
        System.out.println("Dealer's hand: " + dealer + " (" + d + ")");
        if (d > 21 || p > d) {
            System.out.println("You win!");
        } else if (p == d) {
            System.out.println("Push.");
        } else {
            System.out.println("Dealer wins.");
        }
    }

    static int total(List<String> hand) {
        int sum = 0;
        int aces = 0;
        for (String card : hand) {
            String rank = card.substring(0, card.length() - 1);
            if (rank.equals("A")) {
                aces++;
                sum += 11;
            } else if (rank.equals("J") || rank.equals("Q") || rank.equals("K")) {
                sum += 10;
            } else {
                sum += Integer.parseInt(rank);
            }
        }
        while (sum > 21 && aces > 0) {
            sum -= 10;
            aces--;
        }
        return sum;
    }

    public static void main(String[] args) {
        play(new Scanner(System.in));
    }
}
