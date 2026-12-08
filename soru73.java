import java.util.Scanner;

public class Soru73 {
    public static boolean asalMi(int n) {
        if (n < 2) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("A doğal sayısını giriniz: ");
        int a = scanner.nextInt();

        System.out.println(a + " sayısına kadar olan asal üçüzler:");
        boolean bulundu = false;

        for (int p = 2; p + 6 <= a; p++) {
            if (asalMi(p) && asalMi(p + 2) && asalMi(p + 6)) {
                System.out.println("(" + p + ", " + (p + 2) + ", " + (p + 6) + ")");
                bulundu = true;
            }
        }

        if (!bulundu) {
            System.out.println("Bu aralıkta asal üçüz bulunamadı.");
        }

        scanner.close();
    }
}
