import java.util.Locale;
import java.util.Scanner;

public class Soru13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Ondalıklı bir sayı giriniz (ör. 12.34): ");
        double sayi = scanner.nextDouble();

        int tamKisim = (int) sayi;
        double ondalikKisim = Math.abs(sayi - tamKisim);

        System.out.println("Tam kısmı: " + tamKisim);
        System.out.println("Ondalıklı kısmı: " + ondalikKisim);

        scanner.close();
    }
}
