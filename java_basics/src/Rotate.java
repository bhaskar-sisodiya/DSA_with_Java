import java.util.Scanner;

public class Rotate {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        System.out.print("Enter number of rotations: ");
        int k = scanner.nextInt();
        if (num == 0) {
            System.out.println("The new number is: " + num);
            scanner.close();
            return;
        }
        int digits = 0;
        int temp = num;
        while (temp != 0) {
            digits++;
            temp /= 10;
        }
        while (Math.abs(k) >= digits) {
            k %= digits;
        }
        temp = num;
        if (k < 0) {
            k = digits+k;
        }
        System.out.println(k);
        if (k > 0) {
            int power = (int) Math.pow(10, k);
            int maxPow = (int) Math.pow(10, digits);
            int right = temp/power;
            int left = (temp%power)*(maxPow/power);
            int newNum = left + right;
            System.out.println("The new number is: " + newNum);
        }
        else {
            System.out.println("The new number is: " + num);
        }
        
        scanner.close();
    }
}
