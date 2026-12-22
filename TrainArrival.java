import java.util.Scanner;

public class TrainArrival {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("Enter the departure time (HH:MM) :");
        String time = sc.nextLine();

        String[] timeParts = time.split(":");
        int hour = Integer.parseInt(timeParts[0]);
        int minute = Integer.parseInt(timeParts[1]);
        System.out.printf("Enter the traval duration in minutes :");
        int duration = sc.nextInt();
        sc.close();

        int total = hour * 60 + minute + duration;
        int days = total / 1440;
        int arrivalHour = (total % 1440) / 60;
        int arrivalMinute = total % 60;

        System.out.printf("Arrival Time: %02d:%02d (+%d day%s)%n",
                arrivalHour, arrivalMinute, days, days > 1 ? "s" : "");
    }
}