import java.util.Scanner;

public class PerfectNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = scanner.nextInt();
        int sum = 1;
        for (int i=2; i<=num/2; i++) {
            if (num%i == 0) {
                sum += i;
            }
        }
        if (sum == num) {
            System.out.println(num + " is a perfect number.");
        }
        else {
            System.out.println(num + " is not a perfect number.");
        }
        scanner.close();
    }
}
