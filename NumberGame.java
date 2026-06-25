import java.util.Scanner;
import java.util.Random;

public class NumberGame {

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int number = rand.nextInt(100) + 1; // 1 to 100
        int guess;
        int attempts = 0;
        int maxAttempts = 5;

        System.out.println("Guess a number between 1 and 100");
        System.out.println("You have only 5 attempts.");

        do {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempts++;

            if (guess > number) {
                System.out.println("Too High!");
            } else if (guess < number) {
                System.out.println("Too Low!");
            } else {

                System.out.println("Correct! You guessed the number.");
                break;
            }

        } while (attempts < maxAttempts);

        if (guess != number) {
            System.out.println("Game Over!");
            System.out.println("The correct number was: " + number);
        }

        sc.close();
    }
}