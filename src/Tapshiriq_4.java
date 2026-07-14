import java.util.Scanner;

public class Tapshiriq_4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int oyunquSayi = 5;
        int[] qollar = new int[oyunquSayi];

        for (int i = 0; i < oyunquSayi; i++) {
            System.out.print((i + 1) + "-ci oyunçunun qol sayını daxil edin: ");
            qollar[i] = scanner.nextInt();
        }

        int maxQol = qollar[0];
        int enYaxsiOyunçu = 1;

        for (int i = 1; i < oyunquSayi; i++) {
            if (qollar[i] > maxQol) {
                maxQol = qollar[i];
                enYaxsiOyunçu = i + 1;
            }
        }

        System.out.println("Ən çox qol vuran oyunçu: " + enYaxsiOyunçu);
        System.out.println("Qol sayı: " + maxQol);

        scanner.close();
    }
}