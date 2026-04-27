package org.example;
import java.util.Random;

public class uc2 {
    public static void main(String[] args) {

        // Step 1: Variables to store player symbols
        char player1Symbol;
        char player2Symbol;

        // Step 2: Random toss (0 or 1)
        Random rand = new Random();
        int toss = rand.nextInt(2); // generates 0 or 1

        // Step 3: Decide who starts and assign symbols
        String currentPlayer;

        if (toss == 0) {
            player1Symbol = 'X';
            player2Symbol = 'O';
            currentPlayer = "Player 1";
        } else {
            player1Symbol = 'O';
            player2Symbol = 'X';
            currentPlayer = "Player 2";
        }

        // Step 4: Display results
        System.out.println("Toss Result Completed!\n");

        System.out.println("Player 1 Symbol: " + player1Symbol);
        System.out.println("Player 2 Symbol: " + player2Symbol);

        System.out.println("\n" + currentPlayer + " will start first!");
    }
}

