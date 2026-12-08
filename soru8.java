import java.util.Scanner;

public class Soru08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Piramidin taban alanını giriniz: ");
        double tabanAlani = scanner.nextDouble();

        System.out.print("Piramidin yüksekliğini giriniz: ");
        double yukseklik = scanner.nextDouble();

        if (tabanAlani > 0 && yukseklik > 0) {
            double hacim = (tabanAlani * yukseklik) / 3.0;
            System.out.println("Piramidin Hacmi: " + hacim);
        } else {
            System.out.println("Taban alanı ve yükseklik pozitif olmalıdır.");
        }

        scanner.close();
    }
}
