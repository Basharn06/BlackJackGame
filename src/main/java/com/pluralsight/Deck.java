package com.pluralsight;

import java.util.*;

public class Deck {
    //  a standard 52-card deck you can shuffle and deal from
    private final List<Card> cards = new ArrayList<>();
    private int nextIndex = 0; //  points at the next card to deal

    // build the deck with all combinations of ranks and suits
    public Deck() {
        String[] ranks = {"2","3","4","5","6","7","8","9","10","J","Q","K","A"};
        String[] suits = {"♠","♥","♦","♣"};
        for (String s : suits) {
            for (String r : ranks) {
                cards.add(new Card(r, s));
            }
        }
    }

    //  randomize order of the cards and reset pointer
    public void shuffle() {
        Collections.shuffle(cards);
        nextIndex = 0;
    }

    //  give one card from the top; throw if deck is empty
    public Card deal() {
        if (nextIndex >= cards.size()) {
            throw new IllegalStateException("Deck is out of cards");
        }
        return cards.get(nextIndex++);
    }
}
