import java.util.Scanner;

public class Reverse {
    static String reverse(String str) {
        if (str.length() == 0) {
            return "";
        }
        String old = reverse(str.substring(1));
        return old + str.charAt(0);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = scanner.next();
        String rev = reverse(str);
        System.out.println("Reverse of " + str + ": " + rev);
        scanner.close();
    }
}
