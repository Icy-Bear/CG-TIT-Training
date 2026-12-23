public class MaxProfitStreak {
    public static void main(String[] args) {
        int[] profit = { -2, 1, -3, 4, -1, 2, 1, -5 };

        int current = profit[0];
        int best = profit[0];

        for (int i = 1; i < profit.length; i++) {
            current = Math.max(profit[i], current + profit[i]);
            best = Math.max(best, current);
        }

        System.out.println("Best Unbroken Streak Total: " + best);
    }
}