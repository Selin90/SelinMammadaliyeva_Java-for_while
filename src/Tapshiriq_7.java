import java.util.Scanner;

public class Tapshiriq_7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int gizli = 42;
        int cehd = 0;
        boolean tapildi = false;

        System.out.println("Ədədi tapmağa çalışın (1-100 arası):");

        while (!tapildi) {
            System.out.print("Cəhdiniz: ");
            int deyer = scanner.nextInt();
            cehd++;

            if (deyer > gizli) {
                System.out.println("Böyükdür");
            } else if (deyer < gizli) {
                System.out.println("Kiçikdir");
            } else {
                System.out.println("Tapdın!");
                tapildi = true;
            }
        }

        System.out.println("Cəmi cəhd sayı: " + cehd);

        scanner.close();
    }
}