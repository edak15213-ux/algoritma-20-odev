import java.math.BigInteger;
import java.util.Scanner;

public class Soru10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("N değerini giriniz (N > 20): ");
        int n = scanner.nextInt();

        if (n <= 20) {
            System.out.println("Lütfen 20'den büyük (N > 20) bir tamsayı giriniz.");
            scanner.close();
            return;
        }

        long toplamTumSayilar = 0;
        BigInteger tekSayilarCarpimi = BigInteger.ONE;
        boolean tekSayiVarMi = false;
        long toplamCiftSayilar = 0;

        // 10 - N arası tüm sayıların toplamı
        for (int i = 10; i <= n; i++) {
            toplamTumSayilar += i;
        }

        // 5 - N arası tek sayıların çarpımı
        for (int i = 5; i <= n; i++) {
            if (i % 2 != 0) {
                tekSayilarCarpimi = tekSayilarCarpimi.multiply(BigInteger.valueOf(i));
                tekSayiVarMi = true;
            }
        }

        // 14 - N arası çift sayıların toplamı
        for (int i = 14; i <= n; i++) {
            if (i % 2 == 0) {
                toplamCiftSayilar += i;
            }
        }

        System.out.println("10-" + n + " arası tüm sayıların toplamı: " + toplamTumSayilar);
        if (tekSayiVarMi) {
            System.out.println("5-" + n + " arası tek sayıların çarpımı: " + tekSayilarCarpimi);
        } else {
            System.out.println("5-" + n + " arası tek sayı bulunamadı.");
        }
        System.out.println("14-" + n + " arası çift sayıların toplamı: " + toplamCiftSayilar);

        scanner.close();
    }
}
