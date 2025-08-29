import java.util.Scanner;

public class ReplaceDigitsWithDigitNum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        int temp = num;
        int digitNum = 0;
        int newNum = 0;
        while (temp > 0) {
            digitNum++;
            int digit = temp%10;
            int newDiv = (int) Math.pow(10, digit-1);
            newNum += (digitNum*newDiv);
            temp /= 10;
        }
        System.out.println("The new number formed from " + num + " = " + newNum);
        scanner.close();
    }
}
