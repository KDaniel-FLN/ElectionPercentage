import java.util.Scanner; // Import Scanner to read user input

public class ElectionPercentage {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int totalVoters;
        int blankVotes; 
        int nullVotes;
        int validVotes;

        double blankPercentage; // Double is used for decimal numbers
        double nullPercentage;
        double validPercentage;

        System.out.print("Enter the total number of voters: ");
        totalVoters = scanner.nextInt();
        System.out.print("Enter the total number of blank votes: ");
        blankVotes = scanner.nextInt();
        System.out.print("Enter the total number of null votes: ");
        nullVotes = scanner.nextInt();
        System.out.print("Enter the total number of valid votes: ");
        validVotes = scanner.nextInt();

        // Calculate the percentage of each type of vote
        blankPercentage = (double) blankVotes / totalVoters * 100;
        nullPercentage = (double) nullVotes / totalVoters * 100;
        validPercentage = (double) validVotes / totalVoters * 100;

        System.out.println("\nVoting Result:");

        System.out.printf("Blank votes percentage: %.2f%%\n", blankPercentage);
        System.out.printf("Null votes percentage: %.2f%%\n", nullPercentage);
        System.out.printf("Valid votes percentage: %.2f%%\n", validPercentage);

        System.out.println("End of the survey");

        // %.2f displays two decimal places
        // %% displays the percentage symbol
        // \n creates a new line

        scanner.close();

    }

}
