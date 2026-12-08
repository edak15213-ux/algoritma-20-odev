import java.util.Scanner;

public class Soru09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("1. kenar uzunluğunu (a) giriniz: ");
        double a = scanner.nextDouble();

        System.out.print("2. kenar uzunluğunu (b) giriniz: ");
        double b = scanner.nextDouble();

        System.out.print("3. kenar uzunluğunu (c) giriniz: ");
        double c = scanner.nextDouble();

        if (a > 0 && b > 0 && c > 0) {
            double alan = 2 * (a * b + a * c + b * c);
            double hacim = a * b * c;

            System.out.println("Dikdörtgenler Prizmasının Yüzey Alanı: " + alan);
            System.out.println("Dikdörtgenler Prizmasının Hacmi: " + hacim);
        } else {
            System.out.println("Kenar uzunlukları pozitif olmalıdır.");
        }

        scanner.close();
    }
}
