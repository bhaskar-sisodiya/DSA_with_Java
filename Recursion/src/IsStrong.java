import java.util.Scanner;

public class IsStrong {
    static int fact(int num) {
        if (num == 0) {
            return 1;
        }
        return fact(num-1)*num;
    }
    static void isStrong(int num, int org, int acc) {
        if (num == 0) {
            if (org == acc) System.out.println(org + " is a Strong Number.");
            else System.out.println(org + " is not a Strong number.");
            return;
        }
        isStrong(num/10, org, acc+fact(num%10));
    }

    static boolean checkStrong(int num, int org, int acc) {
        if (num == 0) {
            if (org == acc) return true;
            else return false;
        }
        return checkStrong(num/10, org, acc+fact(num%10));
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        isStrong(num, num, 0);
        System.out.println(num + " is " + (checkStrong(num, num, 0)? "": "not ") + "a Strong number.");
        scanner.close();
    }
}
