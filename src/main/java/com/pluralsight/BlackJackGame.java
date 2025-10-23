package com.pluralsight;


import java.util.*;

  // GAME RULES (per assignment)
  // - Number cards = face value
  // - J/Q/K = 10
  // - Ace = 11
  // - Each player gets 2 cards
  // - Winner = highest score <= 21 (closest to 21)
  // - If tie, all tied players share the win

public class BlackJackGame {

    public static void main(String[] args) {
        // // set up input reading
        Scanner in = new Scanner(System.in);

        // // BONUS: ask for number of players
        System.out.print("How many players? ");
        int n = readPositiveInt(in);

        // // make a list to store all players
        List<Player> players = new ArrayList<>();

        // // ask for each player's name and create Player objects
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter name for player " + i + ": ");
            String name = in.nextLine().trim();
            if (name.isEmpty()) name = "Player" + i; // // default if blank
            players.add(new Player(name));
        }

        // // create and shuffle the deck
        Deck deck = new Deck();
        deck.shuffle();

        // // deal 2 cards to each player (round-robin)
        for (int round = 0; round < 2; round++) {
            for (Player p : players) {
                p.take(deck.deal());
            }
        }

        // // show each player's hand and score
        System.out.println("\n--- Hands ---");
        for (Player p : players) {
            System.out.println(p); // // uses Player.toString()
        }

        // // find the best score <= 21
        int best = -1;                         // // track highest valid score
        for (Player p : players) {
            int s = p.score();
            if (s <= 21 && s > best) {
                best = s;
            }
        }

        // // build a list of winners (could be 0, 1, or several for tie)
        List<Player> winners = new ArrayList<>();
        if (best == -1) {
            // // everyone busted (all > 21)
            System.out.println("\nNo winner. Everyone busted!");
        } else {
            for (Player p : players) {
                if (p.score() == best) {
                    winners.add(p);
                }
            }

            // // announce winner(s)
            if (winners.size() == 1) {
                System.out.println("\nWinner: " + winners.get(0).getName() + " with " + best);
            } else {
                System.out.print("\nIt's a tie (" + best + "): ");
                for (int i = 0; i < winners.size(); i++) {
                    System.out.print(winners.get(i).getName());
                    if (i < winners.size() - 1) System.out.print(", ");
                }
                System.out.println();
            }
        }

        // // good-bye
        System.out.println("\nThanks for playing!");
    }

    // // helper: read a positive integer from Scanner
    private static int readPositiveInt(Scanner in) {
        // // loop until valid integer >= 1 is entered
        while (true) {
            String line = in.nextLine().trim();
            try {
                int x = Integer.parseInt(line);
                if (x >= 1) return x;
            } catch (NumberFormatException ignored) {}
            System.out.print("Please enter a whole number >= 1: ");
        }
    }
}

