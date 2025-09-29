public class CricketStats {

    public static void main(String[] args) {

        // Batsmen and Stadium Names
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
        String[] stadiums = {"Kingsmead", "St Georges", "Wanderers"};

        // 2D Array: runs[stadium][batsman]
        int[][] runs = {
                {5000, 3800, 4200},   // Kingsmead
                {3500, 3700, 3900},   // St Georges
                {6200, 5000, 5200}    // Wanderers
        };

        // Total runs per stadium
        int[] totalRunsPerStadium = new int[stadiums.length];

        // Total runs per batsman
        int[] totalRunsPerBatsman = new int[batsmen.length];

        // Report Header
        System.out.println("=== SA CRICKET APPLICATION ===\n");
        System.out.println("RUNS SCORED REPORT:\n");

        // Display runs per stadium and update totals
        for (int i = 0; i < stadiums.length; i++) {
            for (int j = 0; j < batsmen.length; j++) {
                System.out.println(batsmen[j] + " runs scored at " + stadiums[i] + ": " + runs[i][j]);
                totalRunsPerStadium[i] += runs[i][j];
                totalRunsPerBatsman[j] += runs[i][j];
            }
        }

        // Display total runs per stadium
        System.out.println("\nTOTAL RUNS AT STADIUMS:");
        for (int i = 0; i < stadiums.length; i++) {
            System.out.println(stadiums[i] + ": " + totalRunsPerStadium[i]);
        }

        // Display total runs by each batsman
        System.out.println("\nTOTAL RUNS BY BATSMEN:");
        for (int i = 0; i < batsmen.length; i++) {
            System.out.println(batsmen[i] + ": " + totalRunsPerBatsman[i]);
        }

        // Find stadium with the most runs
        int maxIndex = 0;
        for (int i = 1; i < totalRunsPerStadium.length; i++) {
            if (totalRunsPerStadium[i] > totalRunsPerStadium[maxIndex]) {
                maxIndex = i;
            }
        }

        System.out.println("\nSTADIUM WITH THE MOST RUNS: " + stadiums[maxIndex]);
    }
}
