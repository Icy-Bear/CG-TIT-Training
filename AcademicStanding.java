import java.util.Scanner;

public class AcademicStanding {

    static double toScore(double percentage) {
        return percentage / 10.0;
    }

    static String standing(double score, double lowestMark) {
        if (lowestMark < 40) {
            return "Fail";
        }
        if (score >= 8.5 && lowestMark >= 50) {
            return "First Division with Distinction";
        }
        if (score >= 6.0) {
            return "First Division";
        }
        if (score >= 4.0) {
            return "Pass";
        }
        return "Fail";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Marks: ");

        String[] parts = sc.nextLine().trim().split(" ");
        sc.close();

        if (parts.length != 3) {
            System.out.println("Error: enter exactly 3 marks.");
            return;
        }

        double total = 0;
        double lowest = 100;

        for (String part : parts) {
            double mark;
            try {
                mark = Double.parseDouble(part);
            } catch (NumberFormatException e) {
                System.out.println("Error: marks must be numbers.");
                return;
            }
            if (!(mark >= 0 && mark <= 100)) {
                System.out.println("Error: marks must be between 0 and 100.");
                return;
            }
            total += mark;
            lowest = Math.min(lowest, mark);
        }

        double percentage = total / 3.0;
        double score = toScore(percentage);

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
                percentage, score, standing(score, lowest));
    }
}