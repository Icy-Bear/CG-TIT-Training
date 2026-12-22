import java.util.Scanner;

public class ExactChange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.printf("Enter the amount paid:");
        int amountPaid = sc.nextInt();

        System.out.printf("Enter the Ticket Price:");
        int ticketPrice = sc.nextInt();

        if (amountPaid < ticketPrice) {
            System.out.printf("Insufficient amount\n");
            sc.close();
            return;
        }

        int[] change = calculateChange(amountPaid, ticketPrice);
        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        System.out.printf("Change Owed: Rs %d\n", amountPaid - ticketPrice);

        String separator = "";
        for (int i = 0; i < denominations.length; i++) {
            if (change[i] > 0) {
                System.out.printf("%s%dx%d", separator, denominations[i], change[i]);
                separator = " | ";
            }
        }
        System.out.printf("\n");
        sc.close();
    }

    public static int[] calculateChange(int amountPaid, int ticketPrice) {
        int changeAmount = amountPaid - ticketPrice;

        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        int[] changeCount = new int[denominations.length];

        for (int i = 0; i < denominations.length; i++) {
            changeCount[i] = changeAmount / denominations[i];
            changeAmount %= denominations[i];
        }

        return changeCount;
    }
}