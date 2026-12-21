import java.util.Scanner;

public class ThermostatMode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the current Season(Summer{S}/Winter{W}):");
        char season = Character.toUpperCase(sc.next().charAt(0));

        System.out.print("Enter the current Temperature:");
        int temp = sc.nextInt();

        String seasonName;
        String mode;

        if (season == 'S') {
            seasonName = "Summer";
            if (temp > 28) {
                mode = "High Cool";
            } else if (temp >= 23) {
                mode = "Eco Cool";
            } else {
                mode = "Fan Only";
            }
        } else if (season == 'W') {
            seasonName = "Winter";
            if (temp < 16) {
                mode = "High Heat";
            } else if (temp <= 22) {
                mode = "Eco Heat";
            } else {
                mode = "Fan Only";
            }
        } else {
            System.out.println("Invalid season. Enter S or W.");
            sc.close();
            return;
        }

        System.out.println("Season: " + seasonName + " | Temp: " + temp + " C -> Mode: " + mode);
        sc.close();
    }
}