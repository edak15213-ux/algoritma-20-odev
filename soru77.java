public class Soru77 {
    public static int rakamlariTopla(int n) {
        int toplam = 0;
        while (n > 0) {
            toplam += n % 10;
            n /= 10;
        }
        return toplam;
    }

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

    public static boolean smithSayisiMi(int n) {
        if (n <= 1 || asalMi(n)) {
            return false;
        }

        int sayiRakamToplami = rakamlariTopla(n);
        int carpanRakamToplami = 0;
        int temp = n;

        for (int i = 2; i * i <= temp; i++) {
            while (temp % i == 0) {
                carpanRakamToplami += rakamlariTopla(i);
                temp /= i;
            }
        }

        if (temp > 1) {
            carpanRakamToplami += rakamlariTopla(temp);
        }

        return sayiRakamToplami == carpanRakamToplami;
    }

    public static void main(String[] args) {
        System.out.println("1-10000 arasındaki Smith sayıları:");

        for (int i = 1; i <= 10000; i++) {
            if (smithSayisiMi(i)) {
                System.out.print(i + " ");
            }
        }

        System.out.println();
    }
}
