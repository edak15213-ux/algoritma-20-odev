import java.util.Scanner;

public class Ornek6_90 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Üst sınır değerini (n) giriniz: ");
        int n = scanner.nextInt();

        int[] a = new int[n + 1];
        int s = 0;

        // 3'ten n'e kadar olan asal sayıları bulup diziye kaydetme
        for (int i = 3; i <= n; i++) {
            int k = 0;
            for (int j = 2; j <= i - 1; j++) {
                if (i % j == 0) {
                    k++;
                }
            }
            if (k == 0) {
                s++;
                a[s] = i;
            }
        }

        System.out.println(n + " değerine kadar olan ikiz asallar:");
        boolean bulundu = false;

        // Ardışık asal sayılar arasındaki fark 2 mi kontrol etme
        for (int i = 1; i <= s - 1; i++) {
            if (a[i + 1] - a[i] == 2) {
                System.out.println(a[i] + " - " + a[i + 1]);
                bulundu = true;
            }
        }

        if (!bulundu) {
            System.out.println("Bu aralıkta ikiz asal bulunamadı.");
        }

        scanner.close();
    }
}
