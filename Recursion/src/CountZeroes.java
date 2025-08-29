import java.util.Scanner;

public class CountZeroes {
    static void countZeroes(int num, int org, int count) {
        if (org == 0) {
            System.out.println("Number of zeroes in " + org + ": " + 1);
            return;
        }
        if (num == 0) {
            System.out.println("Number of zeroes in " + org + ": " + count);
            return;
        }
        int digit = num%10;
        if (digit == 0) countZeroes(num/10, org, count+1);
        else countZeroes(num/10, org, count);
    }

    static int countZeroes(int num, int org) {
        if (org == 0) return 1;
        if (num == 0) return 0;
        if (num%10 == 0) return countZeroes(num/10, org)+1;
        else return countZeroes(num/10, org);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        countZeroes(num, num, 0);
        int zeroes = countZeroes(num, num);
        System.out.println("Number of zeroes: " + zeroes);
        scanner.close();
    }
}
