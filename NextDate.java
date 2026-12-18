import java.util.Scanner;

public class NextDate {

    static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    static int daysInMonth(int month, int year) {
    if (month == 1 || month == 3 || month == 5 || month == 7 ||
        month == 8 || month == 10 || month == 12) {
        return 31;
    } else if (month == 4 || month == 6 || month == 9 || month == 11) {
        return 30;
    } else if (month == 2) {
        if (isLeapYear(year)) {
            return 29;
        } else {
            return 28;
        }
    } else {
        throw new Error("Invalid month: " + month);
    }
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Current Date (DD-MM-YYYY): ");
        String[] parts = sc.next().split("-");

        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        if (month < 1 || month > 12 || day < 1 || day > daysInMonth(month, year)) {
            System.out.println("Invalid date");
            sc.close();
            return;
        }

        day++;

        if (day > daysInMonth(month, year)) {
            day = 1;
            month++;

            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n", day, month, year);
        sc.close();
    }
}