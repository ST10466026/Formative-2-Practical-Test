import java.util.Scanner;

public class RunApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("The cricketer name: ");
        String batsmanName = scanner.nextLine();

        System.out.print("Enter the stadium: ");
        String stadiumName = scanner.nextLine();

        System.out.print("Enter the total runs scored by " + batsmanName + " at " + stadiumName + ": ");
        int totalRuns = scanner.nextInt();

        CricketRunsScored cricketReport = new CricketRunsScored(batsmanName, stadiumName, totalRuns);
        cricketReport.printReport();

        scanner.close();
    }
}