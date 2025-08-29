import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class IsHappy {
    static void helper(int num, int org, int newNum, Set<Integer> set) {
        if (num == 0) {
            if (newNum == 1) {
                System.out.println("The number is a Happy number.");
                return;
            }
            else {
                if (!set.contains(org)) {
                    set.add(org);
                    helper(newNum, newNum, 0, set);
                }
                else {
                    System.out.println("The number is not a Happy number.");
                    return;
                }
            }
        }
        else {
            int digit = num % 10;
            int square = digit * digit;
            helper(num/10, org, newNum+square, set);
        }
    }

    static void isHappy(int num) {
        Set<Integer> s = new HashSet<>();
        helper(num, num, 0, s);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        isHappy(num);
        scanner.close();
    }
}
