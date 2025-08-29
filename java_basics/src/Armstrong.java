import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        int temp = num;
        int digits = 0;
        while (temp > 0) {
            digits++;
            temp /= 10;
        }
        temp = num;
        int sum = 0;
        while (temp > 0) {
            int digit = temp%10;
            int nthPower = (int) Math.pow(digit, digits);
            sum += nthPower;
            temp /= 10;
        }
        if (num == sum) {
            System.out.println(num + " is an Armstrong number.");
        }
        else {
            System.out.println(num + " is not an Armstrong number.");
        }
        scanner.close();
    }
}
