import java.util.Random;
import java.util.Scanner;

public class NumberPredictionGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        boolean playAgain = true;

        while (playAgain) {
            int numberToGuess = rand.nextInt(100) + 1; // range 1–100
            int attempts = 0;
            int guess = 0;

            System.out.println("🎯 Welcome to Number Prediction Game!");
            System.out.println("Guess the number between 1 and 100:");

            while (guess != numberToGuess) {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess > numberToGuess) {
                    System.out.println("Too high!");
                } else if (guess < numberToGuess) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Correct! You guessed it in " + attempts + " attempts.");
                }
            }

            System.out.print("Do you want to play again? (yes/no): ");
            String response = sc.next().toLowerCase();
            playAgain = response.equals("yes");
        }

        System.out.println("Thanks for playing! Goodbye!");
        sc.close();
    }
}
