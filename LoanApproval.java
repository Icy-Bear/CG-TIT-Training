import java.util.Scanner;

public class LoanApproval {

    static String screen(int score, double income, double debtRatio) {
        if (score < 600) {
            return "Rejected";
        }
        if (score >= 750 && debtRatio <= 40) {
            return "Approved (Prime 9.0%)";
        }
        if (score >= 600 && score <= 749 && debtRatio <= 35 && income >= 400000) {
            return "Approved (Standard 11.5%)";
        }
        return "Manual Review";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Credit Score (0-900): ");
        int score = sc.nextInt();

        System.out.print("Annual Income (Rs): ");
        double income = sc.nextDouble();

        System.out.print("Debt Ratio (%): ");
        double debtRatio = sc.nextDouble();

        System.out.println("Loan Decision: " + screen(score, income, debtRatio));
        sc.close();
    }
}