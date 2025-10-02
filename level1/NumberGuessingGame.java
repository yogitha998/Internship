import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        int numberToGuess = rand.nextInt(100) + 1; // 1 to 100
        int attempts = 5; // limit attempts

        System.out.println("Guess a number between 1 and 100. You have " + attempts + " attempts.");

        while (attempts > 0) {
            System.out.print("Enter your guess: ");

            if (!sc.hasNextInt()) {  // invalid input check
                System.out.println("Invalid input. Please enter a number.");
                sc.next(); 
                continue;
            }

            int guess = sc.nextInt();
            attempts--;

            if (guess == numberToGuess) {
                System.out.println("🎉 Correct! You guessed the number.");
                break;
            } else if (guess < numberToGuess) {
                System.out.println("Too low!");
            } else {
                System.out.println("Too high!");
            }

            if (attempts > 0) {
                System.out.println("Attempts left: " + attempts);
            } else {
                System.out.println("Game Over! The number was: " + numberToGuess);
            }
        }
        sc.close();
    }
}

