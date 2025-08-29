import java.util.Scanner;

public class Patterns {
    static void tree(int n) {
        if (n <= 0) {
            return;
        }
        System.out.println(n);
        tree(n - 1);
        tree(n - 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        tree(num);
        scanner.close();
    }
}
