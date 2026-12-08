import java.util.Scanner;

public class Soru03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Birinci tamsayıyı giriniz: ");
        int sayi1 = scanner.nextInt();

        System.out.print("İkinci tamsayıyı giriniz: ");
        int sayi2 = scanner.nextInt();

        if (sayi1 > sayi2) {
            System.out.println("Büyük olan sayı: " + sayi1);
        } else if (sayi2 > sayi1) {
            System.out.println("Büyük olan sayı: " + sayi2);
        } else {
            System.out.println("İki sayı birbirine eşittir.");
        }

        scanner.close();
    }
}
