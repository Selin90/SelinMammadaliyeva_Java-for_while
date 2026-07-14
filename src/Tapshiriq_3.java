import java.util.Scanner;

public class Tapshiriq_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("İlkin balansı daxil edin: ");
        double balans = scanner.nextDouble();

        System.out.println("İlkin balans: " + balans);
        System.out.println("Əməliyyat məbləğlərini daxil edin (dayandırmaq üçün 0 yazın):");

        while (true) {
            System.out.print("Əməliyyat: ");
            double emeliyyat = scanner.nextDouble();

            if (emeliyyat == 0) {
                break;
            }

            balans += emeliyyat;

            System.out.println("Yeni balans: " + balans);

            if (balans < 0) {
                System.out.println("Xəbərdarlıq: Balans mənfidir!");
            }
        }

        System.out.println("Son balans: " + balans);

        scanner.close();
    }
}