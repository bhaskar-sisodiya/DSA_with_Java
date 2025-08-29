import java.util.Scanner;

public class FirstAndLast {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = scanner.nextInt();
        int copy = num;
        int last = num % 10;
        int div = 1;
        while (num != 0) {
            num = num / 10;
            div = div * 10;
        }

        num = copy;
        div = div / 10;
        int first = num / div;
        int mid = (num % div)/10;
        int newNum = last * div + mid * 10 + first;
        System.out.println("The new number is: " + newNum);
        scanner.close();
    }
}
