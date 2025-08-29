import java.util.Scanner;

public class DecimalToBinary {
    static int decToBin(String binary, int index) {
        if (index == binary.length()) {
            return 0;
        }
        int dec = decToBin(binary, index+1)<<1;
        int LeftBit = binary.charAt(binary.length()-1-index) - '0';
        return dec|LeftBit;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String bin = scanner.next();
        int dec = decToBin(bin, 0);
        System.out.println("Decimal form of " + bin + ": " + dec);
        scanner.close();
    }
}
