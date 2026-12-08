import java.util.Scanner;

public class Soru02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("1. kenar uzunluğunu giriniz: ");
        double a = scanner.nextDouble();

        System.out.print("2. kenar uzunluğunu giriniz: ");
        double b = scanner.nextDouble();

        System.out.print("3. kenar uzunluğunu giriniz: ");
        double c = scanner.nextDouble();

        if (a > 0 && b > 0 && c > 0 && (a + b > c) && (a + c > b) && (b + c > a)) {
            if (a == b && b == c) {
                System.out.println("Bu üçgen EŞKENAR üçgendir.");
            } else if (a == b || a == c || b == c) {
                System.out.println("Bu üçgen İKİZKENAR üçgendir.");
            } else {
                System.out.println("Bu üçgen ÇEŞİTKENAR üçgendir.");
            }
        } else {
            System.out.println("Girilen kenar uzunlukları ile üçgen oluşturulamaz.");
        }

        scanner.close();
    }
}
