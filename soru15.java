public class Soru15 {
    public static void main(String[] args) {
        System.out.println("1-99 arasında haneleri toplamı tek olan tamsayılar:");

        for (int sayi = 1; sayi <= 99; sayi++) {
            int onlar = sayi / 10;
            int birler = sayi % 10;
            int hanelerToplami = onlar + birler;

            if (hanelerToplami % 2 != 0) {
                System.out.print(sayi + " ");
            }
        }

        System.out.println();
    }
}
