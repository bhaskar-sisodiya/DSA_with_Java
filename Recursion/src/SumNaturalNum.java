import java.util.Scanner;

public class SumNaturalNum {
    static void sumOfNums(int num, long sum) {
        if (num == 0) {
            System.out.println("Sum: " + sum);
            return;
        }
        sumOfNums(num-1, sum+((long)num));
    }

    static int sumOfNums(int num) {
        if (num == 0) {
            return 0;
        }
        return sumOfNums(num-1)+num;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        sumOfNums(num, 0);
        System.out.println("Sum of first " + num + " natural numbers: " + sumOfNums(num));
        scanner.close();
    }
}
