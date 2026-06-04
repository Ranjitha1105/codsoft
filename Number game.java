import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        String playAgain;

        do {
            int secretNumber = random.nextInt(100) + 1; // 1 to 100
            int maxAttempts = 10;
            boolean guessedCorrectly = false;

            System.out.println("\n=== Number Guessing Game ===");
            System.out.println("Guess a number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts.");

            for (int attempt = 1; attempt <= maxAttempts; attempt++) {

                System.out.print("Attempt " + attempt + ": Enter your guess: ");
                int guess = sc.nextInt();

                if (guess == secretNumber) {
                    System.out.println("Congratulations! You guessed the correct number.");
                    guessedCorrectly = true;
                    score++;
                    break;
                } 
                else if (guess < secretNumber) {
                    System.out.println("Too Low!");
                } 
                else {
                    System.out.println("Too High!");
                }

                System.out.println("Remaining Attempts: " + (maxAttempts - attempt));
            }

            if (!guessedCorrectly) {
                System.out.println("Game Over!");
                System.out.println("The correct number was: " + secretNumber);
            }

            System.out.println("Current Score: " + score);

            System.out.print("Do you want to play another round? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\n=== Final Score ===");
        System.out.println("Rounds Won: " + score);
        System.out.println("Thank you for playing!");

        sc.close();
    }
}