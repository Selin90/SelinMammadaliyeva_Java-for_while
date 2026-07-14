import java.util.Scanner;

public class Tapshiriq_9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int secim;

        do {
            System.out.println("1) Cəm");
            System.out.println("2) Fərq");
            System.out.println("3) Hasil");
            System.out.println("4) Bölmə");
            System.out.println("0) Çıxış");
            System.out.print("Seçiminizi daxil edin: ");

            secim = scanner.nextInt();

            if (secim == 0) {
                System.out.println("Proqramdan çıxılır...");
                break;
            }

            if (secim < 1 || secim > 4) {
                System.out.println("Yanlış seçim! Yenidən cəhd edin.");
                continue;
            }

            System.out.print("Birinci ədədi daxil edin: ");
            double eded1 = scanner.nextDouble();

            System.out.print("İkinci ədədi daxil edin: ");
            double eded2 = scanner.nextDouble();

            double netice = 0;
            boolean xeta = false;

            switch (secim) {
                case 1:
                    netice = eded1 + eded2;
                    break;
                case 2:
                    netice = eded1 - eded2;
                    break;
                case 3:
                    netice = eded1 * eded2;
                    break;
                case 4:
                    if (eded2 == 0) {
                        System.out.println("Xəta: 0-a bölmə olmaz!");
                        xeta = true;
                    } else {
                        netice = eded1 / eded2;
                    }
                    break;
            }

            if (!xeta) {
                System.out.println("Nəticə: " + netice);
            }

        } while (secim != 0);

        scanner.close();
    }
}