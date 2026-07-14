import java.util.Scanner;

public class Tapshiriq_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("İlkin əmanət məbləğini daxil edin: ");
        double ilkinMebleg = scanner.nextDouble();

        System.out.print("İllik faiz dərəcəsini daxil edin (%): ");
        double faizDerecesi = scanner.nextDouble();

        double meblegi = ilkinMebleg;
        double hedef = ilkinMebleg * 2;
        int il = 0;

        System.out.println("İl 0: " + meblegi);

        while (meblegi < hedef) {
            meblegi += meblegi * (faizDerecesi / 100);
            il++;
            System.out.println("İl " + il + ": " + meblegi);
        }

        System.out.println("Məbləğ ilkin dəyərin iki qatına " + il + " ildə çatdı.");

        scanner.close();
    }
}
