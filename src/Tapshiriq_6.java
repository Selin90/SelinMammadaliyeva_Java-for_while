import java.util.Scanner;

public class Tapshiriq_6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nömrənin kod hissəsini daxil edin (məs. 050): ");
        String kod = scanner.nextLine();

        String operator;

        switch (kod) {
            case "050":
            case "051":
                operator = "Azercell";
                break;
            case "055":
            case "099":
                operator = "Bakcell";
                break;
            case "070":
            case "077":
                operator = "Nar";
                break;
            default:
                operator = "Naməlum operator";
                break;
        }

        System.out.println("Kod: " + kod + " → Operator: " + operator);

        scanner.close();
    }
}