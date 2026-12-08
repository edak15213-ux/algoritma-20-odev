import java.util.Scanner;

public class Soru07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Yarıçapı (r) giriniz: ");
        double r = scanner.nextDouble();

        System.out.print("Yüksekliği (h) giriniz: ");
        double h = scanner.nextDouble();

        double anaDogru = Math.sqrt(r * r + h * h);
        double alan = Math.PI * r * r + Math.PI * r * anaDogru;
        double hacim = (Math.PI * r * r * h) / 3.0;

        System.out.println("Koninin Yüzey Alanı: " + alan);
        System.out.println("Koninin Hacmi: " + hacim);

        scanner.close();
    }
}
