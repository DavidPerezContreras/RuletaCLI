package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class GameService {
    private final BetManager betManager = new BetManager();
    private final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    private int playerMoney = 100;

    public void start() {
        System.out.println("Welcome! You start with " + playerMoney + " euros.");

        try {
            while (true) {
                String input = promptUser("\nType a number to place a bet, multiple numbers separated by commas, 'PLAY' to spin, or 'EXIT' to quit:");

                if (input.equalsIgnoreCase("EXIT")) {
                    exitGame();
                    break;
                } else if (input.equalsIgnoreCase("PLAY")) {
                    playRound();
                } else if (isValidNumber(input)) {
                    handleSingleBet(Integer.parseInt(input));
                } else if (isValidNumberList(input)) {
                    handleMultipleBets(input);
                } else {
                    System.out.println("Invalid input. Please enter a number, a comma-separated list, 'PLAY', or 'EXIT'.");
                }

                if (playerMoney <= 0) {
                    System.out.println("You're out of money. Game over!");
                    break;
                }
            }
        } finally {
            try {
                reader.close();
            } catch (IOException e) {
                System.out.println("Error closing input reader: " + e.getMessage());
            }
        }
    }

    private String promptUser(String message) {
        System.out.println(message);
        try {
            return reader.readLine().trim();
        } catch (IOException e) {
            System.out.println("Error reading input. Try again.");
            return "";
        }
    }

    private boolean isValidNumber(String input) {
        try {
            int number = Integer.parseInt(input);
            return number >= 0 && number <= 36;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isValidNumberList(String input) {
        String[] parts = input.split(",");
        for (String part : parts) {
            if (!isValidNumber(part.trim())) {
                return false;
            }
        }
        return true;
    }

    private void handleSingleBet(int number) {
        int amount = promptForAmount();
        if (amount > 0) {
            betManager.addBet(new Bet(number, amount));
            playerMoney -= amount;
            System.out.println("Bet placed: " + amount + " euros on number " + number + ".");
            System.out.println("Remaining money: " + playerMoney + " euros.");
        }
    }

    private void handleMultipleBets(String input) {
        String[] parts = input.split(",");
        int[] numbers = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            numbers[i] = Integer.parseInt(parts[i].trim());
        }

        int amount = promptForAmount();
        int totalCost = amount * numbers.length;

        if (totalCost > playerMoney) {
            System.out.println("You don't have enough money to place all these bets. Total needed: " + totalCost + " euros.");
            return;
        }

        for (int number : numbers) {
            betManager.addBet(new Bet(number, amount));
        }

        playerMoney -= totalCost;
        System.out.println("Placed " + numbers.length + " bets of " + amount + " euros each.");
        System.out.println("Remaining money: " + playerMoney + " euros.");
    }

    private int promptForAmount() {
        while (true) {
            String input = promptUser("Enter the amount to bet:");
            try {
                int amount = Integer.parseInt(input);
                if (amount > 0 && amount <= playerMoney) {
                    return amount;
                } else {
                    System.out.println("Invalid amount. You have " + playerMoney + " euros.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private void playRound() {
        int winningNumber = (int) (Math.random() * 37);
        int winnings = betManager.calculateWinnings(winningNumber);
        playerMoney += winnings;

        System.out.println("The ball landed on " + winningNumber + ".");
        System.out.println("You won " + winnings + " euros.");
        betManager.clearBets();
    }

    private void exitGame() {
        System.out.println("Thanks for playing. You leave with " + playerMoney + " euros.");
    }
}

