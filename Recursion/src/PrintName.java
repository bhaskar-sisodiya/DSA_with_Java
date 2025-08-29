import java.util.Scanner;

public class PrintName {

    static void show(int n) {
        // base case
        if (n == 0) return;
        System.out.println("Bhaskar: " + n); // Pre Logic
        show(n-1); // Recursive Relation: n-1
        // Post Logic - BackTracking
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        show(num);
        scanner.close();
    }
}
