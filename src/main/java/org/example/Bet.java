package org.example;

public class Bet {
    private int number;     // The number the player bets on
    private int amount;     // The amount of money bet

    public Bet(int number, int amount) {
        this.number = number;
        this.amount = amount;
    }

    public int getNumber() {
        return number;
    }

    public int getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "Bet on number " + number + " for " + amount + " euros";
    }
}
