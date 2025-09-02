// create a java program to play stone paper scissor
import java.util.Scanner;
import java.util.Random;

public class StonePaperScissorsGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] options = {"Stone", "Paper", "Scissors"};

        System.out.println("=== Welcome to Stone-Paper-Scissors Game ===");

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("0 - Stone");
            System.out.println("1 - Paper");
            System.out.println("2 - Scissors");
            System.out.println("3 - Exit");
            System.out.print("Your choice: ");

            int userChoice;
            try {
                userChoice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.next(); // clear invalid input
                continue;
            }

            if (userChoice == 3) {
                System.out.println("Thanks for playing!");
                break;
            }

            if (userChoice < 0 || userChoice > 2) {
                System.out.println("Invalid choice! Please choose between 0 and 2.");
                continue;
            }

            int computerChoice = random.nextInt(3);

            System.out.println("You chose: " + options[userChoice]);
            System.out.println("Computer chose: " + options[computerChoice]);

            if (userChoice == computerChoice) {
                System.out.println("It's a Draw!");
            } else if ((userChoice == 0 && computerChoice == 2) ||
                       (userChoice == 1 && computerChoice == 0) ||
                       (userChoice == 2 && computerChoice == 1)) {
                System.out.println("You Win!");
            } else {
                System.out.println("Computer Wins!");
            }
        }

        scanner.close();
    }
}
