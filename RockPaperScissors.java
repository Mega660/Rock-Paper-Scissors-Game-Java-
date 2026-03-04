import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    private static final String[] CHOICES = {"Rock", "Paper", "Scissors"};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int userScore = 0;
        int computerScore = 0;

        System.out.println("=== Rock Paper Scissors Game ===");

        while (true) {
            System.out.println("\nChoose:");
            System.out.println("1. Rock");
            System.out.println("2. Paper");
            System.out.println("3. Scissors");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");

            int userChoice = scanner.nextInt();

            if (userChoice == 0) {
                System.out.println("\nFinal Score:");
                System.out.println("You: " + userScore + " | Computer: " + computerScore);
                System.out.println("Thanks for playing!");
                break;
            }

            if (userChoice < 1 || userChoice > 3) {
                System.out.println("Invalid choice. Try again.");
                continue;
            }

            int computerChoice = random.nextInt(3);

            System.out.println("You chose: " + CHOICES[userChoice - 1]);
            System.out.println("Computer chose: " + CHOICES[computerChoice]);

            // Determine winner
            if (userChoice - 1 == computerChoice) {
                System.out.println("Result: Draw!");
            } else if (
                (userChoice == 1 && computerChoice == 2) ||
                (userChoice == 2 && computerChoice == 0) ||
                (userChoice == 3 && computerChoice == 1)
            ) {
                System.out.println("Result: You Win!");
                userScore++;
            } else {
                System.out.println("Result: Computer Wins!");
                computerScore++;
            }

            System.out.println("Score → You: " + userScore + " | Computer: " + computerScore);
        }

        scanner.close();
    }
}