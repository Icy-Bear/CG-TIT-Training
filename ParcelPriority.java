import java.util.Scanner;

public class ParcelPriority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.printf("Is it fragile? (Yes/No): ");
        boolean fragile = sc.next().equalsIgnoreCase("Yes");

        System.out.printf("Is it perishable? (Yes/No): ");
        boolean perishable = sc.next().equalsIgnoreCase("Yes");

        System.out.printf("Is it express? (Yes/No): ");
        boolean express = sc.next().equalsIgnoreCase("Yes");

        System.out.printf("Enter the distance in km: ");
        int distance = sc.nextInt();

        int score = calculateScore(fragile, perishable, express, distance);

        System.out.printf("Priority Score: %d | Tier: %s\n", score, getTier(score));
        sc.close();
    }

    public static int calculateScore(boolean fragile, boolean perishable, boolean express, int distance) {
        int score = 0;

        if (fragile) score += 40;
        if (perishable) score += 50;
        if (express) score += 30;
        if (distance > 200) score += 20;

        return score;
    }

    public static String getTier(int score) {
        if (score >= 80) return "Tier-1 Urgent";
        if (score >= 40) return "Tier-2 Fast";
        return "Tier-3 Standard";
    }
}