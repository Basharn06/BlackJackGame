package com.pluralsight;



import java.util.ArrayList;
import java.util.List;

public class Player {
    // // represents one player: name + cards in hand
    private final String name;
    private final List<Card> hand = new ArrayList<>();

    public Player(String name) {
        this.name = name;
    }

    // // take one card into the player's hand
    public void take(Card c) {
        hand.add(c);
    }

    // // total score = sum of each card value (ace is always 11 per instructions)
    public int score() {
        int total = 0;
        for (Card c : hand) {
            total += c.value();
        }
        return total;
    }

    public String getName() {
        return name;
    }

    public List<Card> getHand() {
        return hand;
    }

    // // string like "Alice: [10♣, A♥] = 21"
    @Override
    public String toString() {
        return name + ": " + hand + " = " + score();
    }
}
