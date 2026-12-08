import java.util.Scanner;

public class Soru22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("x1 değerini giriniz: ");
        double x1 = scanner.nextDouble();

        System.out.print("y1 değerini giriniz: ");
        double y1 = scanner.nextDouble();

        System.out.print("x2 değerini giriniz: ");
        double x2 = scanner.nextDouble();

        System.out.print("y2 değerini giriniz: ");
        double y2 = scanner.nextDouble();

        if (x1 == x2 && y1 == y2) {
            System.out.println("Girilen iki nokta aynıdır; tek bir doğru belirtmez.");
        } else if (x1 == x2) {
            System.out.println("Doğrunun denklemi: x = " + x1);
        } else {
            double m = (y2 - y1) / (x2 - x1);
            double n = y1 - (m * x1);

            if (m == 0) {
                System.out.println("Doğrunun denklemi: y = " + n);
            } else if (n > 0) {
                System.out.println("Doğrunun denklemi: y = " + m + "x + " + n);
            } else if (n < 0) {
                System.out.println("Doğrunun denklemi: y = " + m + "x - " + Math.abs(n));
            } else {
                System.out.println("Doğrunun denklemi: y = " + m + "x");
            }
        }

        scanner.close();
    }
}
