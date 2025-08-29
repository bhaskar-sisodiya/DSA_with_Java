import java.util.Scanner;

public class FibonacciUptoN {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        int a = 0;
        int b = 1;
        // if (num >= 1) {
        //     System.out.print(a + " ");
        // }
        // if (num >= 2) {
        //     System.out.print(b + " ");
        //     for (int i=0; i<num-2; i++) {
        //         int c = a+b;
        //         System.out.print(c + " ");
        //         a = b;
        //         b = c;
        //     }
        // }
        for (int i=1; i<=num; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        scanner.close();
    }
}
