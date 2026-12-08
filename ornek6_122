import java.util.Scanner;

public class Ornek6_122 {
    public static long stirling(int n, int k) {
        if (n <= 0 || k <= 0 || n < k) {
            return 0;
        }
        if (k == 1 || n == k) {
            return 1;
        }
        return k * stirling(n - 1, k) + stirling(n - 1, k - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Satır değerini (n) giriniz: ");
        int n = scanner.nextInt();

        System.out.print("Sütun değerini (k) giriniz: ");
        int k = scanner.nextInt();

        long sonuc = stirling(n, k);
        System.out.println("S(" + n + ", " + k + ") Stirling sayısı: " + sonuc);

        scanner.close();
    }
}
