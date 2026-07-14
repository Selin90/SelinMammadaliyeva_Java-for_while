import java.util.Scanner;

public class Tapshiriq_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int sayTelebe = 10;
        int cem = 0;

        for (int i = 1; i <= sayTelebe; i++) {
            System.out.print(i + "-ci tələbənin balını daxil edin: ");
            int bal = scanner.nextInt();
            cem += bal;
        }

        double orta = (double) cem / sayTelebe;

        System.out.println("Cəm: " + cem);
        System.out.println("Orta bal: " + orta);

        if (orta > 70) {
            System.out.println("Sinif uğurludur");
        } else {
            System.out.println("Əlavə işə ehtiyac var");
        }

        scanner.close();
    }
}