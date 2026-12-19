import java.util.Scanner;

public class QuadraticRootsFinder {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("a: ");
        double a = sc.nextDouble();
        System.out.print("b: ");
        double b = sc.nextDouble();
        System.out.print("c: ");
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Invalid: a must not be 0 for a quadratic equation.");
            sc.close();
            return;
        }

        double d = b * b - 4 * a * c;

        if (d > 0) {
            double sqrtD = Math.sqrt(d);
            double root1 = (-b + sqrtD) / (2 * a);
            double root2 = (-b - sqrtD) / (2 * a);
            System.out.printf("Discriminant: %.2f | Nature: Two Real Roots%n", d);
            System.out.printf("Root 1: %.2f | Root 2: %.2f%n", root1, root2);
        } else if (d == 0) {
            double root = -b / (2 * a);
            System.out.printf("Discriminant: %.2f | Nature: One Repeated Real Root%n", d);
            System.out.printf("Root: %.2f%n", root);
        } else {
            System.out.printf("Discriminant: %.2f | Nature: Complex (No Real Roots)%n", d);
        }

        sc.close();
    }
}
