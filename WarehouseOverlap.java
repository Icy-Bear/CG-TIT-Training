import java.util.Scanner;

public class WarehouseOverlap {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Zone 1 (x1 y1 x2 y2): ");
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        System.out.println("Zone 2 (x3 y3 x4 y4): ");
        double x3 = sc.nextDouble();
        double y3 = sc.nextDouble();
        double x4 = sc.nextDouble();
        double y4 = sc.nextDouble();
        sc.close();

        double width  = Math.min(x2, x4) - Math.max(x1, x3);
        double height = Math.min(y2, y4) - Math.max(y1, y3);

        if (width > 0 && height > 0) {
            System.out.printf("Zones Overlap: Yes | Overlap Area: %.0f sq.m%n", width * height);
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }
    }
}