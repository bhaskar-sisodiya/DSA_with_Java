import java.util.Scanner;

public class SwapDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        int revNum = 0;
        int temp = num;
        while (temp > 0) {
            revNum = revNum*10 + (temp%10);
            temp /= 10;
        }
        System.out.println("The reverse of " + num + " = " + revNum);
        scanner.close();
    }
}
