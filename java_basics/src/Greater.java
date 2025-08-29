import java.util.Scanner;

public class Greater {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter b: ");
        int num2 = scanner.nextInt();
        System.out.print("Enter c: ");
        int num3 = scanner.nextInt();
        if (num1 >= num2) {
            if (num1 >= num3) {
                System.out.println("Greater number: " + num1);
            }
        } else {
            if (num2 >= num1) {
                if (num2 >= num3) {
                    System.out.println("Greater number: " + num2);
                }
            } else {
                System.out.println("Greater number: " + num3);
            }
        }
        scanner.close();
    }
}
