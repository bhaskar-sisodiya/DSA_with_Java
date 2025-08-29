import java.util.Scanner;

public class SumOfDigits {

    static void digitSum(int num, int sum) {
        if  (num == 0) {
            System.out.println("Sum of digits: " + sum);
            return;
        }
        int digit = num%10;
        digitSum(num/10, sum+digit);
    }

    static int digitSum(int num) {
        if (num == 0) {
            return 0;
        }
        int digit = num % 10;
        return digitSum(num/10) + digit;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        digitSum(num, 0);
        System.out.println("Sum of digits: " + digitSum(num));
        scanner.close();
    }
}
