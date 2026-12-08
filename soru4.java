import java.util.Scanner;

public class Soru04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("1. sayıyı giriniz: ");
        double a = scanner.nextDouble();

        System.out.print("2. sayıyı giriniz: ");
        double b = scanner.nextDouble();

        System.out.print("3. sayıyı giriniz: ");
        double c = scanner.nextDouble();

        double gecici;

        if (a < b) {
            gecici = a;
            a = b;
            b = gecici;
        }
        if (a < c) {
            gecici = a;
            a = c;
            c = gecici;
        }
        if (b < c) {
            gecici = b;
            b = c;
            c = gecici;
        }

        System.out.println("Büyükten küçüğe sıralama: " + a + " > " + b + " > " + c);

        scanner.close();
    }
}
