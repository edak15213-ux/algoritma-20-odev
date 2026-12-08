import java.util.Scanner;

public class Soru11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Küçük bir harf giriniz: ");
        String giris = scanner.next();

        if (giris.length() == 1) {
            char harf = giris.charAt(0);

            if (harf >= 'a' && harf <= 'z') {
                char buyukHarf = Character.toUpperCase(harf);
                System.out.println("Büyük harf karşılığı: " + buyukHarf);
            } else {
                System.out.println("Girdiğiniz karakter a-z arasında küçük bir harf değil.");
            }
        } else {
            System.out.println("Lütfen yalnızca tek bir karakter giriniz.");
        }

        scanner.close();
    }
}
