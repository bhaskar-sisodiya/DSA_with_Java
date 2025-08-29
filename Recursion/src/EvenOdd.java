import java.util.Scanner;

public class EvenOdd {

    static void countEvenOdd(int n, int even, int odd) {
        if (n == 0) {
            System.out.println("Even: " + even);
            System.out.println("Odd: " + odd);
            return;
        }
        if (n%2 == 0) {
            countEvenOdd(n-1, even+1, odd);
        }
        else {
            countEvenOdd(n-1, even, odd+1);
        }
    }

    static int[] countEvenOdd(int n) {
        if (n == 0) {
            return new int[]{0, 0};
        }
        int count[] = countEvenOdd(n-1);
        if (n%2 == 0) {
            count[0]++;

        }
        else {
            count[1]++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        countEvenOdd(num, 0, 0);
        int count[] = countEvenOdd(num);
        System.out.println("Even: " + count[0]);
        System.out.println("Odd: " + count[1]);
        scanner.close();
    }
}
