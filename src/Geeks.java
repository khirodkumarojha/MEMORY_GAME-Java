
// A simple Java program to demonstrate
// Memory Game

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;



/*
How to Play the Game
The steps to play the game are listed below:

The game board has 4 pairs of cards (8 total), which are randomly shuffled.
The board is shown as a row of numbered slots from 0 to 7.
On each turn:
A player selects two different indices to flip.
If the values match, the pair remains visible.
If the value does not match, then they are hidden again.
The game will end when all the pairs are found.
Key Concepts Used
We are using an array to manage the game state:

Cards: We are using an ArrayList<String> to store and shuffle the card values.
Board: We are using a String[] array to show the current state.
Flipped: We are using a boolean[] array to track which cards have been flipped.
 */

public class Geeks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> cards = new ArrayList<>();

        // Add 4 pairs of cards
        cards.add("A"); cards.add("A");
        cards.add("B"); cards.add("B");
        cards.add("C"); cards.add("C");
        cards.add("D"); cards.add("D");

        Collections.shuffle(cards);

        String[] board = new String[cards.size()];
        Arrays.fill(board, " ");
        boolean[] flipped = new boolean[cards.size()];
        int pairsFound = 0;

        System.out.println("Welcome to the Memory Game!");
        while (pairsFound < 4) {
            printBoard(board);

            int firstIndex = getCardIndex(scanner, board, flipped,
                    "Enter index of first card to flip:");
            board[firstIndex] = cards.get(firstIndex);
            flipped[firstIndex] = true;
            printBoard(board);

            int secondIndex = getCardIndex(scanner, board, flipped,
                    "Enter index of second card to flip:");
            board[secondIndex] = cards.get(secondIndex);
            flipped[secondIndex] = true;
            printBoard(board);

            if (cards.get(firstIndex).equals(cards.get(secondIndex))) {
                System.out.println("You found a pair!");
                pairsFound++;
            } else {
                System.out.println("Sorry, those cards don't match.");
                board[firstIndex] = " ";
                board[secondIndex] = " ";
                flipped[firstIndex] = false;
                flipped[secondIndex] = false;
            }
        }

        System.out.println("Congratulations, you won!");
        scanner.close();
    }

    public static int getCardIndex(Scanner scanner, String[] board,
                                   boolean[] flipped, String prompt) {
        int index;
        while (true) {
            System.out.println(prompt);
            index = scanner.nextInt();
            if (index < 0 || index >= board.length) {
                System.out.println("Invalid index, try again.");
            } else if (flipped[index]) {
                System.out.println("Card already flipped, try again.");
            } else {
                break;
            }
        }
        return index;

    }

    public static void printBoard(String[] board) {
        for (String value : board) {
            System.out.print("| " + value + " ");
        }
        System.out.println("|");
    }
}
