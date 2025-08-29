import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class CollatzSequence {
    static void helper(int num, Set<Integer> set) {
        System.out.print(num + " ");
        if (num == 1) {
            return;
        }
        if (!set.contains(num)) {
            set.add(num);
            if (num%2 == 0) helper(num/2, set);
            else helper(num*3 - 1, set);
        } 
        else return;
    }
    static void collatzSequence(int num) {
        Set<Integer> hSet = new HashSet<>();
        helper(num, hSet);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        collatzSequence(num);
        scanner.close();
    }
}
