import java.io.*;
import java.util.ArrayList;

public class GradeAnalyzer {

    private static int invalidLines = 0;

    public static void main(String[] args) {

        // Read scores from the file
        ArrayList<Integer> scores = readScores("scores.txt");

        // Calculate the average
        double avg = calculateAverage(scores);

        // Initialize highest and lowest scores
        int high = Integer.MIN_VALUE;
        int low = Integer.MAX_VALUE;

        // Find highest and lowest scores
        for (int score : scores) {
            if (score > high) {
                high = score;
            }

            if (score < low) {
                low = score;
            }
        }

        // Handle files with no valid scores
        if (scores.isEmpty()) {
            high = 0;
            low = 0;
            System.out.println("No valid scores found.");
        }

        // Write and print the final report
        writeReport(scores, avg, high, low, "report.txt");
    }

    // Read valid scores from the input file
    public static ArrayList<Integer> readScores(String filename) {

        ArrayList<Integer> scores = new ArrayList<>();
        invalidLines = 0;

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(filename))) {

            String line;

            while ((line = reader.readLine()) != null) {

                line = line.trim();

                // Skip blank lines
                if (line.isEmpty()) {
                    invalidLines++;
                    continue;
                }

                try {
                    int score = Integer.parseInt(line);

                    // Validate the score range
                    if (score >= 0 && score <= 100) {
                        scores.add(score);
                    } else {
                        invalidLines++;
                        System.out.println(
                            "Warning: Score out of range: " + line);
                    }

                } catch (NumberFormatException e) {
                    invalidLines++;
                    System.out.println(
                        "Warning: Invalid score skipped: " + line);
                }
            }

        } catch (IOException e) {
            System.out.println(
                "Error reading file: " + e.getMessage());
        }

        return scores;
    }

    // Calculate the average of all valid scores
    public static double calculateAverage(ArrayList<Integer> scores) {

        if (scores.isEmpty()) {
            return 0.0;
        }

        double total = 0.0;

        for (int score : scores) {
            total += score;
        }

        return total / scores.size();
    }

    // Write and print the grade analysis report
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   String outputFile) {

        int countA = 0;
        int countB = 0;
        int countC = 0;
        int countD = 0;
        int countF = 0;

        // Count scores in each grade band
        for (int score : scores) {

            if (score >= 90) {
                countA++;
            } else if (score >= 80) {
                countB++;
            } else if (score >= 70) {
                countC++;
            } else if (score >= 60) {
                countD++;
            } else {
                countF++;
            }
        }

        // Format the summary report
        String report = String.format(
            "=== Grade Analysis Report ===%n" +
            "Total scores processed: %d%n" +
            "Invalid lines skipped:  %d%n%n" +
            "Average score: %.2f%n" +
            "Highest score: %s%n" +
            "Lowest score:  %s%n%n" +
            "Grade distribution:%n" +
            "  A (90-100):   %d%n" +
            "  B (80-89):    %d%n" +
            "  C (70-79):    %d%n" +
            "  D (60-69):    %d%n" +
            "  F (below 60): %d%n",
            scores.size(),
            invalidLines,
            avg,
            scores.isEmpty() ? "N/A" : String.valueOf(high),
            scores.isEmpty() ? "N/A" : String.valueOf(low),
            countA, countB, countC, countD, countF
        );

        // Print the report to the terminal
        System.out.println(report);

        // Write the report to the output file
        try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter(outputFile))) {

            writer.write(report);

        } catch (IOException e) {
            System.out.println(
                "Error writing report: " + e.getMessage());
            return;
        }

        System.out.println("Report saved to " + outputFile);
    }
}