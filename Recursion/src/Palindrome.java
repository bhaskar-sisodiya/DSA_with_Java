import java.util.Scanner;

public class Palindrome {
    static boolean isPalindrome(int num, int org, int reverse) {
        if (num == 0) {
            if (org == reverse) return true;
            else return false;
        }
        boolean check = isPalindrome(num/10, org, (reverse*10)+(num%10));   // Recurrence
        return check;
    }

    static int palindrome(int num) {
        if (num == 0) {
            return 0;
        }
        int digits = countDigits(num);
        int div = (int) Math.pow(10, digits-1);
        int reverse = palindrome(num%div)*10 + num/div;
        return reverse;
    }

    static int countDigits(int num) {
        if (num == 0) {
            return 0;
        }
        int digits = countDigits(num/10) + 1;
        return digits;
    }

    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        int count = countDigits(num);
        System.out.println("Number of digits: " + count);
        int reverse = palindrome(num);
        System.out.println("Reverse of " + num + ": " + reverse);
        boolean result = isPalindrome(num, num, 0);
        System.out.println(num + " is " + (result ? "Palindrome" : "Not Palindrome"));
        scanner.close();
    }
}
