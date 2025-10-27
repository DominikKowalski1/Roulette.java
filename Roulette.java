// Roulette.java
// Simple console-based Roulette game with multiple bet types
// Created by Dominik Kowalski

import java.util.Random;
import java.util.Scanner;

public class Roulette {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();
        int balance = 5000; // Starting Galactical Coins

        System.out.println("Welcome to Simple Roulette!");
        System.out.println("You start with " + balance + " Galactical Coins.\n");

        // Game loop
        while (balance > 0) {
            System.out.println("Your balance: " + balance + " Galactical Coins");
            System.out.print("Enter your bet amount: ");

            int bet;
            try {
                bet = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.\n");
                continue;
            }

            if (bet <= 0) {
                System.out.println("Bet must be greater than 0.\n");
                continue;
            }
            if (bet > balance) {
                System.out.println("You don't have enough Galactical Coins!\n");
                continue;
            }

            // Bet options
            System.out.println("\nChoose your bet type:");
            System.out.println("1 - Bet on a specific number (0–36)");
            System.out.println("2 - Bet on color (red/black)");
            System.out.println("3 - Bet on odd or even");
            System.out.println("4 - Bet on low (1–18) or high (19–36)");
            System.out.print("Enter your choice (pick a number): ");
            String choice = input.nextLine();

            // Spin the wheel
            int winningNumber = random.nextInt(37); // 0–36
            String winningColor;
            if (winningNumber == 0) {
                winningColor = "green";
            } else if (winningNumber % 2 == 0) {
                winningColor = "black";
            } else {
                winningColor = "red";
            }

            System.out.println("\nSpinning the wheel...");
            try { Thread.sleep(1500); } catch (InterruptedException e) {}

            // Track winnings
            int winnings = 0;

            // --- Type 1: Bet on a specific number ---
            if (choice.equals("1")) {
                System.out.print("Enter your number (0–36): ");
                int userNumber;
                try {
                    userNumber = Integer.parseInt(input.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number. You lose your bet.\n");
                    balance -= bet;
                    continue;
                }

                System.out.println("\nWinning number: " + winningNumber + " (" + winningColor + ")");
                if (userNumber == winningNumber) {
                    winnings = bet * 35; // 35x payout for correct number
                    System.out.println("You WON " + winnings + " Galactical Coins!");
                } else {
                    System.out.println("Unlucky! Maybe next time.");
                    balance -= bet;
                }

                // --- Type 2: Bet on color ---
            } else if (choice.equals("2")) {
                System.out.print("Bet on red or black: ");
                String userColor = input.nextLine().toLowerCase();
                System.out.println("\nWinning number: " + winningNumber + " (" + winningColor + ")");
                if (userColor.equals(winningColor)) {
                    winnings = bet * 2; // 2x payout
                    System.out.println("You WON " + winnings + " Galactical Coins!");
                } else {
                    System.out.println("Unlucky! Maybe next time.");
                    balance -= bet;
                }

                // --- Type 3: Bet on odd or even ---
            } else if (choice.equals("3")) {
                System.out.print("Bet on odd or even: ");
                String userChoice = input.nextLine().toLowerCase();
                System.out.println("\nWinning number: " + winningNumber + " (" + winningColor + ")");
                if (winningNumber == 0) {
                    System.out.println("0 is neither odd nor even. You lose your bet.");
                    balance -= bet;
                } else if ((winningNumber % 2 == 0 && userChoice.equals("even")) ||
                        (winningNumber % 2 != 0 && userChoice.equals("odd"))) {
                    winnings = bet * 2;
                    System.out.println("You WON " + winnings + " Galactical Coins!");
                } else {
                    System.out.println("Unlucky! Maybe next time.");
                    balance -= bet;
                }

                // --- Type 4: Bet on low or high numbers ---
            } else if (choice.equals("4")) {
                System.out.print("Bet on 'low' (1–18) or 'high' (19–36): ");
                String userRange = input.nextLine().toLowerCase();
                System.out.println("\nWinning number: " + winningNumber + " (" + winningColor + ")");
                if (winningNumber == 0) {
                    System.out.println("0 is not in low or high range. You lose your bet.");
                    balance -= bet;
                } else if ((winningNumber >= 1 && winningNumber <= 18 && userRange.equals("low")) ||
                        (winningNumber >= 19 && winningNumber <= 36 && userRange.equals("high"))) {
                    winnings = bet * 2;
                    System.out.println("You WON " + winnings + " Galactical Coins!");
                } else {
                    System.out.println("Unlucky! Maybe next time.");
                    balance -= bet;
                }

                // --- Invalid choice ---
            } else {
                System.out.println("\nWinning number: " + winningNumber + " (" + winningColor + ")");
                System.out.println("Unlucky! Maybe next time.");
                balance -= bet;
            }

            // Update balance if won
            balance += winnings;
            System.out.println("\nYour new balance: " + balance + " Galactical Coins.\n");

            // Check if player is broke
            if (balance <= 0) {
                System.out.println("Game Over! You ran out of Galactical Coins.");
                break;
            }

            System.out.print("Play again? (yes/no): ");
            String again = input.nextLine().toLowerCase();
            if (!again.equals("yes") && !again.equals("y")) {
                System.out.println("You leave with " + balance + " Galactical Coins.");
                break;
            }
        }

        System.out.println("\nThanks for playing Simple Roulette!");
        input.close();
    }
}
