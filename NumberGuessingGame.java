import java.util.*;
public class NumberGuessingGame {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int score = 0;
        boolean playAgain;
        System.out.println("Welcome to the Number Guessing Game!");
        do{
            int numberToGuess = random.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts  =7;
            boolean guessedCorrectly = false;
            System.out.println("\nI have chosen a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts to guess it!");
            while(attempts < maxAttempts)
            {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                attempts++;
                if (guess == numberToGuess) {
                    System.out.println("Correct! You guessed the number in " + attempts + " attempts.");
                    guessedCorrectly = true;
                    score++;
                    break;
                }
                else if (guess < numberToGuess)
                {
                    System.out.println("Too low! Try again.");
                }
                else
                {
                    System.out.println("Too high! Try again.");
                }

                System.out.println("Attempts left: " + (maxAttempts - attempts));
            }

            if (!guessedCorrectly) {
                System.out.println("Out of attempts! The correct number was: " + numberToGuess);
            }

            // Ask if user wants to play again
            System.out.print("\nDo you want to play another round? (yes/no): ");
            playAgain = sc.next().equalsIgnoreCase("yes");

        } while (playAgain);

        // Display final score
        System.out.println("\nGame Over! Your final score: " + score + " round(s) won.");
        System.out.println("Thanks for playing! ");

        sc.close();
    }
}