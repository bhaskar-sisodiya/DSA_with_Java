import java.util.Scanner;

public class BinaryToDecimal {
    static void decToBin(int num, int org, String bin) {
        if (org == 0) {
            System.out.println("Binary: " + "0");
            return;
        }
        if (num == 0) {
            System.out.println("Binary: " + bin);
            return;
        }
        decToBin(num>>1, org, String.valueOf(num&1)+bin);
    }

    static String decToBin(int num, int org) {
        if (org == 0) {
            return "0";
        }
        if (num == 0) {
            return "";
        }
        return decToBin(num>>1, org)+String.valueOf(num&1);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        decToBin(num, num, "");
        System.out.println("Binary form of " + num + ": " + decToBin(num, num));
        scanner.close();
    }
}
