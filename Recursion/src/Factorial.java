import java.util.Scanner;

public class Factorial {
    static void factorial(int num, int fact) {
        if (num == 1 || num == 0) {
            System.out.println("Factorial = " + fact);
            return;
        }
        factorial(num-1, fact*num);
    }
    static int factorial(int num) { // Method overloading
        if (num == 1 || num == 0) return 1;
        int fact = num*factorial(num-1);
        return fact;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        factorial(num, 1);
        int fact = factorial(num);
        System.out.println("Factorial of " + num + ": " + fact);
        scanner.close();
    }
}
