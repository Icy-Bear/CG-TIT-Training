import java.util.Scanner;

public class WaterBill {

    static double usageCharge(double kl) {
        if (kl <= 20) {
            return kl * 15;
        }
        if (kl <= 50) {
            return 20 * 15 + (kl - 20) * 28;
        }
        return 20 * 15 + 30 * 28 + (kl - 50) * 42;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Usage (kL): ");
        double kl = sc.nextDouble();
        sc.close();

        double charge = usageCharge(kl);
        System.out.printf("Usage Charge: Rs %.2f", charge);

        double total = charge;

        if (kl < 15) {
            total = Math.max(0, charge - 100);   
            System.out.print(" | Rebate: Rs 100.00");
        } else if (kl > 60) {
            double levy = charge * 0.12;
            total = charge + levy;
            System.out.printf(" | Levy (12%%): Rs %.2f", levy);
        }

        System.out.printf(" | Total: Rs %.2f%n", total);
    }
}