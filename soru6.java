import java.util.Scanner;

public class Soru06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Yarıçapı (r) giriniz: ");
        double r = scanner.nextDouble();

        System.out.print("Yüksekliği (h) giriniz: ");
        double h = scanner.nextDouble();

        double alan = 2 * Math.PI * r * r + 2 * Math.PI * r * h;
        double hacim = Math.PI * r * r * h;

        System.out.println("Silindirin Alanı: " + alan);
        System.out.println("Silindirin Hacmi: " + hacim);

        scanner.close();
    }
}
