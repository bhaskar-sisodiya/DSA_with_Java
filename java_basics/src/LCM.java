import java.util.Scanner;

public class LCM {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int first = scanner.nextInt();
        System.out.print("Enter second number: ");
        int second = scanner.nextInt();
        scanner.close();
        int i=1, j=1;
        while (true) {
            int firstMul = first*i;
            int secondMul = second*j;
            if (firstMul < secondMul) {
                i++;
            }
            else if (firstMul > secondMul) {
                j++;
            }
            else {
                System.out.println("LCM of " + first + " and " + second + ": " + firstMul);
                break;
            }
        }
    }
}
