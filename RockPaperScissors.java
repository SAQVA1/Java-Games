import java.util.Random;
import java.util.Scanner;
public class RockPaperScissors{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String[] choices = {"Rock", "Paper", "Scissors"};
        boolean playAgain = true;

        System.out.println("=== Rock Paper Scissors Game ===");

        while (playAgain) {
            System.out.println("\nEnter your choice: (0 - Rock, 1 - Paper, 2 - Scissors)");
            int userChoice = sc.nextInt();

            if (userChoice < 0 || userChoice > 2) {
                System.out.println("Invalid choice! Please enter 0, 1, or 2.");
                continue;
            }
            int computerChoice = rand.nextInt(3);

            System.out.println("You chose: " + choices[userChoice]);
            System.out.println("Computer chose: " + choices[computerChoice]);
            if (userChoice == computerChoice) {
                System.out.println("It's a Tie!");
            } else if ((userChoice == 0 && computerChoice == 2) || 
                       (userChoice == 1 && computerChoice == 0) || 
                       (userChoice == 2 && computerChoice == 1)) {
                System.out.println("You Win!");
            } else {
                System.out.println("Computer Wins!");
            }
            System.out.println("\nDo you want to play again? (yes/no)");
            String again = sc.next().toLowerCase();
            if (!again.equals("yes")) {
                playAgain = false;
                System.out.println("Thanks for playing!");
            }
        }

        sc.close();
    }
}
