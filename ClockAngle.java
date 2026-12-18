import java.util.Scanner;

public class ClockAngle {

    static double smallerAngle(int hour, int minute) {
        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;

        double diff = Math.abs(hourAngle - minuteAngle);

        if (diff > 180) {
            diff = 360 - diff;
        }

        return diff;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Time (H:MM): ");
        String[] parts = sc.next().split(":");

        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        double angle = smallerAngle(hour, minute);


// Time: 3:30
// Sample Output


// Smaller Hand Angle at 3:30 -> 75.0 degrees

        System.out.println("Smaller Hand Angle at " + hour + ":" + String.format("%02d", minute)
                + " -> " + angle + " degrees");

        sc.close();
    }
}