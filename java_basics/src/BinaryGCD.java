// aka Stein's algorithm

import java.util.Scanner;

public class BinaryGCD {
    public static int gcd(int a, int b) {
        if (a == 0) return b;
        if (b == 0) return a;
        int k = 0;
        while (((a | b) & 1) == 0) {
            a >>= 1;
            b >>= 1;
            k++;
        }
        while ((a & 1) == 0) {
            a >>= 1;
        }
        do {
            while ((b & 1) == 0) {
                b >>= 1;
            }
            if (a > b) {
                int temp = a;
                a = b;
                b = temp;
            }
            b = (b - a);
        } while (b != 0);
        return a << k;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();
        System.out.println("GCD: " + gcd(num1, num2));
        scanner.close();
    }
}