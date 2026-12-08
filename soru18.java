import java.util.Scanner;

public class Soru18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Bir tamsayı giriniz: ");
        long sayi = scanner.nextLong();

        long geciciSayi = Math.abs(sayi);
        long hanelerToplami = 0;

        while (geciciSayi > 0) {
            hanelerToplami += geciciSayi % 10;
            geciciSayi /= 10;
        }

        System.out.println("Girilen sayının haneleri toplamı: " + hanelerToplami);

        scanner.close();
    }
}
