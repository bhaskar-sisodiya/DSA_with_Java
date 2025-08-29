// Peterson number is also know as Strong number or Krishnamurthy number.

import java.util.Scanner;

public class Peterson {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        int temp = num;
        long newNum = 0l;
        while (temp != 0) {
            int digit = temp % 10;
            int fact = 1;
            while (digit > 1) {
                fact *= digit;
                digit--;
            }
            newNum += fact;
            temp /= 10;
        }
        if (newNum == num) {
            System.out.println(num + " is a Peterson number.");
        }
        else {
            System.out.println(num + " is not a Peterson number.");
        }
        scanner.close();
    }
}
