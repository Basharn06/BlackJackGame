package com.pluralsight;

public class Card {
    //  store one playing card (rank + suit)
    private final String rank;  //  "2"..."10","J","Q","K","A"
    private final String suit;  // "♠","♥","♦","♣"

    // build a card with given rank and suit
    public Card(String rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }

    // get the score of this card for our rules:
    // 2-10 -> number value, J/Q/K -> 10, A -> 11
    public int value() {
        switch (rank) {
            case "J":
            case "Q":
            case "K":
                return 10;
            case "A":
                return 11;
            default:
                return Integer.parseInt(rank);
        }
    }

    // // return text like "A♠" or "10♥"
    @Override
    public String toString() {
        return rank + suit;
    }
}

