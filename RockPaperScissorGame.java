import java.util.Scanner;

public class RockPaperScissorGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Rock-Paper-Scissors!");
        System.out.println("Choose your move:");
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");

        int userChoice = scanner.nextInt();
        int computerChoice = (int) (Math.random() * 3) + 1; // Randomly generate computer's choice

        String userMove = getMove(userChoice);
        String computerMove = getMove(computerChoice);

        System.out.println("You chose: " + userMove);
        System.out.println("Computer chose: " + computerMove);

        if (userChoice == computerChoice) {                 // Determine the winner
            System.out.println("It's a tie!");
        } else if ((userChoice == 1 && computerChoice == 3) ||
                   (userChoice == 2 && computerChoice == 1) ||
                   (userChoice == 3 && computerChoice == 2)) {
            System.out.println("You win!");
        } else {
            System.out.println("Computer wins!");
        }

        scanner.close();
    }

    private static String getMove(int choice) {
        switch (choice) {
            case 1:
                return "Rock";
            case 2:
                return "Paper";
            case 3:
                return "Scissors";
            default:
                return "Invalid move";
        }
    }
}

