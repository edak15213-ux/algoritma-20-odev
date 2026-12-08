import java.util.Scanner;

public class Soru12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Negatif bir sayı giriniz: ");
        double sayi = scanner.nextDouble();

        if (sayi < 0) {
            double pozitifSayi = sayi * -1;
            System.out.println("Pozitif karşılığı: " + pozitifSayi);
        } else {
            System.out.println("Girdiğiniz sayı negatif değil.");
        }

        scanner.close();
    }
}
