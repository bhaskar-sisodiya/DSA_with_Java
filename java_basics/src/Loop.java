import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = scanner.nextInt();
        int temp = a;
        // int newNum = 0;
        // while (b > 0) {
        //     int digit = b%10;
        //     newNum = newNum*10 + digit;
        //     b = b/10;
        // }
        // while (newNum > 0) {
        //     System.out.println(newNum%10);
        //     newNum = newNum/10;
        // }

        int div = 1;
        while (temp > 0) {
            temp = temp/10;
            div = div*10;
        }
        div = div/10;
        while (div > 0) {
            System.out.println(a/div);
            a = a%div;
            div /= 10;
        }
        scanner.close();
    }
}