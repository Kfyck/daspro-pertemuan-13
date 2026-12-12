import java.util.Scanner;
public class assigment1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] survey = new int[10][6];

        double totalScore = 0;

        System.out.println("===== SURVEY INPUT =====");

        for (int i = 0; i < survey.length; i++) {
            System.out.println("\nRespondent " + (i + 1));
            for (int j = 0; j < survey[i].length; j++) {
                int score;
                do {
                    System.out.print("Question " + (j + 1) + " (1-5): ");
                    score = sc.nextInt();
                    if (score < 1 || score > 5) {
                        System.out.println("Invalid score! Enter 1-5.");
                    }

                } while (score < 1 || score > 5);

                survey[i][j] = score;
                totalScore += score;
            }
        }

        System.out.println("\n===== AVERAGE PER RESPONDENT =====");

        for (int i = 0; i < survey.length; i++) {
            int sum = 0;

            for (int j = 0; j < survey[i].length; j++) {
                sum += survey[i][j];
            }

            double average = (double) sum / survey[i].length;

            System.out.println("Respondent " + (i + 1) + ": " + average);
        }

        System.out.println("\n===== AVERAGE PER QUESTION =====");

        for (int j = 0; j < survey[0].length; j++) {
            int sum = 0;

            for (int i = 0; i < survey.length; i++) {
                sum += survey[i][j];
            }

            double average = (double) sum / survey.length;

            System.out.println(
                "Question " + (j + 1) + ": " + average
            );
        }

        double overallAverage = totalScore / (survey.length * survey[0].length);
        System.out.println("\n===== OVERALL AVERAGE =====");
        System.out.println("Overall Average: " + overallAverage);

        sc.close();
    }
}

