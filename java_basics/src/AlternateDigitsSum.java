import java.util.Scanner;

public class AlternateDigitsSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        int temp = num;
        int oddSum = 0, evenSum = 0;
        int digit = 1;
        while (temp != 0) {
            if (digit % 2 == 0) {
                evenSum += (temp%10);
            }
            else {
                oddSum += (temp%10);
            }
            digit++;
            temp /= 10;
        }
        System.out.println("Even Sum = " + evenSum);
        System.out.println("Odd Sum = " + oddSum);
        scanner.close();
    }
}
