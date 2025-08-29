import java.util.Scanner;

public class IsArmstrong {
    static void isArmStrong(int num, int org, int newNum) {
        if (num == 0) {
            if (org == newNum) {
                System.out.println(org + " is Armstrong.");
            }
            else {
                System.out.println(org + " is not Armstrong.");
            }
            return;
        }
        int digit = num%10;
        int poweredDigit = (int) Math.pow(digit, countDigits(org));
        isArmStrong(num/10, org, newNum+poweredDigit);
    }
    static int countDigits(int num) {
        if (num == 0) {
            return 0;
        }
        return countDigits(num/10)+1;
    }

    static boolean checkArmstrong(int num, int org, int newNum) {
        if (num == 0) {
            return org == newNum;
        }
        int digit = num%10;
        int poweredDigit = (int) Math.pow(digit, countDigits(org));
        return checkArmstrong(num/10, org, newNum+poweredDigit);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        isArmStrong(num, num, 0);
        System.out.println(num + " is " + (checkArmstrong(num, num, 0)? "" : "not ") + "Armstrong.");
        scanner.close();
    }
}
