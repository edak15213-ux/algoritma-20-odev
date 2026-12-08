import java.util.Scanner;

public class Ornek6_120 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Pozitif bir tamsayı (n) giriniz: ");
        int n = scanner.nextInt();

        boolean bulundu = false;

        for (int a = 1; a <= n - 1; a++) {
            for (int b = a + 1; b <= n - a; b++) {
                int c = n - (a + b);
                if (b < c && (a * a + b * b == c * c)) {
                    long carpim = (long) a * b * c;
                    System.out.println("Pisagor üçlemesi (a, b, c): " + a + ", " + b + ", " + c);
                    System.out.println("a * b * c: " + carpim);
                    bulundu = true;
                }
            }
        }

        if (!bulundu) {
            System.out.println("Girilen n değeri için Pisagor üçlemesi bulunamadı.");
        }

        scanner.close();
    }
}
