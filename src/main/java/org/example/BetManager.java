package org.example;

import java.util.ArrayList;
import java.util.List;

public class BetManager {
    private List<Bet> bets = new ArrayList<>();

    public void addBet(Bet bet) {
        bets.add(bet);
    }

    public int calculateWinnings(int winningNumber) {
        int total = 0;
        for (Bet bet : bets) {
            if (bet.getNumber() == winningNumber) {
                total += bet.getAmount() * 36; // payout ratio
            }
        }
        return total;
    }

    public void clearBets() {
        bets.clear();
    }

    public List<Bet> getAllBets() {
        return new ArrayList<>(bets); // return a copy to avoid external mutation
    }
}