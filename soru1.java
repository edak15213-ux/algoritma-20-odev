import java.util.Scanner;

public class Soru01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Bir sayı giriniz: ");
        double sayi = scanner.nextDouble();

        double kare = sayi * sayi;
        double kup = sayi * sayi * sayi;

        System.out.println("Sayının Karesi: " + kare);
        System.out.println("Sayının Küpü: " + kup);

        if (sayi >= 0) {
            double karekok = Math.sqrt(sayi);
            System.out.println("Sayının Karekökü: " + karekok);
        } else {
            System.out.println("Negatif sayının reel karekökü yoktur.");
        }

        scanner.close();
    }
}
