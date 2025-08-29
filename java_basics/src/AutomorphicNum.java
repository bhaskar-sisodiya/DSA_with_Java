import java.util.Scanner;

public class AutomorphicNum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        long temp = (long)num;
        long div = 1;
        while (temp != 0) {
            div *= 10;
            temp /= 10;
        }
        temp = (long)num;
        if ((temp*temp)%div == temp) {
            System.out.println(num + " is an Automorphic number.");
        }
        else {
            System.out.println(num + " is not an Automorphic number.");
        }
        scanner.close();
    }
}
