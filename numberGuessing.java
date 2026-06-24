import java.util.Random;
import java.util.Scanner;

public class numberGuessing {
    public static void main(String[] args) {
        Random ran = new Random();
        Scanner sc = new Scanner(System.in);
        int magicno = ran.nextInt(100);
        int maxAttempts = 5;
        int attempts = 0;

        boolean guessed = false;

        System.out.println("=== Number Guessing Game ===");
        System.out.println("Guess a number between 1 and 100");
        System.out.println("You have " + maxAttempts + " attempts.");

        while (attempts < maxAttempts) {

            System.out.print("Enter your guess: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
                continue;
            }

            int guess = sc.nextInt();
            attempts++;

            if (guess == magicno) {
                System.out.println("Congratulations! You guessed the number.");
                System.out.println("Attempts used: " + attempts);
                guessed = true;
                break;
            } else if (guess < magicno) {
                System.out.println("Too Low!");
            } else {
                System.out.println("Too High!");
            }

            System.out.println("Attempts left: " + (maxAttempts - attempts));
        }

        if (!guessed) {
            System.out.println("Game Over!");
            System.out.println("The correct number was: " + magicno);
        }

        sc.close();
    }
}
