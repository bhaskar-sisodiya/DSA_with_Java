import java.util.Scanner;

public class HCF {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        int first = scanner.nextInt();
        System.out.println("Enter the second number: ");
        int second = scanner.nextInt();
        int a = first;
        int b = second;
        while (true) {
            if (a%b == 0) {
                System.out.println("HCF: " + b);
                break;
            }
            else {
                int c = a%b;
                a = b;
                b = c;
            }
        }
        scanner.close();
    }
}
