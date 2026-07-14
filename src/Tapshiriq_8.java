import java.util.Scanner;

public class Tapshiriq_8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Yaşınızı daxil edin: ");
        int yas = scanner.nextInt();

        double qiymet;

        if (yas <= 7) {
            qiymet = 0;
        } else if (yas <= 17) {
            qiymet = 3;
        } else if (yas <= 64) {
            qiymet = 7;
        } else {
            qiymet = 4;
        }

        System.out.println("Bir bilet üçün ödəniləcək məbləğ: " + qiymet + " AZN");

        System.out.print("Neçə bilet almaq istəyirsiniz: ");
        int biletSayi = scanner.nextInt();

        double umumiMebleg = qiymet * biletSayi;

        System.out.println("Ümumi ödəniləcək məbləğ: " + umumiMebleg + " AZN");

        scanner.close();
    }
}
